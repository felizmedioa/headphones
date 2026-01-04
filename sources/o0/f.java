package O0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import x0.m;

public class f {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1337a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1338b = new HashMap();

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Class f1339a;

        /* renamed from: b  reason: collision with root package name */
        public final Class f1340b;

        /* renamed from: c  reason: collision with root package name */
        public final m f1341c;

        public a(Class<Object> cls, Class<Object> cls2, m mVar) {
            this.f1339a = cls;
            this.f1340b = cls2;
            this.f1341c = mVar;
        }
    }

    public final synchronized List a(String str) {
        List list;
        try {
            if (!this.f1337a.contains(str)) {
                this.f1337a.add(str);
            }
            list = (List) this.f1338b.get(str);
            if (list == null) {
                list = new ArrayList();
                this.f1338b.put(str, list);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return list;
    }

    public synchronized <T, R> void append(String str, m mVar, Class<T> cls, Class<R> cls2) {
        a(str).add(new a(cls, cls2, mVar));
    }

    public final synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList;
        boolean z2;
        arrayList = new ArrayList();
        Iterator it = this.f1337a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f1338b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (!aVar.f1339a.isAssignableFrom(cls) || !cls2.isAssignableFrom(aVar.f1340b)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 && !arrayList.contains(aVar.f1340b)) {
                        arrayList.add(aVar.f1340b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void prepend(String str, m mVar, Class<T> cls, Class<R> cls2) {
        a(str).add(0, new a(cls, cls2, mVar));
    }

    public synchronized void setBucketPriorityList(List<String> list) {
        try {
            ArrayList arrayList = new ArrayList(this.f1337a);
            this.f1337a.clear();
            for (String add : list) {
                this.f1337a.add(add);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!list.contains(str)) {
                    this.f1337a.add(str);
                }
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}
