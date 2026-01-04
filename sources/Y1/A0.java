package Y1;

import F1.g;
import I1.e;
import I1.k;
import a2.C;
import a2.x;

public final class A0 extends x {

    /* renamed from: e  reason: collision with root package name */
    public final ThreadLocal f1921e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public A0(I1.k r3, I1.e r4) {
        /*
            r2 = this;
            Y1.B0 r0 = Y1.B0.f1922a
            I1.i r1 = r3.b(r0)
            if (r1 != 0) goto L_0x000d
            I1.k r0 = r3.g(r0)
            goto L_0x000e
        L_0x000d:
            r0 = r3
        L_0x000e:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f1921e = r0
            I1.k r4 = r4.e()
            I1.f r0 = I1.f.f1125a
            I1.i r4 = r4.b(r0)
            boolean r4 = r4 instanceof Y1.C0207y
            if (r4 != 0) goto L_0x0031
            r4 = 0
            java.lang.Object r4 = a2.C.a(r3, r4)
            a2.C.restoreThreadContext(r3, r4)
            r2.saveThreadContext(r3, r4)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.A0.<init>(I1.k, I1.e):void");
    }

    public final boolean H() {
        boolean z2;
        if (!this.threadLocalIsSet || this.f1921e.get() != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.f1921e.remove();
        return !z2;
    }

    public final void k(Object obj) {
        if (this.threadLocalIsSet) {
            g gVar = (g) this.f1921e.get();
            if (gVar != null) {
                C.restoreThreadContext((k) gVar.f934a, gVar.f935b);
            }
            this.f1921e.remove();
        }
        Object G2 = H.G(obj);
        e eVar = this.f2150d;
        k e2 = eVar.e();
        A0 a02 = null;
        Object a3 = C.a(e2, (Object) null);
        if (a3 != C.f2101a) {
            a02 = C0205w.a(eVar, e2, a3);
        }
        try {
            this.f2150d.resumeWith(G2);
            if (a02 == null || a02.H()) {
                C.restoreThreadContext(e2, a3);
            }
        } catch (Throwable th) {
            if (a02 == null || a02.H()) {
                C.restoreThreadContext(e2, a3);
            }
            throw th;
        }
    }

    public final void saveThreadContext(k kVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f1921e.set(new g(kVar, obj));
    }
}
