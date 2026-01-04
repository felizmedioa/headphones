package o0;

import android.content.Context;
import android.os.Bundle;
import com.syrstore.buds3prosamsung.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p0.C0633a;

/* renamed from: o0.a  reason: case insensitive filesystem */
public final class C0608a {

    /* renamed from: d  reason: collision with root package name */
    public static volatile C0608a f6374d;

    /* renamed from: e  reason: collision with root package name */
    public static final Object f6375e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6376a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f6377b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public final Context f6378c;

    public C0608a(Context context) {
        this.f6378c = context.getApplicationContext();
    }

    public static C0608a c(Context context) {
        if (f6374d == null) {
            synchronized (f6375e) {
                try {
                    if (f6374d == null) {
                        f6374d = new C0608a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6374d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f6378c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f6377b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, (String) null))) {
                        Class<?> cls = Class.forName(next);
                        if (C0609b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new C0610c((Throwable) e2);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        if (C0633a.b()) {
            try {
                C0633a.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                C0633a.endSection();
                throw th;
            }
        }
        if (!hashSet.contains(cls)) {
            HashMap hashMap = this.f6376a;
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                C0609b bVar = (C0609b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> a3 = bVar.a();
                if (!a3.isEmpty()) {
                    for (Class cls2 : a3) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                obj = bVar.b(this.f6378c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } else {
                obj = hashMap.get(cls);
            }
            C0633a.endSection();
            return obj;
        }
        String name = cls.getName();
        throw new IllegalStateException("Cannot initialize " + name + ". Cycle detected.");
    }
}
