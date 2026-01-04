package P;

import R.a;

public final class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f1364a;

    public k(String str) {
        this.f1364a = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001f, code lost:
        if (r0 >= r2.size()) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0021, code lost:
        ((R.a) r2.get(r0)).accept(r5);
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void accept(P.l r5) {
        /*
            r4 = this;
            java.lang.Object r0 = P.m.f1369c
            monitor-enter(r0)
            s.l r1 = P.m.f1370d     // Catch:{ all -> 0x0012 }
            java.lang.String r2 = r4.f1364a     // Catch:{ all -> 0x0012 }
            r3 = 0
            java.lang.Object r2 = r1.getOrDefault(r2, r3)     // Catch:{ all -> 0x0012 }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x0012 }
            if (r2 != 0) goto L_0x0014
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            return
        L_0x0012:
            r5 = move-exception
            goto L_0x002e
        L_0x0014:
            java.lang.String r3 = r4.f1364a     // Catch:{ all -> 0x0012 }
            r1.remove(r3)     // Catch:{ all -> 0x0012 }
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            r0 = 0
        L_0x001b:
            int r1 = r2.size()
            if (r0 >= r1) goto L_0x002d
            java.lang.Object r1 = r2.get(r0)
            R.a r1 = (R.a) r1
            r1.accept(r5)
            int r0 = r0 + 1
            goto L_0x001b
        L_0x002d:
            return
        L_0x002e:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: P.k.accept(P.l):void");
    }
}
