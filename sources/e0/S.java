package E0;

import B0.s;
import R.d;
import T0.q;
import com.bumptech.glide.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class S {

    /* renamed from: e  reason: collision with root package name */
    public static final s f837e = new s(2);

    /* renamed from: f  reason: collision with root package name */
    public static final Q f838f = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f839a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final s f840b;

    /* renamed from: c  reason: collision with root package name */
    public final HashSet f841c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    public final d f842d;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Class f843a;

        /* renamed from: b  reason: collision with root package name */
        public final Class f844b;

        /* renamed from: c  reason: collision with root package name */
        public final L f845c;

        public a(Class<Object> cls, Class<Object> cls2, L l2) {
            this.f843a = cls;
            this.f844b = cls2;
            this.f845c = l2;
        }
    }

    public S(d dVar) {
        s sVar = f837e;
        this.f842d = dVar;
        this.f840b = sVar;
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a(java.lang.Class r2, java.lang.Class r3, E0.L r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            E0.S$a r0 = new E0.S$a     // Catch:{ all -> 0x0013 }
            r0.<init>(r2, r3, r4)     // Catch:{ all -> 0x0013 }
            java.util.ArrayList r2 = r1.f839a     // Catch:{ all -> 0x0013 }
            int r3 = r2.size()     // Catch:{ all -> 0x0013 }
            r2.add(r3, r0)     // Catch:{ all -> 0x0013 }
            monitor-exit(r1)
            return
        L_0x0011:
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            throw r2
        L_0x0013:
            r2 = move-exception
            goto L_0x0011
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.S.a(java.lang.Class, java.lang.Class, E0.L):void");
    }

    public final K b(a aVar) {
        K b3 = aVar.f845c.b(this);
        q.b(b3, "Argument must not be null");
        return b3;
    }

    public final synchronized K c(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f839a.iterator();
            boolean z2 = false;
            while (true) {
                boolean z3 = true;
                if (!it.hasNext()) {
                    break;
                }
                a aVar = (a) it.next();
                if (this.f841c.contains(aVar)) {
                    z2 = true;
                } else {
                    if (!aVar.f843a.isAssignableFrom(cls) || !aVar.f844b.isAssignableFrom(cls2)) {
                        z3 = false;
                    }
                    if (z3) {
                        this.f841c.add(aVar);
                        arrayList.add(b(aVar));
                        this.f841c.remove(aVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                s sVar = this.f840b;
                d dVar = this.f842d;
                sVar.getClass();
                return new C0075t(arrayList, dVar);
            } else if (arrayList.size() == 1) {
                return (K) arrayList.get(0);
            } else if (z2) {
                return f838f;
            } else {
                throw new j.c((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th) {
            this.f841c.clear();
            throw th;
        }
    }

    public final synchronized ArrayList d(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f839a.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (!this.f841c.contains(aVar)) {
                    if (aVar.f843a.isAssignableFrom(cls)) {
                        this.f841c.add(aVar);
                        arrayList.add(b(aVar));
                        this.f841c.remove(aVar);
                    }
                }
            }
        } catch (Throwable th) {
            this.f841c.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList e(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f839a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!arrayList.contains(aVar.f844b) && aVar.f843a.isAssignableFrom(cls)) {
                arrayList.add(aVar.f844b);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void f(java.lang.Class r2, java.lang.Class r3, E0.L r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            E0.S$a r0 = new E0.S$a     // Catch:{ all -> 0x0010 }
            r0.<init>(r2, r3, r4)     // Catch:{ all -> 0x0010 }
            java.util.ArrayList r2 = r1.f839a     // Catch:{ all -> 0x0010 }
            r3 = 0
            r2.add(r3, r0)     // Catch:{ all -> 0x0010 }
            monitor-exit(r1)
            return
        L_0x000e:
            monitor-exit(r1)     // Catch:{ all -> 0x0010 }
            throw r2
        L_0x0010:
            r2 = move-exception
            goto L_0x000e
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.S.f(java.lang.Class, java.lang.Class, E0.L):void");
    }

    public final synchronized ArrayList g(Class cls, Class cls2) {
        ArrayList arrayList;
        boolean z2;
        arrayList = new ArrayList();
        Iterator it = this.f839a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!aVar.f843a.isAssignableFrom(cls) || !aVar.f844b.isAssignableFrom(cls2)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                it.remove();
                arrayList.add(aVar.f845c);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList h(Class cls, Class cls2, L l2) {
        ArrayList g2;
        g2 = g(cls, cls2);
        a(cls, cls2, l2);
        return g2;
    }
}
