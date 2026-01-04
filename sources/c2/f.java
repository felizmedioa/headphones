package c2;

import I1.k;
import Q1.g;
import Y1.Y;

public class f extends Y {

    /* renamed from: c  reason: collision with root package name */
    public final int f4124c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4125d;

    /* renamed from: e  reason: collision with root package name */
    public final long f4126e;

    /* renamed from: f  reason: collision with root package name */
    public final String f4127f;

    /* renamed from: g  reason: collision with root package name */
    public a f4128g;

    public f() {
        this(0, 0, 0, (String) null, 15, (g) null);
    }

    public void close() {
        this.f4128g.close();
    }

    public void dispatch(k kVar, Runnable runnable) {
        a.dispatch$default(this.f4128g, runnable, (i) null, false, 6, (Object) null);
    }

    public final void dispatchWithContext$kotlinx_coroutines_core(Runnable runnable, i iVar, boolean z2) {
        this.f4128g.dispatch(runnable, iVar, z2);
    }

    public void dispatchYield(k kVar, Runnable runnable) {
        a.dispatch$default(this.f4128g, runnable, (i) null, true, 2, (Object) null);
    }

    public final void restore$kotlinx_coroutines_core() {
        usePrivateScheduler$kotlinx_coroutines_core();
    }

    public final synchronized void shutdown$kotlinx_coroutines_core(long j2) {
        this.f4128g.shutdown(j2);
    }

    public final synchronized void usePrivateScheduler$kotlinx_coroutines_core() {
        this.f4128g.shutdown(1000);
        this.f4128g = new a(this.f4124c, this.f4125d, this.f4126e, this.f4127f);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ f(int r1, int r2, long r3, java.lang.String r5, int r6, Q1.g r7) {
        /*
            r0 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L_0x0006
            int r1 = c2.l.f4135c
        L_0x0006:
            r7 = r6 & 2
            if (r7 == 0) goto L_0x000c
            int r2 = c2.l.f4136d
        L_0x000c:
            r7 = r6 & 4
            if (r7 == 0) goto L_0x0012
            long r3 = c2.l.f4137e
        L_0x0012:
            r6 = r6 & 8
            if (r6 == 0) goto L_0x0018
            java.lang.String r5 = "CoroutineScheduler"
        L_0x0018:
            r7 = r5
            r5 = r3
            r3 = r1
            r4 = r2
            r2 = r0
            r2.<init>(r3, r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.f.<init>(int, int, long, java.lang.String, int, Q1.g):void");
    }

    public f(int i2, int i3, long j2, String str) {
        this.f4124c = i2;
        this.f4125d = i3;
        this.f4126e = j2;
        this.f4127f = str;
        this.f4128g = new a(i2, i3, j2, str);
    }
}
