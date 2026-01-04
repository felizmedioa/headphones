package Y1;

import F1.a;
import I1.e;
import Q1.l;
import c2.h;

public abstract class M extends h {

    /* renamed from: c  reason: collision with root package name */
    public int f1945c;

    public M(int i2) {
        this.f1945c = i2;
    }

    public abstract e a();

    public Throwable b(Object obj) {
        r rVar;
        if (obj instanceof r) {
            rVar = (r) obj;
        } else {
            rVar = null;
        }
        if (rVar != null) {
            return rVar.f2012a;
        }
        return null;
    }

    public abstract Object f();

    public final void handleFatalException$kotlinx_coroutines_core(Throwable th, Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                a.addSuppressed(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            l.checkNotNull(th);
            B.handleCoroutineException(a().e(), new G("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0085, code lost:
        if (r5.H() != false) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a3, code lost:
        if (r5.H() != false) goto L_0x00a5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0057 A[Catch:{ all -> 0x004c, all -> 0x0025, all -> 0x00af }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006a A[Catch:{ all -> 0x004c, all -> 0x0025, all -> 0x00af }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0081 A[SYNTHETIC, Splitter:B:29:0x0081] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r13 = this;
            F1.m r0 = F1.m.f942c
            c2.i r1 = r13.f4130b
            I1.e r2 = r13.a()     // Catch:{ all -> 0x0025 }
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            Q1.l.checkNotNull(r2, r3)     // Catch:{ all -> 0x0025 }
            a2.h r2 = (a2.h) r2     // Catch:{ all -> 0x0025 }
            I1.e r3 = r2.f2119e     // Catch:{ all -> 0x0025 }
            java.lang.Object r2 = r2.f2121g     // Catch:{ all -> 0x0025 }
            I1.k r4 = r3.e()     // Catch:{ all -> 0x0025 }
            java.lang.Object r2 = a2.C.a(r4, r2)     // Catch:{ all -> 0x0025 }
            a2.z r5 = a2.C.f2101a     // Catch:{ all -> 0x0025 }
            r6 = 0
            if (r2 == r5) goto L_0x0028
            Y1.A0 r5 = Y1.C0205w.a(r3, r4, r2)     // Catch:{ all -> 0x0025 }
            goto L_0x0029
        L_0x0025:
            r2 = move-exception
            goto L_0x00a9
        L_0x0028:
            r5 = r6
        L_0x0029:
            I1.k r7 = r3.e()     // Catch:{ all -> 0x004c }
            java.lang.Object r8 = r13.f()     // Catch:{ all -> 0x004c }
            java.lang.Throwable r9 = r13.b(r8)     // Catch:{ all -> 0x004c }
            if (r9 != 0) goto L_0x004e
            int r10 = r13.f1945c     // Catch:{ all -> 0x004c }
            r11 = 1
            if (r10 == r11) goto L_0x0041
            r12 = 2
            if (r10 != r12) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r11 = 0
        L_0x0041:
            if (r11 == 0) goto L_0x004e
            Y1.z r10 = Y1.C0208z.f2024b     // Catch:{ all -> 0x004c }
            I1.i r7 = r7.b(r10)     // Catch:{ all -> 0x004c }
            Y1.f0 r7 = (Y1.f0) r7     // Catch:{ all -> 0x004c }
            goto L_0x004f
        L_0x004c:
            r3 = move-exception
            goto L_0x009d
        L_0x004e:
            r7 = r6
        L_0x004f:
            if (r7 == 0) goto L_0x006a
            boolean r10 = r7.a()     // Catch:{ all -> 0x004c }
            if (r10 != 0) goto L_0x006a
            Y1.m0 r7 = (Y1.m0) r7     // Catch:{ all -> 0x004c }
            java.util.concurrent.CancellationException r7 = r7.r()     // Catch:{ all -> 0x004c }
            r13.cancelCompletedResult$kotlinx_coroutines_core(r8, r7)     // Catch:{ all -> 0x004c }
            int r8 = F1.j.f937a     // Catch:{ all -> 0x004c }
            F1.i r7 = F1.k.a(r7)     // Catch:{ all -> 0x004c }
            r3.resumeWith(r7)     // Catch:{ all -> 0x004c }
            goto L_0x007f
        L_0x006a:
            if (r9 == 0) goto L_0x0076
            int r7 = F1.j.f937a     // Catch:{ all -> 0x004c }
            F1.i r7 = F1.k.a(r9)     // Catch:{ all -> 0x004c }
            r3.resumeWith(r7)     // Catch:{ all -> 0x004c }
            goto L_0x007f
        L_0x0076:
            int r7 = F1.j.f937a     // Catch:{ all -> 0x004c }
            java.lang.Object r7 = r13.c(r8)     // Catch:{ all -> 0x004c }
            r3.resumeWith(r7)     // Catch:{ all -> 0x004c }
        L_0x007f:
            if (r5 == 0) goto L_0x0087
            boolean r3 = r5.H()     // Catch:{ all -> 0x0025 }
            if (r3 == 0) goto L_0x008a
        L_0x0087:
            a2.C.restoreThreadContext(r4, r2)     // Catch:{ all -> 0x0025 }
        L_0x008a:
            r1.afterTask()     // Catch:{ all -> 0x008e }
            goto L_0x0095
        L_0x008e:
            r0 = move-exception
            int r1 = F1.j.f937a
            F1.i r0 = F1.k.a(r0)
        L_0x0095:
            java.lang.Throwable r0 = F1.j.a(r0)
            r13.handleFatalException$kotlinx_coroutines_core(r6, r0)
            goto L_0x00bd
        L_0x009d:
            if (r5 == 0) goto L_0x00a5
            boolean r5 = r5.H()     // Catch:{ all -> 0x0025 }
            if (r5 == 0) goto L_0x00a8
        L_0x00a5:
            a2.C.restoreThreadContext(r4, r2)     // Catch:{ all -> 0x0025 }
        L_0x00a8:
            throw r3     // Catch:{ all -> 0x0025 }
        L_0x00a9:
            int r3 = F1.j.f937a     // Catch:{ all -> 0x00af }
            r1.afterTask()     // Catch:{ all -> 0x00af }
            goto L_0x00b6
        L_0x00af:
            r0 = move-exception
            int r1 = F1.j.f937a
            F1.i r0 = F1.k.a(r0)
        L_0x00b6:
            java.lang.Throwable r0 = F1.j.a(r0)
            r13.handleFatalException$kotlinx_coroutines_core(r2, r0)
        L_0x00bd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.M.run():void");
    }

    public Object c(Object obj) {
        return obj;
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th) {
    }
}
