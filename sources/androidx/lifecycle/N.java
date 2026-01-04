package androidx.lifecycle;

import G1.p;
import G1.u;
import Q1.g;
import Q1.l;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.activity.C0235f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import n0.C0597b;

public final class N {

    /* renamed from: f  reason: collision with root package name */
    public static final a f3430f = new a((g) null);

    /* renamed from: g  reason: collision with root package name */
    public static final Class[] f3431g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f3432a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f3433b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f3434c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f3435d;

    /* renamed from: e  reason: collision with root package name */
    public final C0597b f3436e;

    public static final class a {
        public a(g gVar) {
        }

        public static N a(Bundle bundle, Bundle bundle2) {
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
                if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                    throw new IllegalStateException("Invalid bundle passed as restored state");
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = parcelableArrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj = parcelableArrayList.get(i2);
                    l.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, parcelableArrayList2.get(i2));
                }
                return new N(linkedHashMap);
            } else if (bundle2 == null) {
                return new N();
            } else {
                HashMap hashMap = new HashMap();
                for (String next : bundle2.keySet()) {
                    l.checkNotNullExpressionValue(next, "key");
                    hashMap.put(next, bundle2.get(next));
                }
                return new N(hashMap);
            }
        }
    }

    public N(Map<String, ? extends Object> map) {
        l.checkNotNullParameter(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f3432a = linkedHashMap;
        this.f3433b = new LinkedHashMap();
        this.f3434c = new LinkedHashMap();
        this.f3435d = new LinkedHashMap();
        this.f3436e = new C0235f(1, this);
        linkedHashMap.putAll(map);
    }

    public static Bundle a(N n2) {
        Map map;
        l.checkNotNullParameter(n2, "this$0");
        LinkedHashMap linkedHashMap = n2.f3433b;
        l.checkNotNullParameter(linkedHashMap, "<this>");
        int size = linkedHashMap.size();
        if (size == 0) {
            u.b();
            map = p.f968a;
        } else if (size != 1) {
            l.checkNotNullParameter(linkedHashMap, "<this>");
            map = new LinkedHashMap(linkedHashMap);
        } else {
            l.checkNotNullParameter(linkedHashMap, "<this>");
            Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            map = Collections.singletonMap(entry.getKey(), entry.getValue());
            l.checkNotNullExpressionValue(map, "with(entries.iterator().…ingletonMap(key, value) }");
        }
        for (Map.Entry entry2 : map.entrySet()) {
            n2.set((String) entry2.getKey(), ((C0597b) entry2.getValue()).a());
        }
        LinkedHashMap linkedHashMap2 = n2.f3432a;
        Set<String> keySet = linkedHashMap2.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(linkedHashMap2.get(str));
        }
        F1.g[] gVarArr = {new F1.g("keys", arrayList), new F1.g("values", arrayList2)};
        Bundle bundle = new Bundle(2);
        for (int i2 = 0; i2 < 2; i2++) {
            F1.g gVar = gVarArr[i2];
            String str2 = (String) gVar.f934a;
            Object obj = gVar.f935b;
            if (obj == null) {
                bundle.putString(str2, (String) null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str2, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str2, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str2, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str2, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str2, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str2, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str2, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str2, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str2, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str2, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str2, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str2, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str2, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str2, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str2, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str2, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str2, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str2, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                l.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    l.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(str2, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    l.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(str2, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    l.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(str2, (Serializable) obj);
                } else {
                    String canonicalName = componentType.getCanonicalName();
                    throw new IllegalArgumentException("Illegal value array type " + canonicalName + " for key \"" + str2 + '\"');
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str2, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str2, (IBinder) obj);
            } else if (obj instanceof Size) {
                O.a.putSize(bundle, str2, (Size) obj);
            } else if (obj instanceof SizeF) {
                O.a.putSizeF(bundle, str2, (SizeF) obj);
            } else {
                String canonicalName2 = obj.getClass().getCanonicalName();
                throw new IllegalArgumentException("Illegal value type " + canonicalName2 + " for key \"" + str2 + '\"');
            }
        }
        return bundle;
    }

    public final void clearSavedStateProvider(String str) {
        l.checkNotNullParameter(str, "key");
        this.f3433b.remove(str);
    }

    public final <T> void set(String str, T t2) {
        E e2;
        l.checkNotNullParameter(str, "key");
        f3430f.getClass();
        if (t2 != null) {
            Class[] clsArr = f3431g;
            int length = clsArr.length;
            int i2 = 0;
            while (i2 < length) {
                Class cls = clsArr[i2];
                l.checkNotNull(cls);
                if (!cls.isInstance(t2)) {
                    i2++;
                }
            }
            StringBuilder sb = new StringBuilder("Can't put value with type ");
            l.checkNotNull(t2);
            sb.append(t2.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        Object obj = this.f3434c.get(str);
        if (obj instanceof E) {
            e2 = (E) obj;
        } else {
            e2 = null;
        }
        if (e2 != null) {
            e2.setValue(t2);
        } else {
            this.f3432a.put(str, t2);
        }
        if (this.f3435d.get(str) != null) {
            throw new ClassCastException();
        }
    }

    public final void setSavedStateProvider(String str, C0597b bVar) {
        l.checkNotNullParameter(str, "key");
        l.checkNotNullParameter(bVar, "provider");
        this.f3433b.put(str, bVar);
    }

    public N() {
        this.f3432a = new LinkedHashMap();
        this.f3433b = new LinkedHashMap();
        this.f3434c = new LinkedHashMap();
        this.f3435d = new LinkedHashMap();
        this.f3436e = new C0235f(1, this);
    }
}
