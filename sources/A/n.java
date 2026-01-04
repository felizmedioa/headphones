package A;

import z.C0822f;
import z.g;

public class n extends s {

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f34k = new int[2];

    public n(g gVar) {
        super(gVar);
        this.h.f25e = 4;
        this.f60i.f25e = 5;
        this.f58f = 0;
    }

    public static void k(int[] iArr, int i2, int i3, int i4, int i5, float f2, int i6) {
        int i7 = i3 - i2;
        int i8 = i5 - i4;
        if (i6 == -1) {
            int i9 = (int) ((((float) i8) * f2) + 0.5f);
            int i10 = (int) ((((float) i7) / f2) + 0.5f);
            if (i9 <= i7) {
                iArr[0] = i9;
                iArr[1] = i8;
            } else if (i10 <= i8) {
                iArr[0] = i7;
                iArr[1] = i10;
            }
        } else if (i6 == 0) {
            iArr[0] = (int) ((((float) i8) * f2) + 0.5f);
            iArr[1] = i8;
        } else if (i6 == 1) {
            iArr[0] = i7;
            iArr[1] = (int) ((((float) i7) * f2) + 0.5f);
        }
    }

    public void applyToWidget() {
        h hVar = this.h;
        if (hVar.f29j) {
            this.f54b.setX(hVar.f27g);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007d, code lost:
        r0 = r11.f54b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r11 = this;
            z.g r0 = r11.f54b
            boolean r1 = r0.f7732a
            A.i r2 = r11.f57e
            if (r1 == 0) goto L_0x000f
            int r0 = r0.k()
            r2.resolve(r0)
        L_0x000f:
            boolean r0 = r2.f29j
            z.f r1 = z.C0822f.f7705d
            z.f r3 = z.C0822f.f7704c
            z.f r4 = z.C0822f.f7702a
            A.h r5 = r11.f60i
            A.h r6 = r11.h
            r7 = 0
            if (r0 != 0) goto L_0x0079
            z.g r0 = r11.f54b
            z.f[] r8 = r0.f7728W
            r8 = r8[r7]
            r11.f56d = r8
            if (r8 == r3) goto L_0x00a9
            if (r8 != r1) goto L_0x006f
            z.g r9 = r0.f7729X
            if (r9 == 0) goto L_0x006f
            z.f[] r10 = r9.f7728W
            r10 = r10[r7]
            if (r10 == r4) goto L_0x0036
            if (r10 != r1) goto L_0x006f
        L_0x0036:
            int r0 = r9.k()
            z.g r1 = r11.f54b
            z.e r1 = r1.f7718L
            int r1 = r1.d()
            int r0 = r0 - r1
            z.g r1 = r11.f54b
            z.e r1 = r1.N
            int r1 = r1.d()
            int r0 = r0 - r1
            A.n r1 = r9.f7738d
            A.h r1 = r1.h
            z.g r3 = r11.f54b
            z.e r3 = r3.f7718L
            int r3 = r3.d()
            A.s.a(r6, r1, r3)
            A.n r1 = r9.f7738d
            A.h r1 = r1.f60i
            z.g r3 = r11.f54b
            z.e r3 = r3.N
            int r3 = r3.d()
            int r3 = -r3
            A.s.a(r5, r1, r3)
            r2.resolve(r0)
            return
        L_0x006f:
            if (r8 != r4) goto L_0x00a9
            int r0 = r0.k()
            r2.resolve(r0)
            goto L_0x00a9
        L_0x0079:
            z.f r0 = r11.f56d
            if (r0 != r1) goto L_0x00a9
            z.g r0 = r11.f54b
            z.g r8 = r0.f7729X
            if (r8 == 0) goto L_0x00a9
            z.f[] r9 = r8.f7728W
            r9 = r9[r7]
            if (r9 == r4) goto L_0x008b
            if (r9 != r1) goto L_0x00a9
        L_0x008b:
            A.n r1 = r8.f7738d
            A.h r1 = r1.h
            z.e r0 = r0.f7718L
            int r0 = r0.d()
            A.s.a(r6, r1, r0)
            A.n r0 = r8.f7738d
            A.h r0 = r0.f60i
            z.g r1 = r11.f54b
            z.e r1 = r1.N
            int r1 = r1.d()
            int r1 = -r1
            A.s.a(r5, r0, r1)
            return
        L_0x00a9:
            boolean r0 = r2.f29j
            r1 = 1
            if (r0 == 0) goto L_0x017d
            z.g r0 = r11.f54b
            boolean r4 = r0.f7732a
            if (r4 == 0) goto L_0x017d
            z.e[] r3 = r0.f7725T
            r4 = r3[r7]
            z.e r8 = r4.f7699f
            if (r8 == 0) goto L_0x011a
            r9 = r3[r1]
            z.e r9 = r9.f7699f
            if (r9 == 0) goto L_0x011a
            boolean r0 = r0.q()
            if (r0 == 0) goto L_0x00e2
            z.g r0 = r11.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r7]
            int r0 = r0.d()
            r6.f26f = r0
            z.g r0 = r11.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r1]
            int r0 = r0.d()
            int r0 = -r0
            r5.f26f = r0
            return
        L_0x00e2:
            z.g r0 = r11.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r7]
            A.h r0 = A.s.f(r0)
            if (r0 == 0) goto L_0x00fb
            z.g r2 = r11.f54b
            z.e[] r2 = r2.f7725T
            r2 = r2[r7]
            int r2 = r2.d()
            A.s.a(r6, r0, r2)
        L_0x00fb:
            z.g r0 = r11.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r1]
            A.h r0 = A.s.f(r0)
            if (r0 == 0) goto L_0x0115
            z.g r2 = r11.f54b
            z.e[] r2 = r2.f7725T
            r2 = r2[r1]
            int r2 = r2.d()
            int r2 = -r2
            A.s.a(r5, r0, r2)
        L_0x0115:
            r6.f22b = r1
            r5.f22b = r1
            return
        L_0x011a:
            if (r8 == 0) goto L_0x0135
            A.h r0 = A.s.f(r4)
            if (r0 == 0) goto L_0x0314
            z.g r1 = r11.f54b
            z.e[] r1 = r1.f7725T
            r1 = r1[r7]
            int r1 = r1.d()
            A.s.a(r6, r0, r1)
            int r0 = r2.f27g
            A.s.a(r5, r6, r0)
            return
        L_0x0135:
            r3 = r3[r1]
            z.e r4 = r3.f7699f
            if (r4 == 0) goto L_0x0156
            A.h r0 = A.s.f(r3)
            if (r0 == 0) goto L_0x0314
            z.g r3 = r11.f54b
            z.e[] r3 = r3.f7725T
            r1 = r3[r1]
            int r1 = r1.d()
            int r1 = -r1
            A.s.a(r5, r0, r1)
            int r0 = r2.f27g
            int r0 = -r0
            A.s.a(r6, r5, r0)
            return
        L_0x0156:
            boolean r1 = r0 instanceof z.l
            if (r1 != 0) goto L_0x0314
            z.g r1 = r0.f7729X
            if (r1 == 0) goto L_0x0314
            z.d r1 = z.C0820d.f7691f
            z.e r0 = r0.d(r1)
            z.e r0 = r0.f7699f
            if (r0 != 0) goto L_0x0314
            z.g r0 = r11.f54b
            z.g r1 = r0.f7729X
            A.n r1 = r1.f7738d
            A.h r1 = r1.h
            int r0 = r0.l()
            A.s.a(r6, r1, r0)
            int r0 = r2.f27g
            A.s.a(r5, r6, r0)
            return
        L_0x017d:
            z.f r0 = r11.f56d
            if (r0 != r3) goto L_0x0274
            z.g r0 = r11.f54b
            int r3 = r0.f7769t
            r4 = 2
            if (r3 == r4) goto L_0x0255
            r4 = 3
            if (r3 == r4) goto L_0x018d
            goto L_0x0274
        L_0x018d:
            int r3 = r0.f7771u
            if (r3 != r4) goto L_0x021a
            r6.f21a = r11
            r5.f21a = r11
            A.p r3 = r0.f7740e
            A.h r4 = r3.h
            r4.f21a = r11
            A.h r3 = r3.f60i
            r3.f21a = r11
            r2.f21a = r11
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x01ef
            java.util.ArrayList r0 = r2.f31l
            z.g r3 = r11.f54b
            A.p r3 = r3.f7740e
            A.i r3 = r3.f57e
            r0.add(r3)
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.i r0 = r0.f57e
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.i r3 = r0.f57e
            r3.f21a = r11
            java.util.ArrayList r3 = r2.f31l
            A.h r0 = r0.h
            r3.add(r0)
            java.util.ArrayList r0 = r2.f31l
            z.g r3 = r11.f54b
            A.p r3 = r3.f7740e
            A.h r3 = r3.f60i
            r0.add(r3)
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.h r0 = r0.h
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.h r0 = r0.f60i
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            goto L_0x0274
        L_0x01ef:
            z.g r0 = r11.f54b
            boolean r0 = r0.q()
            if (r0 == 0) goto L_0x020e
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.i r0 = r0.f57e
            java.util.ArrayList r0 = r0.f31l
            r0.add(r2)
            java.util.ArrayList r0 = r2.f30k
            z.g r3 = r11.f54b
            A.p r3 = r3.f7740e
            A.i r3 = r3.f57e
            r0.add(r3)
            goto L_0x0274
        L_0x020e:
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.i r0 = r0.f57e
            java.util.ArrayList r0 = r0.f31l
            r0.add(r2)
            goto L_0x0274
        L_0x021a:
            A.p r0 = r0.f7740e
            A.i r0 = r0.f57e
            java.util.ArrayList r3 = r2.f31l
            r3.add(r0)
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.h r0 = r0.h
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            z.g r0 = r11.f54b
            A.p r0 = r0.f7740e
            A.h r0 = r0.f60i
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            r2.f22b = r1
            java.util.ArrayList r0 = r2.f30k
            r0.add(r6)
            java.util.ArrayList r0 = r2.f30k
            r0.add(r5)
            java.util.ArrayList r0 = r6.f31l
            r0.add(r2)
            java.util.ArrayList r0 = r5.f31l
            r0.add(r2)
            goto L_0x0274
        L_0x0255:
            z.g r0 = r0.f7729X
            if (r0 != 0) goto L_0x025a
            goto L_0x0274
        L_0x025a:
            A.p r0 = r0.f7740e
            A.i r0 = r0.f57e
            java.util.ArrayList r3 = r2.f31l
            r3.add(r0)
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            r2.f22b = r1
            java.util.ArrayList r0 = r2.f30k
            r0.add(r6)
            java.util.ArrayList r0 = r2.f30k
            r0.add(r5)
        L_0x0274:
            z.g r0 = r11.f54b
            z.e[] r3 = r0.f7725T
            r4 = r3[r7]
            z.e r8 = r4.f7699f
            if (r8 == 0) goto L_0x02c6
            r9 = r3[r1]
            z.e r9 = r9.f7699f
            if (r9 == 0) goto L_0x02c6
            boolean r0 = r0.q()
            if (r0 == 0) goto L_0x02a4
            z.g r0 = r11.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r7]
            int r0 = r0.d()
            r6.f26f = r0
            z.g r0 = r11.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r1]
            int r0 = r0.d()
            int r0 = -r0
            r5.f26f = r0
            return
        L_0x02a4:
            z.g r0 = r11.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r7]
            A.h r0 = A.s.f(r0)
            z.g r2 = r11.f54b
            z.e[] r2 = r2.f7725T
            r1 = r2[r1]
            A.h r1 = A.s.f(r1)
            if (r0 == 0) goto L_0x02bd
            r0.addDependency(r11)
        L_0x02bd:
            if (r1 == 0) goto L_0x02c2
            r1.addDependency(r11)
        L_0x02c2:
            r0 = 4
            r11.f61j = r0
            return
        L_0x02c6:
            if (r8 == 0) goto L_0x02df
            A.h r0 = A.s.f(r4)
            if (r0 == 0) goto L_0x0314
            z.g r3 = r11.f54b
            z.e[] r3 = r3.f7725T
            r3 = r3[r7]
            int r3 = r3.d()
            A.s.a(r6, r0, r3)
            r11.b(r5, r6, r1, r2)
            return
        L_0x02df:
            r3 = r3[r1]
            z.e r4 = r3.f7699f
            if (r4 == 0) goto L_0x02fe
            A.h r0 = A.s.f(r3)
            if (r0 == 0) goto L_0x0314
            z.g r3 = r11.f54b
            z.e[] r3 = r3.f7725T
            r1 = r3[r1]
            int r1 = r1.d()
            int r1 = -r1
            A.s.a(r5, r0, r1)
            r0 = -1
            r11.b(r6, r5, r0, r2)
            return
        L_0x02fe:
            boolean r3 = r0 instanceof z.l
            if (r3 != 0) goto L_0x0314
            z.g r3 = r0.f7729X
            if (r3 == 0) goto L_0x0314
            A.n r3 = r3.f7738d
            A.h r3 = r3.h
            int r0 = r0.l()
            A.s.a(r6, r3, r0)
            r11.b(r5, r6, r1, r2)
        L_0x0314:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A.n.c():void");
    }

    public final void d() {
        this.f55c = null;
        this.h.clear();
        this.f60i.clear();
        this.f57e.clear();
        this.f59g = false;
    }

    public final boolean i() {
        if (this.f56d != C0822f.f7704c || this.f54b.f7769t == 0) {
            return true;
        }
        return false;
    }

    public final void l() {
        this.f59g = false;
        h hVar = this.h;
        hVar.clear();
        hVar.f29j = false;
        h hVar2 = this.f60i;
        hVar2.clear();
        hVar2.f29j = false;
        this.f57e.f29j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f54b.f7760o0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0248, code lost:
        if (r8 != 1) goto L_0x02ac;
     */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x02b6  */
    /* JADX WARNING: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void update(A.e r24) {
        /*
            r23 = this;
            r0 = r23
            int r1 = r0.f61j
            int r1 = A.g.a(r1)
            r2 = 0
            r3 = 3
            if (r1 == r3) goto L_0x0390
            A.i r1 = r0.f57e
            boolean r4 = r1.f29j
            z.f r5 = z.C0822f.f7704c
            A.h r6 = r0.h
            A.h r7 = r0.f60i
            r8 = 1056964608(0x3f000000, float:0.5)
            r9 = 1
            if (r4 != 0) goto L_0x0028
            z.f r4 = r0.f56d
            if (r4 != r5) goto L_0x0028
            z.g r4 = r0.f54b
            int r10 = r4.f7769t
            r11 = 2
            if (r10 == r11) goto L_0x0291
            if (r10 == r3) goto L_0x002c
        L_0x0028:
            r24 = 1056964608(0x3f000000, float:0.5)
            goto L_0x02ac
        L_0x002c:
            int r10 = r4.f7771u
            r11 = -1
            if (r10 == 0) goto L_0x0065
            if (r10 != r3) goto L_0x0034
            goto L_0x0065
        L_0x0034:
            int r3 = r4.f7735b0
            if (r3 == r11) goto L_0x0057
            if (r3 == 0) goto L_0x004c
            if (r3 == r9) goto L_0x003e
            r3 = 0
            goto L_0x0061
        L_0x003e:
            A.p r3 = r4.f7740e
            A.i r3 = r3.f57e
            int r3 = r3.f27g
            float r3 = (float) r3
            float r4 = r4.f7733a0
        L_0x0047:
            float r3 = r3 * r4
        L_0x0049:
            float r3 = r3 + r8
            int r3 = (int) r3
            goto L_0x0061
        L_0x004c:
            A.p r3 = r4.f7740e
            A.i r3 = r3.f57e
            int r3 = r3.f27g
            float r3 = (float) r3
            float r4 = r4.f7733a0
            float r3 = r3 / r4
            goto L_0x0049
        L_0x0057:
            A.p r3 = r4.f7740e
            A.i r3 = r3.f57e
            int r3 = r3.f27g
            float r3 = (float) r3
            float r4 = r4.f7733a0
            goto L_0x0047
        L_0x0061:
            r1.resolve(r3)
            goto L_0x0028
        L_0x0065:
            A.p r3 = r4.f7740e
            A.h r10 = r3.h
            A.h r3 = r3.f60i
            z.e r12 = r4.f7718L
            z.e r12 = r12.f7699f
            if (r12 == 0) goto L_0x0073
            r12 = 1
            goto L_0x0074
        L_0x0073:
            r12 = 0
        L_0x0074:
            z.e r13 = r4.f7719M
            z.e r13 = r13.f7699f
            if (r13 == 0) goto L_0x007c
            r13 = 1
            goto L_0x007d
        L_0x007c:
            r13 = 0
        L_0x007d:
            z.e r14 = r4.N
            z.e r14 = r14.f7699f
            if (r14 == 0) goto L_0x0085
            r14 = 1
            goto L_0x0086
        L_0x0085:
            r14 = 0
        L_0x0086:
            z.e r15 = r4.f7720O
            z.e r15 = r15.f7699f
            if (r15 == 0) goto L_0x0090
            r15 = 1
        L_0x008d:
            r24 = 1056964608(0x3f000000, float:0.5)
            goto L_0x0092
        L_0x0090:
            r15 = 0
            goto L_0x008d
        L_0x0092:
            int r8 = r4.f7735b0
            if (r12 == 0) goto L_0x01a0
            if (r13 == 0) goto L_0x01a0
            if (r14 == 0) goto L_0x01a0
            if (r15 == 0) goto L_0x01a0
            float r4 = r4.f7733a0
            boolean r11 = r10.f29j
            int[] r16 = f34k
            if (r11 == 0) goto L_0x00f2
            boolean r11 = r3.f29j
            if (r11 == 0) goto L_0x00f2
            boolean r5 = r6.f23c
            if (r5 == 0) goto L_0x038f
            boolean r5 = r7.f23c
            if (r5 != 0) goto L_0x00b2
            goto L_0x038f
        L_0x00b2:
            java.util.ArrayList r5 = r6.f31l
            java.lang.Object r5 = r5.get(r2)
            A.h r5 = (A.h) r5
            int r5 = r5.f27g
            int r6 = r6.f26f
            int r17 = r5 + r6
            java.util.ArrayList r5 = r7.f31l
            java.lang.Object r5 = r5.get(r2)
            A.h r5 = (A.h) r5
            int r5 = r5.f27g
            int r6 = r7.f26f
            int r18 = r5 - r6
            int r5 = r10.f27g
            int r6 = r10.f26f
            int r19 = r5 + r6
            int r5 = r3.f27g
            int r3 = r3.f26f
            int r20 = r5 - r3
            r21 = r4
            r22 = r8
            k(r16, r17, r18, r19, r20, r21, r22)
            r2 = r16[r2]
            r1.resolve(r2)
            z.g r1 = r0.f54b
            A.p r1 = r1.f7740e
            A.i r1 = r1.f57e
            r2 = r16[r9]
            r1.resolve(r2)
            return
        L_0x00f2:
            r21 = r4
            r22 = r8
            boolean r4 = r6.f29j
            java.util.ArrayList r8 = r10.f31l
            if (r4 == 0) goto L_0x0143
            boolean r4 = r7.f29j
            if (r4 == 0) goto L_0x0143
            boolean r4 = r10.f23c
            if (r4 == 0) goto L_0x038f
            boolean r4 = r3.f23c
            if (r4 != 0) goto L_0x010a
            goto L_0x038f
        L_0x010a:
            int r4 = r6.f27g
            int r11 = r6.f26f
            int r17 = r4 + r11
            int r4 = r7.f27g
            int r11 = r7.f26f
            int r18 = r4 - r11
            java.lang.Object r4 = r8.get(r2)
            A.h r4 = (A.h) r4
            int r4 = r4.f27g
            int r11 = r10.f26f
            int r19 = r4 + r11
            java.util.ArrayList r4 = r3.f31l
            java.lang.Object r4 = r4.get(r2)
            A.h r4 = (A.h) r4
            int r4 = r4.f27g
            int r11 = r3.f26f
            int r20 = r4 - r11
            k(r16, r17, r18, r19, r20, r21, r22)
            r4 = r16[r2]
            r1.resolve(r4)
            z.g r4 = r0.f54b
            A.p r4 = r4.f7740e
            A.i r4 = r4.f57e
            r11 = r16[r9]
            r4.resolve(r11)
        L_0x0143:
            boolean r4 = r6.f23c
            if (r4 == 0) goto L_0x038f
            boolean r4 = r7.f23c
            if (r4 == 0) goto L_0x038f
            boolean r4 = r10.f23c
            if (r4 == 0) goto L_0x038f
            boolean r4 = r3.f23c
            if (r4 != 0) goto L_0x0155
            goto L_0x038f
        L_0x0155:
            java.util.ArrayList r4 = r6.f31l
            java.lang.Object r4 = r4.get(r2)
            A.h r4 = (A.h) r4
            int r4 = r4.f27g
            int r11 = r6.f26f
            int r17 = r4 + r11
            java.util.ArrayList r4 = r7.f31l
            java.lang.Object r4 = r4.get(r2)
            A.h r4 = (A.h) r4
            int r4 = r4.f27g
            int r11 = r7.f26f
            int r18 = r4 - r11
            java.lang.Object r4 = r8.get(r2)
            A.h r4 = (A.h) r4
            int r4 = r4.f27g
            int r8 = r10.f26f
            int r19 = r4 + r8
            java.util.ArrayList r4 = r3.f31l
            java.lang.Object r4 = r4.get(r2)
            A.h r4 = (A.h) r4
            int r4 = r4.f27g
            int r3 = r3.f26f
            int r20 = r4 - r3
            k(r16, r17, r18, r19, r20, r21, r22)
            r3 = r16[r2]
            r1.resolve(r3)
            z.g r3 = r0.f54b
            A.p r3 = r3.f7740e
            A.i r3 = r3.f57e
            r4 = r16[r9]
            r3.resolve(r4)
            goto L_0x02ac
        L_0x01a0:
            if (r12 == 0) goto L_0x021a
            if (r14 == 0) goto L_0x021a
            boolean r3 = r6.f23c
            if (r3 == 0) goto L_0x038f
            boolean r3 = r7.f23c
            if (r3 != 0) goto L_0x01ae
            goto L_0x038f
        L_0x01ae:
            float r3 = r4.f7733a0
            java.util.ArrayList r4 = r6.f31l
            java.lang.Object r4 = r4.get(r2)
            A.h r4 = (A.h) r4
            int r4 = r4.f27g
            int r10 = r6.f26f
            int r4 = r4 + r10
            java.util.ArrayList r10 = r7.f31l
            java.lang.Object r10 = r10.get(r2)
            A.h r10 = (A.h) r10
            int r10 = r10.f27g
            int r12 = r7.f26f
            int r10 = r10 - r12
            if (r8 == r11) goto L_0x01f6
            if (r8 == 0) goto L_0x01f6
            if (r8 == r9) goto L_0x01d2
            goto L_0x02ac
        L_0x01d2:
            int r10 = r10 - r4
            int r4 = r0.e(r10, r2)
            float r8 = (float) r4
            float r8 = r8 / r3
            float r8 = r8 + r24
            int r8 = (int) r8
            int r10 = r0.e(r8, r9)
            if (r8 == r10) goto L_0x01e8
            float r4 = (float) r10
            float r4 = r4 * r3
            float r4 = r4 + r24
            int r4 = (int) r4
        L_0x01e8:
            r1.resolve(r4)
            z.g r3 = r0.f54b
            A.p r3 = r3.f7740e
            A.i r3 = r3.f57e
            r3.resolve(r10)
            goto L_0x02ac
        L_0x01f6:
            int r10 = r10 - r4
            int r4 = r0.e(r10, r2)
            float r8 = (float) r4
            float r8 = r8 * r3
            float r8 = r8 + r24
            int r8 = (int) r8
            int r10 = r0.e(r8, r9)
            if (r8 == r10) goto L_0x020c
            float r4 = (float) r10
            float r4 = r4 / r3
            float r4 = r4 + r24
            int r4 = (int) r4
        L_0x020c:
            r1.resolve(r4)
            z.g r3 = r0.f54b
            A.p r3 = r3.f7740e
            A.i r3 = r3.f57e
            r3.resolve(r10)
            goto L_0x02ac
        L_0x021a:
            if (r13 == 0) goto L_0x02ac
            if (r15 == 0) goto L_0x02ac
            boolean r12 = r10.f23c
            if (r12 == 0) goto L_0x038f
            boolean r12 = r3.f23c
            if (r12 != 0) goto L_0x0228
            goto L_0x038f
        L_0x0228:
            float r4 = r4.f7733a0
            java.util.ArrayList r12 = r10.f31l
            java.lang.Object r12 = r12.get(r2)
            A.h r12 = (A.h) r12
            int r12 = r12.f27g
            int r10 = r10.f26f
            int r12 = r12 + r10
            java.util.ArrayList r10 = r3.f31l
            java.lang.Object r10 = r10.get(r2)
            A.h r10 = (A.h) r10
            int r10 = r10.f27g
            int r3 = r3.f26f
            int r10 = r10 - r3
            if (r8 == r11) goto L_0x026e
            if (r8 == 0) goto L_0x024b
            if (r8 == r9) goto L_0x026e
            goto L_0x02ac
        L_0x024b:
            int r10 = r10 - r12
            int r3 = r0.e(r10, r9)
            float r8 = (float) r3
            float r8 = r8 * r4
            float r8 = r8 + r24
            int r8 = (int) r8
            int r10 = r0.e(r8, r2)
            if (r8 == r10) goto L_0x0261
            float r3 = (float) r10
            float r3 = r3 / r4
            float r3 = r3 + r24
            int r3 = (int) r3
        L_0x0261:
            r1.resolve(r10)
            z.g r4 = r0.f54b
            A.p r4 = r4.f7740e
            A.i r4 = r4.f57e
            r4.resolve(r3)
            goto L_0x02ac
        L_0x026e:
            int r10 = r10 - r12
            int r3 = r0.e(r10, r9)
            float r8 = (float) r3
            float r8 = r8 / r4
            float r8 = r8 + r24
            int r8 = (int) r8
            int r10 = r0.e(r8, r2)
            if (r8 == r10) goto L_0x0284
            float r3 = (float) r10
            float r3 = r3 * r4
            float r3 = r3 + r24
            int r3 = (int) r3
        L_0x0284:
            r1.resolve(r10)
            z.g r4 = r0.f54b
            A.p r4 = r4.f7740e
            A.i r4 = r4.f57e
            r4.resolve(r3)
            goto L_0x02ac
        L_0x0291:
            r24 = 1056964608(0x3f000000, float:0.5)
            z.g r3 = r4.f7729X
            if (r3 == 0) goto L_0x02ac
            A.n r3 = r3.f7738d
            A.i r3 = r3.f57e
            boolean r8 = r3.f29j
            if (r8 == 0) goto L_0x02ac
            float r4 = r4.f7779y
            int r3 = r3.f27g
            float r3 = (float) r3
            float r3 = r3 * r4
            float r3 = r3 + r24
            int r3 = (int) r3
            r1.resolve(r3)
        L_0x02ac:
            boolean r3 = r6.f23c
            if (r3 == 0) goto L_0x038f
            boolean r3 = r7.f23c
            if (r3 != 0) goto L_0x02b6
            goto L_0x038f
        L_0x02b6:
            boolean r3 = r6.f29j
            if (r3 == 0) goto L_0x02c4
            boolean r3 = r7.f29j
            if (r3 == 0) goto L_0x02c4
            boolean r3 = r1.f29j
            if (r3 == 0) goto L_0x02c4
            goto L_0x038f
        L_0x02c4:
            boolean r3 = r1.f29j
            if (r3 != 0) goto L_0x02fe
            z.f r3 = r0.f56d
            if (r3 != r5) goto L_0x02fe
            z.g r3 = r0.f54b
            int r4 = r3.f7769t
            if (r4 != 0) goto L_0x02fe
            boolean r3 = r3.q()
            if (r3 != 0) goto L_0x02fe
            java.util.ArrayList r3 = r6.f31l
            java.lang.Object r3 = r3.get(r2)
            A.h r3 = (A.h) r3
            java.util.ArrayList r4 = r7.f31l
            java.lang.Object r2 = r4.get(r2)
            A.h r2 = (A.h) r2
            int r3 = r3.f27g
            int r4 = r6.f26f
            int r3 = r3 + r4
            int r2 = r2.f27g
            int r4 = r7.f26f
            int r2 = r2 + r4
            int r4 = r2 - r3
            r6.resolve(r3)
            r7.resolve(r2)
            r1.resolve(r4)
            return
        L_0x02fe:
            boolean r3 = r1.f29j
            if (r3 != 0) goto L_0x034e
            z.f r3 = r0.f56d
            if (r3 != r5) goto L_0x034e
            int r3 = r0.f53a
            if (r3 != r9) goto L_0x034e
            java.util.ArrayList r3 = r6.f31l
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x034e
            java.util.ArrayList r3 = r7.f31l
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x034e
            java.util.ArrayList r3 = r6.f31l
            java.lang.Object r3 = r3.get(r2)
            A.h r3 = (A.h) r3
            java.util.ArrayList r4 = r7.f31l
            java.lang.Object r4 = r4.get(r2)
            A.h r4 = (A.h) r4
            int r3 = r3.f27g
            int r5 = r6.f26f
            int r3 = r3 + r5
            int r4 = r4.f27g
            int r5 = r7.f26f
            int r4 = r4 + r5
            int r4 = r4 - r3
            int r3 = r1.f32m
            int r3 = java.lang.Math.min(r4, r3)
            z.g r4 = r0.f54b
            int r5 = r4.f7777x
            int r4 = r4.f7775w
            int r3 = java.lang.Math.max(r4, r3)
            if (r5 <= 0) goto L_0x034b
            int r3 = java.lang.Math.min(r5, r3)
        L_0x034b:
            r1.resolve(r3)
        L_0x034e:
            boolean r3 = r1.f29j
            if (r3 != 0) goto L_0x0353
            goto L_0x038f
        L_0x0353:
            java.util.ArrayList r3 = r6.f31l
            java.lang.Object r3 = r3.get(r2)
            A.h r3 = (A.h) r3
            java.util.ArrayList r4 = r7.f31l
            java.lang.Object r2 = r4.get(r2)
            A.h r2 = (A.h) r2
            int r4 = r3.f27g
            int r5 = r6.f26f
            int r5 = r5 + r4
            int r8 = r2.f27g
            int r9 = r7.f26f
            int r9 = r9 + r8
            z.g r10 = r0.f54b
            float r10 = r10.f7750j0
            if (r3 != r2) goto L_0x0376
            r10 = 1056964608(0x3f000000, float:0.5)
            goto L_0x0378
        L_0x0376:
            r4 = r5
            r8 = r9
        L_0x0378:
            int r8 = r8 - r4
            int r2 = r1.f27g
            int r8 = r8 - r2
            float r2 = (float) r4
            float r2 = r2 + r24
            float r3 = (float) r8
            float r3 = r3 * r10
            float r3 = r3 + r2
            int r2 = (int) r3
            r6.resolve(r2)
            int r2 = r6.f27g
            int r1 = r1.f27g
            int r2 = r2 + r1
            r7.resolve(r2)
        L_0x038f:
            return
        L_0x0390:
            z.g r1 = r0.f54b
            z.e r3 = r1.f7718L
            z.e r1 = r1.N
            r0.j(r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A.n.update(A.e):void");
    }
}
