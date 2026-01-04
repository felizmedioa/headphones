package A0;

import T0.q;
import android.util.Log;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class l implements b {

    /* renamed from: a  reason: collision with root package name */
    public final h f72a;

    /* renamed from: b  reason: collision with root package name */
    public final k f73b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f74c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f75d;

    /* renamed from: e  reason: collision with root package name */
    public final int f76e;

    /* renamed from: f  reason: collision with root package name */
    public int f77f;

    /* JADX WARNING: type inference failed for: r0v1, types: [A0.k, A0.c] */
    public l() {
        this.f72a = new h();
        this.f73b = new c();
        this.f74c = new HashMap();
        this.f75d = new HashMap();
        this.f76e = 4194304;
    }

    public final void a(int i2, Class cls) {
        NavigableMap f2 = f(cls);
        Integer num = (Integer) f2.get(Integer.valueOf(i2));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i2 + ", this: " + this);
        } else if (num.intValue() == 1) {
            f2.remove(Integer.valueOf(i2));
        } else {
            f2.put(Integer.valueOf(i2), Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void b(int i2) {
        while (this.f77f > i2) {
            Object b3 = this.f72a.b();
            q.a(b3);
            a d3 = d(b3.getClass());
            this.f77f -= d3.c() * d3.b(b3);
            a(d3.b(b3), b3.getClass());
            if (Log.isLoggable(d3.a(), 2)) {
                Log.v(d3.a(), "evicted: " + d3.b(b3));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r0.intValue() <= (r4 * 8)) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.Object c(int r4, java.lang.Class r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.NavigableMap r0 = r3.f(r5)     // Catch:{ all -> 0x003f }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x003f }
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch:{ all -> 0x003f }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x0041
            int r1 = r3.f77f     // Catch:{ all -> 0x003f }
            if (r1 == 0) goto L_0x0024
            int r2 = r3.f76e     // Catch:{ all -> 0x003f }
            int r2 = r2 / r1
            r1 = 2
            if (r2 < r1) goto L_0x001c
            goto L_0x0024
        L_0x001c:
            int r1 = r0.intValue()     // Catch:{ all -> 0x003f }
            int r2 = r4 * 8
            if (r1 > r2) goto L_0x0041
        L_0x0024:
            A0.k r4 = r3.f73b     // Catch:{ all -> 0x003f }
            int r0 = r0.intValue()     // Catch:{ all -> 0x003f }
            java.util.ArrayDeque r1 = r4.f62a     // Catch:{ all -> 0x003f }
            java.lang.Object r1 = r1.poll()     // Catch:{ all -> 0x003f }
            A0.r r1 = (A0.r) r1     // Catch:{ all -> 0x003f }
            if (r1 != 0) goto L_0x0038
            A0.r r1 = r4.a()     // Catch:{ all -> 0x003f }
        L_0x0038:
            A0.j r1 = (A0.j) r1     // Catch:{ all -> 0x003f }
            r1.f70b = r0     // Catch:{ all -> 0x003f }
            r1.f71c = r5     // Catch:{ all -> 0x003f }
            goto L_0x0057
        L_0x003f:
            r4 = move-exception
            goto L_0x005d
        L_0x0041:
            A0.k r0 = r3.f73b     // Catch:{ all -> 0x003f }
            java.util.ArrayDeque r1 = r0.f62a     // Catch:{ all -> 0x003f }
            java.lang.Object r1 = r1.poll()     // Catch:{ all -> 0x003f }
            A0.r r1 = (A0.r) r1     // Catch:{ all -> 0x003f }
            if (r1 != 0) goto L_0x0051
            A0.r r1 = r0.a()     // Catch:{ all -> 0x003f }
        L_0x0051:
            A0.j r1 = (A0.j) r1     // Catch:{ all -> 0x003f }
            r1.f70b = r4     // Catch:{ all -> 0x003f }
            r1.f71c = r5     // Catch:{ all -> 0x003f }
        L_0x0057:
            java.lang.Object r4 = r3.e(r1, r5)     // Catch:{ all -> 0x003f }
            monitor-exit(r3)
            return r4
        L_0x005d:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.l.c(int, java.lang.Class):java.lang.Object");
    }

    public synchronized void clearMemory() {
        b(0);
    }

    public final a d(Class cls) {
        a aVar;
        HashMap hashMap = this.f75d;
        a aVar2 = (a) hashMap.get(cls);
        if (aVar2 != null) {
            return aVar2;
        }
        if (cls.equals(int[].class)) {
            aVar = new i();
        } else if (cls.equals(byte[].class)) {
            aVar = new f();
        } else {
            throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
        }
        hashMap.put(cls, aVar);
        return aVar;
    }

    public final Object e(j jVar, Class cls) {
        a d3 = d(cls);
        Object a3 = this.f72a.a(jVar);
        if (a3 != null) {
            this.f77f -= d3.c() * d3.b(a3);
            a(d3.b(a3), cls);
        }
        if (a3 != null) {
            return a3;
        }
        if (Log.isLoggable(d3.a(), 2)) {
            Log.v(d3.a(), "Allocated " + jVar.f70b + " bytes");
        }
        return d3.newArray(jVar.f70b);
    }

    public final NavigableMap f(Class cls) {
        HashMap hashMap = this.f74c;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(cls, treeMap);
        return treeMap;
    }

    @Deprecated
    public <T> void put(T t2, Class<T> cls) {
        put(t2);
    }

    public synchronized void trimMemory(int i2) {
        if (i2 >= 40) {
            try {
                clearMemory();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        } else if (i2 >= 20 || i2 == 15) {
            b(this.f76e / 2);
        }
    }

    public synchronized <T> void put(T t2) {
        Class<?> cls = t2.getClass();
        a d3 = d(cls);
        int b3 = d3.b(t2);
        int c3 = d3.c() * b3;
        if (c3 <= this.f76e / 2) {
            k kVar = this.f73b;
            r rVar = (r) kVar.f62a.poll();
            if (rVar == null) {
                rVar = kVar.a();
            }
            j jVar = (j) rVar;
            jVar.f70b = b3;
            jVar.f71c = cls;
            this.f72a.put(jVar, t2);
            NavigableMap f2 = f(cls);
            Integer num = (Integer) f2.get(Integer.valueOf(jVar.f70b));
            Integer valueOf = Integer.valueOf(jVar.f70b);
            int i2 = 1;
            if (num != null) {
                i2 = 1 + num.intValue();
            }
            f2.put(valueOf, Integer.valueOf(i2));
            this.f77f += c3;
            b(this.f76e);
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [A0.k, A0.c] */
    public l(int i2) {
        this.f72a = new h();
        this.f73b = new c();
        this.f74c = new HashMap();
        this.f75d = new HashMap();
        this.f76e = i2;
    }
}
