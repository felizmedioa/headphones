package T0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class n {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f1739a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b  reason: collision with root package name */
    public final long f1740b;

    /* renamed from: c  reason: collision with root package name */
    public long f1741c;

    /* renamed from: d  reason: collision with root package name */
    public long f1742d;

    public n(long j2) {
        this.f1740b = j2;
        this.f1741c = j2;
    }

    public final synchronized Object a(Object obj) {
        Object obj2;
        m mVar = (m) this.f1739a.get(obj);
        if (mVar != null) {
            obj2 = mVar.f1737a;
        } else {
            obj2 = null;
        }
        return obj2;
    }

    public final synchronized long b() {
        return this.f1742d;
    }

    public int c(Object obj) {
        return 1;
    }

    public void clearMemory() {
        f(0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004d, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.Object e(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.c(r9)     // Catch:{ all -> 0x0012 }
            long r1 = (long) r0     // Catch:{ all -> 0x0012 }
            long r3 = r7.f1741c     // Catch:{ all -> 0x0012 }
            r5 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 < 0) goto L_0x0014
            r7.d(r8, r9)     // Catch:{ all -> 0x0012 }
            monitor-exit(r7)
            return r5
        L_0x0012:
            r8 = move-exception
            goto L_0x004e
        L_0x0014:
            if (r9 == 0) goto L_0x001b
            long r3 = r7.f1742d     // Catch:{ all -> 0x0012 }
            long r3 = r3 + r1
            r7.f1742d = r3     // Catch:{ all -> 0x0012 }
        L_0x001b:
            java.util.LinkedHashMap r1 = r7.f1739a     // Catch:{ all -> 0x0012 }
            if (r9 != 0) goto L_0x0021
            r2 = r5
            goto L_0x0026
        L_0x0021:
            T0.m r2 = new T0.m     // Catch:{ all -> 0x0012 }
            r2.<init>(r0, r9)     // Catch:{ all -> 0x0012 }
        L_0x0026:
            java.lang.Object r0 = r1.put(r8, r2)     // Catch:{ all -> 0x0012 }
            T0.m r0 = (T0.m) r0     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0043
            long r1 = r7.f1742d     // Catch:{ all -> 0x0012 }
            int r3 = r0.f1738b     // Catch:{ all -> 0x0012 }
            long r3 = (long) r3     // Catch:{ all -> 0x0012 }
            long r1 = r1 - r3
            r7.f1742d = r1     // Catch:{ all -> 0x0012 }
            java.lang.Object r1 = r0.f1737a     // Catch:{ all -> 0x0012 }
            boolean r9 = r1.equals(r9)     // Catch:{ all -> 0x0012 }
            if (r9 != 0) goto L_0x0043
            java.lang.Object r9 = r0.f1737a     // Catch:{ all -> 0x0012 }
            r7.d(r8, r9)     // Catch:{ all -> 0x0012 }
        L_0x0043:
            long r8 = r7.f1741c     // Catch:{ all -> 0x0012 }
            r7.f(r8)     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x004c
            java.lang.Object r5 = r0.f1737a     // Catch:{ all -> 0x0012 }
        L_0x004c:
            monitor-exit(r7)
            return r5
        L_0x004e:
            monitor-exit(r7)     // Catch:{ all -> 0x0012 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.n.e(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final synchronized void f(long j2) {
        while (this.f1742d > j2) {
            Iterator it = this.f1739a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            m mVar = (m) entry.getValue();
            this.f1742d -= (long) mVar.f1738b;
            Object key = entry.getKey();
            it.remove();
            d(key, mVar.f1737a);
        }
    }

    public synchronized void setSizeMultiplier(float f2) {
        if (f2 >= 0.0f) {
            long round = (long) Math.round(((float) this.f1740b) * f2);
            this.f1741c = round;
            f(round);
        } else {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
    }

    public void d(Object obj, Object obj2) {
    }
}
