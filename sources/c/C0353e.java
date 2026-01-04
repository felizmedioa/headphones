package c;

import H.C0091j;
import Q1.g;
import Q1.l;
import Q1.u;
import W1.k;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0306v;
import d.C0383a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* renamed from: c.e  reason: case insensitive filesystem */
public abstract class C0353e {
    public static final /* synthetic */ int h = 0;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f4032a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f4033b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f4034c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f4035d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final transient LinkedHashMap f4036e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f4037f = new LinkedHashMap();

    /* renamed from: g  reason: collision with root package name */
    public final Bundle f4038g = new Bundle();

    /* renamed from: c.e$a */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final C0350b f4039a;

        /* renamed from: b  reason: collision with root package name */
        public final C0383a f4040b;

        public a(C0350b bVar, C0383a aVar) {
            l.checkNotNullParameter(bVar, "callback");
            l.checkNotNullParameter(aVar, "contract");
            this.f4039a = bVar;
            this.f4040b = aVar;
        }
    }

    /* renamed from: c.e$b */
    public static final class b {
        public b(g gVar) {
        }
    }

    /* renamed from: c.e$c */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final C0302q f4041a;

        /* renamed from: b  reason: collision with root package name */
        public final ArrayList f4042b = new ArrayList();

        public c(C0302q qVar) {
            l.checkNotNullParameter(qVar, "lifecycle");
            this.f4041a = qVar;
        }

        public final void addObserver(C0306v vVar) {
            l.checkNotNullParameter(vVar, "observer");
            this.f4041a.addObserver(vVar);
            this.f4042b.add(vVar);
        }

        public final void clearObservers() {
            ArrayList arrayList = this.f4042b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f4041a.removeObserver((C0306v) it.next());
            }
            arrayList.clear();
        }
    }

    static {
        new b((g) null);
    }

    public final boolean a(int i2, int i3, Intent intent) {
        C0350b bVar;
        String str = (String) this.f4032a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f4036e.get(str);
        if (aVar != null) {
            bVar = aVar.f4039a;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            ArrayList arrayList = this.f4035d;
            if (arrayList.contains(str)) {
                aVar.f4039a.onActivityResult(aVar.f4040b.c(i3, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f4037f.remove(str);
        this.f4038g.putParcelable(str, new C0349a(i3, intent));
        return true;
    }

    public final C0356h b(String str, C0383a aVar, C0350b bVar) {
        l.checkNotNullParameter(str, "key");
        l.checkNotNullParameter(aVar, "contract");
        l.checkNotNullParameter(bVar, "callback");
        c(str);
        this.f4036e.put(str, new a(bVar, aVar));
        LinkedHashMap linkedHashMap = this.f4037f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            bVar.onActivityResult(obj);
        }
        Bundle bundle = this.f4038g;
        C0349a aVar2 = (C0349a) O.c.a(str, bundle);
        if (aVar2 != null) {
            bundle.remove(str);
            bVar.onActivityResult(aVar.c(aVar2.f4026a, aVar2.f4027b));
        }
        return new C0356h(this, str, aVar);
    }

    public final void c(String str) {
        LinkedHashMap linkedHashMap = this.f4033b;
        if (((Integer) linkedHashMap.get(str)) == null) {
            C0354f fVar = C0354f.f4043b;
            l.checkNotNullParameter(fVar, "nextFunction");
            W1.c cVar = new W1.c(fVar, new k(fVar));
            l.checkNotNullParameter(cVar, "<this>");
            Iterator it = new W1.a(cVar).iterator();
            while (it.hasNext()) {
                Number number = (Number) it.next();
                int intValue = number.intValue();
                LinkedHashMap linkedHashMap2 = this.f4032a;
                if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                    int intValue2 = number.intValue();
                    linkedHashMap2.put(Integer.valueOf(intValue2), str);
                    linkedHashMap.put(str, Integer.valueOf(intValue2));
                    return;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
    }

    public abstract <I, O> void onLaunch(int i2, C0383a aVar, I i3, C0091j jVar);

    public final void onRestoreInstanceState(Bundle bundle) {
        if (bundle != null) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList != null && integerArrayList != null) {
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                if (stringArrayList2 != null) {
                    this.f4035d.addAll(stringArrayList2);
                }
                Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                Bundle bundle3 = this.f4038g;
                if (bundle2 != null) {
                    bundle3.putAll(bundle2);
                }
                int size = stringArrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String str = stringArrayList.get(i2);
                    LinkedHashMap linkedHashMap = this.f4033b;
                    boolean containsKey = linkedHashMap.containsKey(str);
                    LinkedHashMap linkedHashMap2 = this.f4032a;
                    if (containsKey) {
                        Integer num = (Integer) linkedHashMap.remove(str);
                        if (!bundle3.containsKey(str)) {
                            if (linkedHashMap2 instanceof R1.a) {
                                u.throwCce(linkedHashMap2, "kotlin.collections.MutableMap");
                            }
                            linkedHashMap2.remove(num);
                        }
                    }
                    Integer num2 = integerArrayList.get(i2);
                    l.checkNotNullExpressionValue(num2, "rcs[i]");
                    int intValue = num2.intValue();
                    String str2 = stringArrayList.get(i2);
                    l.checkNotNullExpressionValue(str2, "keys[i]");
                    String str3 = str2;
                    linkedHashMap2.put(Integer.valueOf(intValue), str3);
                    linkedHashMap.put(str3, Integer.valueOf(intValue));
                }
            }
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        l.checkNotNullParameter(bundle, "outState");
        LinkedHashMap linkedHashMap = this.f4033b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList(this.f4035d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f4038g));
    }

    public final void unregister$activity_release(String str) {
        Integer num;
        l.checkNotNullParameter(str, "key");
        if (!this.f4035d.contains(str) && (num = (Integer) this.f4033b.remove(str)) != null) {
            this.f4032a.remove(num);
        }
        this.f4036e.remove(str);
        LinkedHashMap linkedHashMap = this.f4037f;
        if (linkedHashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f4038g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C0349a) O.c.a(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f4034c;
        c cVar = (c) linkedHashMap2.get(str);
        if (cVar != null) {
            cVar.clearObservers();
            linkedHashMap2.remove(str);
        }
    }
}
