package A;

import z.C0821e;
import z.C0822f;
import z.g;

public abstract class s implements e {

    /* renamed from: a  reason: collision with root package name */
    public int f53a;

    /* renamed from: b  reason: collision with root package name */
    public g f54b;

    /* renamed from: c  reason: collision with root package name */
    public o f55c;

    /* renamed from: d  reason: collision with root package name */
    public C0822f f56d;

    /* renamed from: e  reason: collision with root package name */
    public final i f57e = new i(this);

    /* renamed from: f  reason: collision with root package name */
    public int f58f = 0;

    /* renamed from: g  reason: collision with root package name */
    public boolean f59g = false;
    public final h h = new h(this);

    /* renamed from: i  reason: collision with root package name */
    public final h f60i = new h(this);

    /* renamed from: j  reason: collision with root package name */
    public int f61j = 1;

    public s(g gVar) {
        this.f54b = gVar;
    }

    public static void a(h hVar, h hVar2, int i2) {
        hVar.f31l.add(hVar2);
        hVar.f26f = i2;
        hVar2.f30k.add(hVar);
    }

    public static h f(C0821e eVar) {
        C0821e eVar2 = eVar.f7699f;
        if (eVar2 == null) {
            return null;
        }
        int ordinal = eVar2.f7698e.ordinal();
        g gVar = eVar2.f7697d;
        if (ordinal == 1) {
            return gVar.f7738d.h;
        }
        if (ordinal == 2) {
            return gVar.f7740e.h;
        }
        if (ordinal == 3) {
            return gVar.f7738d.f60i;
        }
        if (ordinal == 4) {
            return gVar.f7740e.f60i;
        }
        if (ordinal != 5) {
            return null;
        }
        return gVar.f7740e.f37k;
    }

    public static h g(C0821e eVar, int i2) {
        s sVar;
        C0821e eVar2 = eVar.f7699f;
        if (eVar2 == null) {
            return null;
        }
        g gVar = eVar2.f7697d;
        if (i2 == 0) {
            sVar = gVar.f7738d;
        } else {
            sVar = gVar.f7740e;
        }
        int ordinal = eVar2.f7698e.ordinal();
        if (ordinal == 1 || ordinal == 2) {
            return sVar.h;
        }
        if (ordinal == 3 || ordinal == 4) {
            return sVar.f60i;
        }
        return null;
    }

    public abstract void applyToWidget();

    public final void b(h hVar, h hVar2, int i2, i iVar) {
        hVar.f31l.add(hVar2);
        hVar.f31l.add(this.f57e);
        hVar.h = i2;
        hVar.f28i = iVar;
        hVar2.f30k.add(hVar);
        iVar.f30k.add(hVar);
    }

    public abstract void c();

    public abstract void d();

    public final int e(int i2, int i3) {
        if (i3 == 0) {
            g gVar = this.f54b;
            int i4 = gVar.f7777x;
            int max = Math.max(gVar.f7775w, i2);
            if (i4 > 0) {
                max = Math.min(i4, i2);
            }
            if (max != i2) {
                return max;
            }
        } else {
            g gVar2 = this.f54b;
            int i5 = gVar2.f7707A;
            int max2 = Math.max(gVar2.f7781z, i2);
            if (i5 > 0) {
                max2 = Math.min(i5, i2);
            }
            if (max2 != i2) {
                return max2;
            }
        }
        return i2;
    }

    public long h() {
        i iVar = this.f57e;
        if (iVar.f29j) {
            return (long) iVar.f27g;
        }
        return 0;
    }

