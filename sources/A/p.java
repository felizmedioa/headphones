package A;

import z.C0822f;
import z.g;

public class p extends s {

    /* renamed from: k  reason: collision with root package name */
    public final h f37k;

    /* renamed from: l  reason: collision with root package name */
    public a f38l = null;

    public p(g gVar) {
        super(gVar);
        h hVar = new h(this);
        this.f37k = hVar;
        this.h.f25e = 6;
        this.f60i.f25e = 7;
        hVar.f25e = 8;
        this.f58f = 1;
    }

    public void applyToWidget() {
        h hVar = this.h;
        if (hVar.f29j) {
            this.f54b.setY(hVar.f27g);
        }
    }

    /* JADX WARNING: type inference failed for: r0v124, types: [A.a, A.i] */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008c, code lost:
        r0 = r15.f54b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r15 = this;
            z.g r0 = r15.f54b
            boolean r1 = r0.f7732a
            A.i r2 = r15.f57e
            if (r1 == 0) goto L_0x000f
            int r0 = r0.f()
            r2.resolve(r0)
        L_0x000f:
            boolean r0 = r2.f29j
            z.f r1 = z.C0822f.f7705d
            z.f r3 = z.C0822f.f7702a
            z.f r4 = z.C0822f.f7704c
            A.h r5 = r15.f60i
            A.h r6 = r15.h
            r7 = 1
            if (r0 != 0) goto L_0x0088
            z.g r0 = r15.f54b
            z.f[] r8 = r0.f7728W
            r8 = r8[r7]
            r15.f56d = r8
            boolean r0 = r0.f7713G
            if (r0 == 0) goto L_0x0031
            A.a r0 = new A.a
            r0.<init>(r15)
            r15.f38l = r0
        L_0x0031:
            z.f r0 = r15.f56d
            if (r0 == r4) goto L_0x00b6
            if (r0 != r1) goto L_0x007c
            z.g r1 = r15.f54b
            z.g r1 = r1.f7729X
            if (r1 == 0) goto L_0x007c
            z.f[] r8 = r1.f7728W
            r8 = r8[r7]
            if (r8 != r3) goto L_0x007c
            int r0 = r1.f()
            z.g r3 = r15.f54b
            z.e r3 = r3.f7719M
            int r3 = r3.d()
            int r0 = r0 - r3
            z.g r3 = r15.f54b
            z.e r3 = r3.f7720O
            int r3 = r3.d()
            int r0 = r0 - r3
            A.p r3 = r1.f7740e
            A.h r3 = r3.h
            z.g r4 = r15.f54b
            z.e r4 = r4.f7719M
            int r4 = r4.d()
            A.s.a(r6, r3, r4)
            A.p r1 = r1.f7740e
            A.h r1 = r1.f60i
            z.g r3 = r15.f54b
            z.e r3 = r3.f7720O
            int r3 = r3.d()
            int r3 = -r3
            A.s.a(r5, r1, r3)
            r2.resolve(r0)
            return
        L_0x007c:
            if (r0 != r3) goto L_0x00b6
            z.g r0 = r15.f54b
            int r0 = r0.f()
            r2.resolve(r0)
            goto L_0x00b6
        L_0x0088:
            z.f r0 = r15.f56d
            if (r0 != r1) goto L_0x00b6
            z.g r0 = r15.f54b
            z.g r1 = r0.f7729X
            if (r1 == 0) goto L_0x00b6
            z.f[] r8 = r1.f7728W
            r8 = r8[r7]
            if (r8 != r3) goto L_0x00b6
            A.p r2 = r1.f7740e
            A.h r2 = r2.h
            z.e r0 = r0.f7719M
            int r0 = r0.d()
            A.s.a(r6, r2, r0)
            A.p r0 = r1.f7740e
            A.h r0 = r0.f60i
            z.g r1 = r15.f54b
            z.e r1 = r1.f7720O
            int r1 = r1.d()
            int r1 = -r1
            A.s.a(r5, r0, r1)
            return
        L_0x00b6:
            boolean r0 = r2.f29j
            A.h r1 = r15.f37k
            r3 = 4
            r8 = 0
            r9 = 2
            r10 = 3
            if (r0 == 0) goto L_0x01d8
            z.g r11 = r15.f54b
            boolean r12 = r11.f7732a
            if (r12 == 0) goto L_0x01d8
            z.e[] r0 = r11.f7725T
            r4 = r0[r9]
            z.e r12 = r4.f7699f
            if (r12 == 0) goto L_0x0137
            r13 = r0[r10]
            z.e r13 = r13.f7699f
            if (r13 == 0) goto L_0x0137
            boolean r0 = r11.r()
            if (r0 == 0) goto L_0x00f4
            z.g r0 = r15.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r9]
            int r0 = r0.d()
            r6.f26f = r0
            z.g r0 = r15.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r10]
            int r0 = r0.d()
            int r0 = -r0
            r5.f26f = r0
            goto L_0x012b
        L_0x00f4:
            z.g r0 = r15.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r9]
            A.h r0 = A.s.f(r0)
            if (r0 == 0) goto L_0x010d
            z.g r2 = r15.f54b
            z.e[] r2 = r2.f7725T
            r2 = r2[r9]
            int r2 = r2.d()
            A.s.a(r6, r0, r2)
        L_0x010d:
            z.g r0 = r15.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r10]
            A.h r0 = A.s.f(r0)
            if (r0 == 0) goto L_0x0127
            z.g r2 = r15.f54b
            z.e[] r2 = r2.f7725T
            r2 = r2[r10]
            int r2 = r2.d()
            int r2 = -r2
            A.s.a(r5, r0, r2)
        L_0x0127:
            r6.f22b = r7
            r5.f22b = r7
        L_0x012b:
            z.g r0 = r15.f54b
            boolean r2 = r0.f7713G
            if (r2 == 0) goto L_0x036e
            int r0 = r0.f7745g0
            A.s.a(r1, r6, r0)
            return
        L_0x0137:
            if (r12 == 0) goto L_0x015d
            A.h r0 = A.s.f(r4)
            if (r0 == 0) goto L_0x036e
            z.g r3 = r15.f54b
            z.e[] r3 = r3.f7725T
            r3 = r3[r9]
            int r3 = r3.d()
            A.s.a(r6, r0, r3)
            int r0 = r2.f27g
            A.s.a(r5, r6, r0)
            z.g r0 = r15.f54b
            boolean r2 = r0.f7713G
            if (r2 == 0) goto L_0x036e
            int r0 = r0.f7745g0
            A.s.a(r1, r6, r0)
            return
        L_0x015d:
            r4 = r0[r10]
            z.e r7 = r4.f7699f
            if (r7 == 0) goto L_0x0189
            A.h r0 = A.s.f(r4)
            if (r0 == 0) goto L_0x017d
            z.g r3 = r15.f54b
            z.e[] r3 = r3.f7725T
            r3 = r3[r10]
            int r3 = r3.d()
            int r3 = -r3
            A.s.a(r5, r0, r3)
            int r0 = r2.f27g
            int r0 = -r0
            A.s.a(r6, r5, r0)
        L_0x017d:
            z.g r0 = r15.f54b
            boolean r2 = r0.f7713G
            if (r2 == 0) goto L_0x036e
            int r0 = r0.f7745g0
            A.s.a(r1, r6, r0)
            return
        L_0x0189:
            r0 = r0[r3]
            z.e r3 = r0.f7699f
            if (r3 == 0) goto L_0x01a6
            A.h r0 = A.s.f(r0)
            if (r0 == 0) goto L_0x036e
            A.s.a(r1, r0, r8)
            z.g r0 = r15.f54b
            int r0 = r0.f7745g0
            int r0 = -r0
            A.s.a(r6, r1, r0)
            int r0 = r2.f27g
            A.s.a(r5, r6, r0)
            return
        L_0x01a6:
            boolean r0 = r11 instanceof z.l
            if (r0 != 0) goto L_0x036e
            z.g r0 = r11.f7729X
            if (r0 == 0) goto L_0x036e
            z.d r0 = z.C0820d.f7691f
            z.e r0 = r11.d(r0)
            z.e r0 = r0.f7699f
            if (r0 != 0) goto L_0x036e
            z.g r0 = r15.f54b
            z.g r3 = r0.f7729X
            A.p r3 = r3.f7740e
            A.h r3 = r3.h
            int r0 = r0.m()
            A.s.a(r6, r3, r0)
            int r0 = r2.f27g
            A.s.a(r5, r6, r0)
            z.g r0 = r15.f54b
            boolean r2 = r0.f7713G
            if (r2 == 0) goto L_0x036e
            int r0 = r0.f7745g0
            A.s.a(r1, r6, r0)
            return
        L_0x01d8:
            if (r0 != 0) goto L_0x022f
            z.f r0 = r15.f56d
            if (r0 != r4) goto L_0x022f
            z.g r0 = r15.f54b
            int r11 = r0.f7771u
            if (r11 == r9) goto L_0x020f
            if (r11 == r10) goto L_0x01e7
            goto L_0x0232
        L_0x01e7:
            boolean r0 = r0.r()
            if (r0 != 0) goto L_0x0232
            z.g r0 = r15.f54b
            int r11 = r0.f7769t
            if (r11 != r10) goto L_0x01f4
            goto L_0x0232
        L_0x01f4:
            A.n r0 = r0.f7738d
            A.i r0 = r0.f57e
            java.util.ArrayList r11 = r2.f31l
            r11.add(r0)
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            r2.f22b = r7
            java.util.ArrayList r0 = r2.f30k
            r0.add(r6)
            java.util.ArrayList r0 = r2.f30k
            r0.add(r5)
            goto L_0x0232
        L_0x020f:
            z.g r0 = r0.f7729X
            if (r0 != 0) goto L_0x0214
            goto L_0x0232
        L_0x0214:
            A.p r0 = r0.f7740e
            A.i r0 = r0.f57e
            java.util.ArrayList r11 = r2.f31l
            r11.add(r0)
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            r2.f22b = r7
            java.util.ArrayList r0 = r2.f30k
            r0.add(r6)
            java.util.ArrayList r0 = r2.f30k
            r0.add(r5)
            goto L_0x0232
        L_0x022f:
            r2.addDependency(r15)
        L_0x0232:
            z.g r0 = r15.f54b
            z.e[] r11 = r0.f7725T
            r12 = r11[r9]
            z.e r13 = r12.f7699f
            if (r13 == 0) goto L_0x028f
            r14 = r11[r10]
            z.e r14 = r14.f7699f
            if (r14 == 0) goto L_0x028f
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x0262
            z.g r0 = r15.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r9]
            int r0 = r0.d()
            r6.f26f = r0
            z.g r0 = r15.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r10]
            int r0 = r0.d()
            int r0 = -r0
            r5.f26f = r0
            goto L_0x0282
        L_0x0262:
            z.g r0 = r15.f54b
            z.e[] r0 = r0.f7725T
            r0 = r0[r9]
            A.h r0 = A.s.f(r0)
            z.g r4 = r15.f54b
            z.e[] r4 = r4.f7725T
            r4 = r4[r10]
            A.h r4 = A.s.f(r4)
            if (r0 == 0) goto L_0x027b
            r0.addDependency(r15)
        L_0x027b:
            if (r4 == 0) goto L_0x0280
            r4.addDependency(r15)
        L_0x0280:
            r15.f61j = r3
        L_0x0282:
            z.g r0 = r15.f54b
            boolean r0 = r0.f7713G
            if (r0 == 0) goto L_0x0364
            A.a r0 = r15.f38l
            r15.b(r1, r6, r7, r0)
            goto L_0x0364
        L_0x028f:
            r14 = 0
            if (r13 == 0) goto L_0x02db
            A.h r0 = A.s.f(r12)
            if (r0 == 0) goto L_0x0364
            z.g r3 = r15.f54b
            z.e[] r3 = r3.f7725T
            r3 = r3[r9]
            int r3 = r3.d()
            A.s.a(r6, r0, r3)
            r15.b(r5, r6, r7, r2)
            z.g r0 = r15.f54b
            boolean r0 = r0.f7713G
            if (r0 == 0) goto L_0x02b3
            A.a r0 = r15.f38l
            r15.b(r1, r6, r7, r0)
        L_0x02b3:
            z.f r0 = r15.f56d
            if (r0 != r4) goto L_0x0364
            z.g r0 = r15.f54b
            float r1 = r0.f7733a0
            int r1 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r1 <= 0) goto L_0x0364
            A.n r0 = r0.f7738d
            z.f r1 = r0.f56d
            if (r1 != r4) goto L_0x0364
            A.i r0 = r0.f57e
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            java.util.ArrayList r0 = r2.f31l
            z.g r1 = r15.f54b
            A.n r1 = r1.f7738d
            A.i r1 = r1.f57e
            r0.add(r1)
            r2.f21a = r15
            goto L_0x0364
        L_0x02db:
            r9 = r11[r10]
            z.e r12 = r9.f7699f
            r13 = -1
            if (r12 == 0) goto L_0x0305
            A.h r0 = A.s.f(r9)
            if (r0 == 0) goto L_0x0364
            z.g r3 = r15.f54b
            z.e[] r3 = r3.f7725T
            r3 = r3[r10]
            int r3 = r3.d()
            int r3 = -r3
            A.s.a(r5, r0, r3)
            r15.b(r6, r5, r13, r2)
            z.g r0 = r15.f54b
            boolean r0 = r0.f7713G
            if (r0 == 0) goto L_0x0364
            A.a r0 = r15.f38l
            r15.b(r1, r6, r7, r0)
            goto L_0x0364
        L_0x0305:
            r3 = r11[r3]
            z.e r9 = r3.f7699f
            if (r9 == 0) goto L_0x031d
            A.h r0 = A.s.f(r3)
            if (r0 == 0) goto L_0x0364
            A.s.a(r1, r0, r8)
            A.a r0 = r15.f38l
            r15.b(r6, r1, r13, r0)
            r15.b(r5, r6, r7, r2)
            goto L_0x0364
        L_0x031d:
            boolean r3 = r0 instanceof z.l
            if (r3 != 0) goto L_0x0364
            z.g r3 = r0.f7729X
            if (r3 == 0) goto L_0x0364
            A.p r3 = r3.f7740e
            A.h r3 = r3.h
            int r0 = r0.m()
            A.s.a(r6, r3, r0)
            r15.b(r5, r6, r7, r2)
            z.g r0 = r15.f54b
            boolean r0 = r0.f7713G
            if (r0 == 0) goto L_0x033e
            A.a r0 = r15.f38l
            r15.b(r1, r6, r7, r0)
        L_0x033e:
            z.f r0 = r15.f56d
            if (r0 != r4) goto L_0x0364
            z.g r0 = r15.f54b
            float r1 = r0.f7733a0
            int r1 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r1 <= 0) goto L_0x0364
            A.n r0 = r0.f7738d
            z.f r1 = r0.f56d
            if (r1 != r4) goto L_0x0364
            A.i r0 = r0.f57e
            java.util.ArrayList r0 = r0.f30k
            r0.add(r2)
            java.util.ArrayList r0 = r2.f31l
            z.g r1 = r15.f54b
            A.n r1 = r1.f7738d
            A.i r1 = r1.f57e
            r0.add(r1)
            r2.f21a = r15
        L_0x0364:
            java.util.ArrayList r0 = r2.f31l
            int r0 = r0.size()
            if (r0 != 0) goto L_0x036e
            r2.f23c = r7
        L_0x036e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A.p.c():void");
    }

    public final void d() {
        this.f55c = null;
        this.h.clear();
        this.f60i.clear();
        this.f37k.clear();
        this.f57e.clear();
        this.f59g = false;
    }

    public final boolean i() {
        if (this.f56d != C0822f.f7704c || this.f54b.f7771u == 0) {
            return true;
        }
        return false;
    }

    public final void k() {
        this.f59g = false;
        h hVar = this.h;
        hVar.clear();
        hVar.f29j = false;
        h hVar2 = this.f60i;
        hVar2.clear();
        hVar2.f29j = false;
        h hVar3 = this.f37k;
        hVar3.clear();
        hVar3.f29j = false;
        this.f57e.f29j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f54b.f7760o0;
    }

    public void update(e eVar) {
        int i2;
        float f2;
        float f3;
        float f4;
        if (g.a(this.f61j) != 3) {
            i iVar = this.f57e;
            boolean z2 = iVar.f23c;
            C0822f fVar = C0822f.f7704c;
            if (z2 && !iVar.f29j && this.f56d == fVar) {
                g gVar = this.f54b;
                int i3 = gVar.f7771u;
                if (i3 == 2) {
                    g gVar2 = gVar.f7729X;
                    if (gVar2 != null) {
                        i iVar2 = gVar2.f7740e.f57e;
                        if (iVar2.f29j) {
                            iVar.resolve((int) ((((float) iVar2.f27g) * gVar.f7708B) + 0.5f));
                        }
                    }
                } else if (i3 == 3) {
                    i iVar3 = gVar.f7738d.f57e;
                    if (iVar3.f29j) {
                        int i4 = gVar.f7735b0;
                        if (i4 == -1) {
                            f2 = (float) iVar3.f27g;
                            f3 = gVar.f7733a0;
                        } else if (i4 == 0) {
                            f4 = ((float) iVar3.f27g) * gVar.f7733a0;
                            i2 = (int) (f4 + 0.5f);
                            iVar.resolve(i2);
                        } else if (i4 != 1) {
                            i2 = 0;
                            iVar.resolve(i2);
                        } else {
                            f2 = (float) iVar3.f27g;
                            f3 = gVar.f7733a0;
                        }
                        f4 = f2 / f3;
                        i2 = (int) (f4 + 0.5f);
                        iVar.resolve(i2);
                    }
                }
            }
            h hVar = this.h;
            if (hVar.f23c) {
                h hVar2 = this.f60i;
                if (hVar2.f23c) {
                    if (!hVar.f29j || !hVar2.f29j || !iVar.f29j) {
                        if (!iVar.f29j && this.f56d == fVar) {
                            g gVar3 = this.f54b;
                            if (gVar3.f7769t == 0 && !gVar3.r()) {
                                int i5 = ((h) hVar.f31l.get(0)).f27g + hVar.f26f;
                                int i6 = ((h) hVar2.f31l.get(0)).f27g + hVar2.f26f;
                                hVar.resolve(i5);
                                hVar2.resolve(i6);
                                iVar.resolve(i6 - i5);
                                return;
                            }
                        }
                        if (!iVar.f29j && this.f56d == fVar && this.f53a == 1 && hVar.f31l.size() > 0 && hVar2.f31l.size() > 0) {
                            int i7 = (((h) hVar2.f31l.get(0)).f27g + hVar2.f26f) - (((h) hVar.f31l.get(0)).f27g + hVar.f26f);
                            int i8 = iVar.f32m;
                            if (i7 < i8) {
                                iVar.resolve(i7);
                            } else {
                                iVar.resolve(i8);
                            }
                        }
                        if (iVar.f29j && hVar.f31l.size() > 0 && hVar2.f31l.size() > 0) {
                            h hVar3 = (h) hVar.f31l.get(0);
                            h hVar4 = (h) hVar2.f31l.get(0);
                            int i9 = hVar3.f27g;
                            int i10 = hVar.f26f + i9;
                            int i11 = hVar4.f27g;
                            int i12 = hVar2.f26f + i11;
                            float f5 = this.f54b.f7752k0;
                            if (hVar3 == hVar4) {
                                f5 = 0.5f;
                            } else {
                                i9 = i10;
                                i11 = i12;
                            }
                            hVar.resolve((int) ((((float) ((i11 - i9) - iVar.f27g)) * f5) + ((float) i9) + 0.5f));
                            hVar2.resolve(hVar.f27g + iVar.f27g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        g gVar4 = this.f54b;
        j(gVar4.f7719M, gVar4.f7720O, 1);
    }
}
