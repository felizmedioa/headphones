package a2;

import I1.e;
import P1.l;

public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final z f2122a = new z("UNDEFINED");

    /* renamed from: b  reason: collision with root package name */
    public static final z f2123b = new z("REUSABLE_CLAIMED");

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008a, code lost:
        if (r5.H() != false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a0, code lost:
        if (r5.H() != false) goto L_0x00a2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> void resumeCancellableWith(I1.e r8, java.lang.Object r9, P1.l r10) {
        /*
            boolean r0 = r8 instanceof a2.h
            if (r0 == 0) goto L_0x00b0
            a2.h r8 = (a2.h) r8
            java.lang.Object r10 = Y1.H.N(r9, r10)
            Y1.y r0 = r8.f2118d
            I1.e r1 = r8.f2119e
            r1.e()
            boolean r0 = r0.c()
            r2 = 1
            if (r0 == 0) goto L_0x0026
            r8.f2120f = r10
            r8.f1945c = r2
            I1.k r9 = r1.e()
            Y1.y r10 = r8.f2118d
            r10.dispatch(r9, r8)
            return
        L_0x0026:
            Y1.x0 r0 = Y1.x0.f2020a
            Y1.T r0 = Y1.x0.a()
            long r3 = r0.f1950c
            r5 = 4294967296(0x100000000, double:2.121995791E-314)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x0040
            r8.f2120f = r10
            r8.f1945c = r2
            r0.dispatchUnconfined(r8)
            goto L_0x00aa
        L_0x0040:
            r0.incrementUseCount(r2)
            r3 = 0
            I1.k r4 = r1.e()     // Catch:{ all -> 0x006b }
            Y1.z r5 = Y1.C0208z.f2024b     // Catch:{ all -> 0x006b }
            I1.i r4 = r4.b(r5)     // Catch:{ all -> 0x006b }
            Y1.f0 r4 = (Y1.f0) r4     // Catch:{ all -> 0x006b }
            if (r4 == 0) goto L_0x006d
            boolean r5 = r4.a()     // Catch:{ all -> 0x006b }
            if (r5 != 0) goto L_0x006d
            Y1.m0 r4 = (Y1.m0) r4     // Catch:{ all -> 0x006b }
            java.util.concurrent.CancellationException r9 = r4.r()     // Catch:{ all -> 0x006b }
            r8.cancelCompletedResult$kotlinx_coroutines_core(r10, r9)     // Catch:{ all -> 0x006b }
            int r10 = F1.j.f937a     // Catch:{ all -> 0x006b }
            F1.i r9 = F1.k.a(r9)     // Catch:{ all -> 0x006b }
            r8.resumeWith(r9)     // Catch:{ all -> 0x006b }
            goto L_0x008f
        L_0x006b:
            r9 = move-exception
            goto L_0x00a6
        L_0x006d:
            java.lang.Object r10 = r8.f2121g     // Catch:{ all -> 0x006b }
            I1.k r4 = r1.e()     // Catch:{ all -> 0x006b }
            java.lang.Object r10 = a2.C.a(r4, r10)     // Catch:{ all -> 0x006b }
            a2.z r5 = a2.C.f2101a     // Catch:{ all -> 0x006b }
            if (r10 == r5) goto L_0x0080
            Y1.A0 r5 = Y1.C0205w.a(r1, r4, r10)     // Catch:{ all -> 0x006b }
            goto L_0x0081
        L_0x0080:
            r5 = r3
        L_0x0081:
            r1.resumeWith(r9)     // Catch:{ all -> 0x0099 }
            if (r5 == 0) goto L_0x008c
            boolean r9 = r5.H()     // Catch:{ all -> 0x006b }
            if (r9 == 0) goto L_0x008f
        L_0x008c:
            a2.C.restoreThreadContext(r4, r10)     // Catch:{ all -> 0x006b }
        L_0x008f:
            boolean r9 = r0.d()     // Catch:{ all -> 0x006b }
            if (r9 != 0) goto L_0x008f
        L_0x0095:
            r0.decrementUseCount(r2)
            goto L_0x00aa
        L_0x0099:
            r9 = move-exception
            if (r5 == 0) goto L_0x00a2
            boolean r1 = r5.H()     // Catch:{ all -> 0x006b }
            if (r1 == 0) goto L_0x00a5
        L_0x00a2:
            a2.C.restoreThreadContext(r4, r10)     // Catch:{ all -> 0x006b }
        L_0x00a5:
            throw r9     // Catch:{ all -> 0x006b }
        L_0x00a6:
            r8.handleFatalException$kotlinx_coroutines_core(r9, r3)     // Catch:{ all -> 0x00ab }
            goto L_0x0095
        L_0x00aa:
            return
        L_0x00ab:
            r8 = move-exception
            r0.decrementUseCount(r2)
            throw r8
        L_0x00b0:
            r8.resumeWith(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.i.resumeCancellableWith(I1.e, java.lang.Object, P1.l):void");
    }

    public static /* synthetic */ void resumeCancellableWith$default(e eVar, Object obj, l lVar, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            lVar = null;
        }
        resumeCancellableWith(eVar, obj, lVar);
    }
}