    public abstract boolean i();

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0053, code lost:
        if (r10.f53a == 3) goto L_0x00b4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(z.C0821e r13, z.C0821e r14, int r15) {
        /*
            r12 = this;
            A.h r0 = f(r13)
            A.h r1 = f(r14)
            boolean r2 = r0.f29j
            if (r2 == 0) goto L_0x00ef
            boolean r2 = r1.f29j
            if (r2 != 0) goto L_0x0012
            goto L_0x00ef
        L_0x0012:
            int r2 = r0.f27g
            int r13 = r13.d()
            int r13 = r13 + r2
            int r2 = r1.f27g
            int r14 = r14.d()
            int r2 = r2 - r14
            int r14 = r2 - r13
            A.i r3 = r12.f57e
            boolean r4 = r3.f29j
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r4 != 0) goto L_0x00b4
            z.f r4 = r12.f56d
            z.f r6 = z.C0822f.f7704c
            if (r4 != r6) goto L_0x00b4
            int r4 = r12.f53a
            if (r4 == 0) goto L_0x00ad
            r7 = 1
            if (r4 == r7) goto L_0x009f
            r8 = 2
            if (r4 == r8) goto L_0x0076
            r8 = 3
            if (r4 == r8) goto L_0x003f
            goto L_0x00b4
        L_0x003f:
            z.g r4 = r12.f54b
            A.n r9 = r4.f7738d
            z.f r10 = r9.f56d
            if (r10 != r6) goto L_0x0056
            int r10 = r9.f53a
            if (r10 != r8) goto L_0x0056
            A.p r10 = r4.f7740e
            z.f r11 = r10.f56d
            if (r11 != r6) goto L_0x0056
            int r6 = r10.f53a
            if (r6 != r8) goto L_0x0056
            goto L_0x00b4
        L_0x0056:
            if (r15 != 0) goto L_0x005a
            A.p r9 = r4.f7740e
        L_0x005a:
            A.i r6 = r9.f57e
            boolean r8 = r6.f29j
            if (r8 == 0) goto L_0x00b4
            float r4 = r4.f7733a0
            if (r15 != r7) goto L_0x006b
            int r6 = r6.f27g
            float r6 = (float) r6
            float r6 = r6 / r4
            float r6 = r6 + r5
            int r4 = (int) r6
            goto L_0x0072
        L_0x006b:
            int r6 = r6.f27g
            float r6 = (float) r6
            float r4 = r4 * r6
            float r4 = r4 + r5
            int r4 = (int) r4
        L_0x0072:
            r3.resolve(r4)
            goto L_0x00b4
        L_0x0076:
            z.g r4 = r12.f54b
            z.g r6 = r4.f7729X
            if (r6 == 0) goto L_0x00b4
            if (r15 != 0) goto L_0x0081
            A.n r6 = r6.f7738d
            goto L_0x0083
        L_0x0081:
            A.p r6 = r6.f7740e
        L_0x0083:
            A.i r6 = r6.f57e
            boolean r7 = r6.f29j
            if (r7 == 0) goto L_0x00b4
            if (r15 != 0) goto L_0x008e
            float r4 = r4.f7779y
            goto L_0x0090
        L_0x008e:
            float r4 = r4.f7708B
        L_0x0090:
            int r6 = r6.f27g
            float r6 = (float) r6
            float r6 = r6 * r4
            float r6 = r6 + r5
            int r4 = (int) r6
            int r4 = r12.e(r4, r15)
            r3.resolve(r4)
            goto L_0x00b4
        L_0x009f:
            int r4 = r3.f32m
            int r4 = r12.e(r4, r15)
            int r4 = java.lang.Math.min(r4, r14)
            r3.resolve(r4)
            goto L_0x00b4
        L_0x00ad:
            int r4 = r12.e(r14, r15)
            r3.resolve(r4)
        L_0x00b4:
            boolean r4 = r3.f29j
            if (r4 != 0) goto L_0x00b9
            goto L_0x00ef
        L_0x00b9:
            int r4 = r3.f27g
            A.h r6 = r12.f60i
            A.h r7 = r12.h
            if (r4 != r14) goto L_0x00c8
            r7.resolve(r13)
            r6.resolve(r2)
            return
        L_0x00c8:
            if (r15 != 0) goto L_0x00cf
            z.g r14 = r12.f54b
            float r14 = r14.f7750j0
            goto L_0x00d3
        L_0x00cf:
            z.g r14 = r12.f54b
            float r14 = r14.f7752k0
        L_0x00d3:
            if (r0 != r1) goto L_0x00db
            int r13 = r0.f27g
            int r2 = r1.f27g
            r14 = 1056964608(0x3f000000, float:0.5)
        L_0x00db:
            int r2 = r2 - r13
            int r2 = r2 - r4
            float r13 = (float) r13
            float r13 = r13 + r5
            float r15 = (float) r2
            float r15 = r15 * r14
            float r15 = r15 + r13
            int r13 = (int) r15
            r7.resolve(r13)
            int r13 = r7.f27g
            int r14 = r3.f27g
            int r13 = r13 + r14
            r6.resolve(r13)
        L_0x00ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A.s.j(z.e, z.e, int):void");
    }

    public void update(e eVar) {
    }
}
