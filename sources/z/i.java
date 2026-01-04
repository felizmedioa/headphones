package z;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public int f7804a;

    /* renamed from: b  reason: collision with root package name */
    public g f7805b = null;

    /* renamed from: c  reason: collision with root package name */
    public int f7806c = 0;

    /* renamed from: d  reason: collision with root package name */
    public C0821e f7807d;

    /* renamed from: e  reason: collision with root package name */
    public C0821e f7808e;

    /* renamed from: f  reason: collision with root package name */
    public C0821e f7809f;

    /* renamed from: g  reason: collision with root package name */
    public C0821e f7810g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public int f7811i;

    /* renamed from: j  reason: collision with root package name */
    public int f7812j;

    /* renamed from: k  reason: collision with root package name */
    public int f7813k;

    /* renamed from: l  reason: collision with root package name */
    public int f7814l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f7815m = 0;

    /* renamed from: n  reason: collision with root package name */
    public int f7816n = 0;

    /* renamed from: o  reason: collision with root package name */
    public int f7817o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f7818p = 0;

    /* renamed from: q  reason: collision with root package name */
    public int f7819q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ j f7820r;

    public i(j jVar, int i2, C0821e eVar, C0821e eVar2, C0821e eVar3, C0821e eVar4, int i3) {
        this.f7820r = jVar;
        this.f7804a = i2;
        this.f7807d = eVar;
        this.f7808e = eVar2;
        this.f7809f = eVar3;
        this.f7810g = eVar4;
        this.h = jVar.f7858F0;
        this.f7811i = jVar.f7854B0;
        this.f7812j = jVar.f7859G0;
        this.f7813k = jVar.f7855C0;
        this.f7819q = i3;
    }

    public final int a() {
        if (this.f7804a == 1) {
            return this.f7815m - this.f7820r.f7834Z0;
        }
        return this.f7815m;
    }

    public void add(g gVar) {
        int i2 = this.f7804a;
        C0822f fVar = C0822f.f7704c;
        int i3 = 0;
        j jVar = this.f7820r;
        if (i2 == 0) {
            int z2 = jVar.z(gVar, this.f7819q);
            if (gVar.f7728W[0] == fVar) {
                this.f7818p++;
                z2 = 0;
            }
            int i4 = jVar.f7833Y0;
            if (gVar.f7756m0 != 8) {
                i3 = i4;
            }
            this.f7814l = z2 + i3 + this.f7814l;
            int y2 = jVar.y(gVar, this.f7819q);
            if (this.f7805b == null || this.f7806c < y2) {
                this.f7805b = gVar;
                this.f7806c = y2;
                this.f7815m = y2;
            }
        } else {
            int z3 = jVar.z(gVar, this.f7819q);
            int y3 = jVar.y(gVar, this.f7819q);
            if (gVar.f7728W[1] == fVar) {
                this.f7818p++;
                y3 = 0;
            }
            int i5 = jVar.f7834Z0;
            if (gVar.f7756m0 != 8) {
                i3 = i5;
            }
            this.f7815m = y3 + i3 + this.f7815m;
            if (this.f7805b == null || this.f7806c < z3) {
                this.f7805b = gVar;
                this.f7806c = z3;
                this.f7814l = z3;
            }
        }
        this.f7817o++;
    }

    public final int b() {
        if (this.f7804a == 0) {
            return this.f7814l - this.f7820r.f7833Y0;
        }
        return this.f7814l;
    }

    public void clear() {
        this.f7806c = 0;
        this.f7805b = null;
        this.f7814l = 0;
        this.f7815m = 0;
        this.f7816n = 0;
        this.f7817o = 0;
        this.f7818p = 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0115  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void createConstraints(boolean r21, int r22, boolean r23) {
        /*
            r20 = this;
            r0 = r20
            int r1 = r0.f7817o
            r2 = 0
            r3 = 0
        L_0x0006:
            z.j r4 = r0.f7820r
            if (r3 >= r1) goto L_0x001e
            int r5 = r0.f7816n
            int r5 = r5 + r3
            int r6 = r4.f7844k1
            if (r5 < r6) goto L_0x0012
            goto L_0x001e
        L_0x0012:
            z.g[] r4 = r4.f7843j1
            r4 = r4[r5]
            if (r4 == 0) goto L_0x001b
            r4.resetAnchors()
        L_0x001b:
            int r3 = r3 + 1
            goto L_0x0006
        L_0x001e:
            if (r1 == 0) goto L_0x02b2
            z.g r3 = r0.f7805b
            if (r3 != 0) goto L_0x0026
            goto L_0x02b2
        L_0x0026:
            if (r23 == 0) goto L_0x002c
            if (r22 != 0) goto L_0x002c
            r5 = 1
            goto L_0x002d
        L_0x002c:
            r5 = 0
        L_0x002d:
            r6 = -1
            r7 = 0
            r8 = -1
            r9 = -1
        L_0x0031:
            if (r7 >= r1) goto L_0x0053
            if (r21 == 0) goto L_0x0039
            int r10 = r1 + -1
            int r10 = r10 - r7
            goto L_0x003a
        L_0x0039:
            r10 = r7
        L_0x003a:
            int r11 = r0.f7816n
            int r11 = r11 + r10
            int r10 = r4.f7844k1
            if (r11 < r10) goto L_0x0042
            goto L_0x0053
        L_0x0042:
            z.g[] r10 = r4.f7843j1
            r10 = r10[r11]
            if (r10 == 0) goto L_0x0050
            int r10 = r10.f7756m0
            if (r10 != 0) goto L_0x0050
            if (r8 != r6) goto L_0x004f
            r8 = r7
        L_0x004f:
            r9 = r7
        L_0x0050:
            int r7 = r7 + 1
            goto L_0x0031
        L_0x0053:
            int r7 = r0.f7804a
            if (r7 != 0) goto L_0x019b
            z.g r7 = r0.f7805b
            int r11 = r4.f7822N0
            r7.setVerticalChainStyle(r11)
            int r11 = r0.f7811i
            if (r22 <= 0) goto L_0x0065
            int r12 = r4.f7834Z0
            int r11 = r11 + r12
        L_0x0065:
            z.e r12 = r0.f7808e
            z.e r13 = r7.f7719M
            r13.a(r12, r11)
            z.e r11 = r7.f7720O
            if (r23 == 0) goto L_0x0077
            z.e r12 = r0.f7810g
            int r14 = r0.f7813k
            r11.a(r12, r14)
        L_0x0077:
            if (r22 <= 0) goto L_0x0082
            z.e r12 = r0.f7808e
            z.g r12 = r12.f7697d
            z.e r12 = r12.f7720O
            r12.a(r13, r2)
        L_0x0082:
            int r12 = r4.f7836b1
            r14 = 3
            if (r12 != r14) goto L_0x00a9
            boolean r12 = r7.f7713G
            if (r12 != 0) goto L_0x00a9
            r12 = 0
        L_0x008c:
            if (r12 >= r1) goto L_0x00a9
            if (r21 == 0) goto L_0x0094
            int r15 = r1 + -1
            int r15 = r15 - r12
            goto L_0x0095
        L_0x0094:
            r15 = r12
        L_0x0095:
            int r10 = r0.f7816n
            int r10 = r10 + r15
            int r15 = r4.f7844k1
            if (r10 < r15) goto L_0x009d
            goto L_0x00a9
        L_0x009d:
            z.g[] r15 = r4.f7843j1
            r10 = r15[r10]
            boolean r15 = r10.f7713G
            if (r15 == 0) goto L_0x00a6
            goto L_0x00aa
        L_0x00a6:
            int r12 = r12 + 1
            goto L_0x008c
        L_0x00a9:
            r10 = r7
        L_0x00aa:
            r12 = 0
            r15 = 0
        L_0x00ac:
            if (r15 >= r1) goto L_0x02b2
            if (r21 == 0) goto L_0x00b7
            int r16 = r1 + -1
            int r16 = r16 - r15
        L_0x00b4:
            r17 = 1
            goto L_0x00ba
        L_0x00b7:
            r16 = r15
            goto L_0x00b4
        L_0x00ba:
            int r3 = r0.f7816n
            int r3 = r3 + r16
            int r14 = r4.f7844k1
            if (r3 < r14) goto L_0x00c4
            goto L_0x02b2
        L_0x00c4:
            z.g[] r14 = r4.f7843j1
            r3 = r14[r3]
            if (r3 != 0) goto L_0x00cf
            r19 = r5
            r5 = 3
            goto L_0x0192
        L_0x00cf:
            z.e r14 = r3.f7718L
            if (r15 != 0) goto L_0x00da
            z.e r2 = r0.f7807d
            int r6 = r0.h
            r3.connect((z.C0821e) r14, (z.C0821e) r2, (int) r6)
        L_0x00da:
            if (r16 != 0) goto L_0x011e
            int r2 = r4.f7821M0
            if (r21 == 0) goto L_0x00e9
            r16 = 1065353216(0x3f800000, float:1.0)
            float r6 = r4.f7827S0
            float r6 = r16 - r6
        L_0x00e6:
            r18 = r2
            goto L_0x00ee
        L_0x00e9:
            r16 = 1065353216(0x3f800000, float:1.0)
            float r6 = r4.f7827S0
            goto L_0x00e6
        L_0x00ee:
            int r2 = r0.f7816n
            if (r2 != 0) goto L_0x0104
            int r2 = r4.f7823O0
            r19 = r5
            r5 = -1
            if (r2 == r5) goto L_0x0106
            if (r21 == 0) goto L_0x0100
            float r5 = r4.f7829U0
        L_0x00fd:
            float r6 = r16 - r5
            goto L_0x0117
        L_0x0100:
            float r5 = r4.f7829U0
        L_0x0102:
            r6 = r5
            goto L_0x0117
        L_0x0104:
            r19 = r5
        L_0x0106:
            if (r23 == 0) goto L_0x0115
            int r2 = r4.f7825Q0
            r5 = -1
            if (r2 == r5) goto L_0x0115
            if (r21 == 0) goto L_0x0112
            float r5 = r4.f7831W0
            goto L_0x00fd
        L_0x0112:
            float r5 = r4.f7831W0
            goto L_0x0102
        L_0x0115:
            r2 = r18
        L_0x0117:
            r3.setHorizontalChainStyle(r2)
            r3.setHorizontalBiasPercent(r6)
            goto L_0x0120
        L_0x011e:
            r19 = r5
        L_0x0120:
            int r2 = r1 + -1
            if (r15 != r2) goto L_0x012d
            z.e r2 = r0.f7809f
            int r5 = r0.f7812j
            z.e r6 = r3.N
            r3.connect((z.C0821e) r6, (z.C0821e) r2, (int) r5)
        L_0x012d:
            if (r12 == 0) goto L_0x014a
            int r2 = r4.f7833Y0
            z.e r5 = r12.N
            r14.a(r5, r2)
            if (r15 != r8) goto L_0x013d
            int r2 = r0.h
            r14.setGoneMargin(r2)
        L_0x013d:
            r2 = 0
            r5.a(r14, r2)
            int r2 = r9 + 1
            if (r15 != r2) goto L_0x014a
            int r2 = r0.f7812j
            r5.setGoneMargin(r2)
        L_0x014a:
            if (r3 == r7) goto L_0x0190
            int r2 = r4.f7836b1
            r5 = 3
            if (r2 != r5) goto L_0x0164
            boolean r6 = r10.f7713G
            if (r6 == 0) goto L_0x0164
            if (r3 == r10) goto L_0x0164
            boolean r6 = r3.f7713G
            if (r6 == 0) goto L_0x0164
            z.e r2 = r3.f7721P
            z.e r6 = r10.f7721P
            r12 = 0
            r2.a(r6, r12)
            goto L_0x0191
        L_0x0164:
            z.e r6 = r3.f7719M
            if (r2 == 0) goto L_0x018b
            z.e r12 = r3.f7720O
            r14 = 1
            if (r2 == r14) goto L_0x0186
            if (r19 == 0) goto L_0x017e
            z.e r2 = r0.f7808e
            int r14 = r0.f7811i
            r6.a(r2, r14)
            z.e r2 = r0.f7810g
            int r6 = r0.f7813k
            r12.a(r2, r6)
            goto L_0x0191
        L_0x017e:
            r2 = 0
            r6.a(r13, r2)
            r12.a(r11, r2)
            goto L_0x0191
        L_0x0186:
            r2 = 0
            r12.a(r11, r2)
            goto L_0x0191
        L_0x018b:
            r2 = 0
            r6.a(r13, r2)
            goto L_0x0191
        L_0x0190:
            r5 = 3
        L_0x0191:
            r12 = r3
        L_0x0192:
            int r15 = r15 + 1
            r5 = r19
            r2 = 0
            r6 = -1
            r14 = 3
            goto L_0x00ac
        L_0x019b:
            r19 = r5
            z.g r2 = r0.f7805b
            int r3 = r4.f7821M0
            r2.setHorizontalChainStyle(r3)
            int r3 = r0.h
            if (r22 <= 0) goto L_0x01ab
            int r5 = r4.f7833Y0
            int r3 = r3 + r5
        L_0x01ab:
            z.e r5 = r2.f7718L
            z.e r6 = r2.N
            if (r21 == 0) goto L_0x01cc
            z.e r7 = r0.f7809f
            r6.a(r7, r3)
            if (r23 == 0) goto L_0x01bf
            z.e r3 = r0.f7807d
            int r7 = r0.f7812j
            r5.a(r3, r7)
        L_0x01bf:
            if (r22 <= 0) goto L_0x01e6
            z.e r3 = r0.f7809f
            z.g r3 = r3.f7697d
            z.e r3 = r3.f7718L
            r12 = 0
            r3.a(r6, r12)
            goto L_0x01e6
        L_0x01cc:
            z.e r7 = r0.f7807d
            r5.a(r7, r3)
            if (r23 == 0) goto L_0x01da
            z.e r3 = r0.f7809f
            int r7 = r0.f7812j
            r6.a(r3, r7)
        L_0x01da:
            if (r22 <= 0) goto L_0x01e6
            z.e r3 = r0.f7807d
            z.g r3 = r3.f7697d
            z.e r3 = r3.N
            r12 = 0
            r3.a(r5, r12)
        L_0x01e6:
            r3 = 0
            r10 = 0
        L_0x01e8:
            if (r3 >= r1) goto L_0x02b2
            int r7 = r0.f7816n
            int r7 = r7 + r3
            int r11 = r4.f7844k1
            if (r7 < r11) goto L_0x01f3
            goto L_0x02b2
        L_0x01f3:
            z.g[] r11 = r4.f7843j1
            r7 = r11[r7]
            if (r7 != 0) goto L_0x01fe
            r12 = 0
            r14 = 1
            r15 = -1
            goto L_0x02ae
        L_0x01fe:
            z.e r11 = r7.f7719M
            if (r3 != 0) goto L_0x022b
            z.e r12 = r0.f7808e
            int r13 = r0.f7811i
            r7.connect((z.C0821e) r11, (z.C0821e) r12, (int) r13)
            int r12 = r4.f7822N0
            float r13 = r4.f7828T0
            int r14 = r0.f7816n
            if (r14 != 0) goto L_0x021a
            int r14 = r4.f7824P0
            r15 = -1
            if (r14 == r15) goto L_0x021b
            float r13 = r4.f7830V0
        L_0x0218:
            r12 = r14
            goto L_0x0224
        L_0x021a:
            r15 = -1
        L_0x021b:
            if (r23 == 0) goto L_0x0224
            int r14 = r4.f7826R0
            if (r14 == r15) goto L_0x0224
            float r13 = r4.f7832X0
            goto L_0x0218
        L_0x0224:
            r7.setVerticalChainStyle(r12)
            r7.setVerticalBiasPercent(r13)
            goto L_0x022c
        L_0x022b:
            r15 = -1
        L_0x022c:
            int r12 = r1 + -1
            if (r3 != r12) goto L_0x0239
            z.e r12 = r0.f7810g
            int r13 = r0.f7813k
            z.e r14 = r7.f7720O
            r7.connect((z.C0821e) r14, (z.C0821e) r12, (int) r13)
        L_0x0239:
            if (r10 == 0) goto L_0x0258
            int r12 = r4.f7834Z0
            z.e r10 = r10.f7720O
            r11.a(r10, r12)
            if (r3 != r8) goto L_0x0249
            int r12 = r0.f7811i
            r11.setGoneMargin(r12)
        L_0x0249:
            r12 = 0
            r10.a(r11, r12)
            r17 = 1
            int r11 = r9 + 1
            if (r3 != r11) goto L_0x0258
            int r11 = r0.f7813k
            r10.setGoneMargin(r11)
        L_0x0258:
            if (r7 == r2) goto L_0x027c
            z.e r10 = r7.N
            z.e r11 = r7.f7718L
            r12 = 2
            if (r21 == 0) goto L_0x027f
            int r13 = r4.f7835a1
            if (r13 == 0) goto L_0x0278
            r14 = 1
            if (r13 == r14) goto L_0x0273
            if (r13 == r12) goto L_0x026b
            goto L_0x027c
        L_0x026b:
            r12 = 0
            r11.a(r5, r12)
            r10.a(r6, r12)
            goto L_0x027c
        L_0x0273:
            r12 = 0
            r11.a(r5, r12)
            goto L_0x027c
        L_0x0278:
            r12 = 0
            r10.a(r6, r12)
        L_0x027c:
            r12 = 0
            r14 = 1
            goto L_0x02ad
        L_0x027f:
            int r13 = r4.f7835a1
            if (r13 == 0) goto L_0x02a8
            r14 = 1
            if (r13 == r14) goto L_0x02a3
            if (r13 == r12) goto L_0x028a
        L_0x0288:
            r12 = 0
            goto L_0x02ad
        L_0x028a:
            if (r19 == 0) goto L_0x029b
            z.e r12 = r0.f7807d
            int r13 = r0.h
            r11.a(r12, r13)
            z.e r11 = r0.f7809f
            int r12 = r0.f7812j
            r10.a(r11, r12)
            goto L_0x0288
        L_0x029b:
            r12 = 0
            r11.a(r5, r12)
            r10.a(r6, r12)
            goto L_0x02ad
        L_0x02a3:
            r12 = 0
            r10.a(r6, r12)
            goto L_0x02ad
        L_0x02a8:
            r12 = 0
            r14 = 1
            r11.a(r5, r12)
        L_0x02ad:
            r10 = r7
        L_0x02ae:
            int r3 = r3 + 1
            goto L_0x01e8
        L_0x02b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.i.createConstraints(boolean, int, boolean):void");
    }

    public void measureMatchConstraints(int i2) {
        int i3 = this.f7818p;
        if (i3 != 0) {
            int i4 = this.f7817o;
            int i5 = i2 / i3;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = this.f7816n;
                int i8 = i7 + i6;
                int i9 = i7;
                j jVar = this.f7820r;
                if (i8 >= jVar.f7844k1) {
                    break;
                }
                g gVar = jVar.f7843j1[i9 + i6];
                int i10 = this.f7804a;
                C0822f fVar = C0822f.f7702a;
                C0822f fVar2 = C0822f.f7704c;
                if (i10 != 0) {
                    C0822f fVar3 = fVar;
                    if (gVar != null) {
                        C0822f[] fVarArr = gVar.f7728W;
                        if (fVarArr[1] == fVar2 && gVar.f7771u == 0) {
                            int i11 = i5;
                            C0822f fVar4 = fVarArr[0];
                            C0822f fVar5 = fVar3;
                            jVar.x(gVar, fVar4, gVar.k(), fVar5, i11);
                            i5 = i11;
                        }
                    }
                } else if (gVar != null) {
                    C0822f[] fVarArr2 = gVar.f7728W;
                    if (fVarArr2[0] == fVar2 && gVar.f7769t == 0) {
                        C0822f fVar6 = fVar;
                        C0822f fVar7 = fVarArr2[1];
                        jVar.x(gVar, fVar6, i5, fVar7, gVar.f());
                    }
                }
            }
            this.f7814l = 0;
            this.f7815m = 0;
            this.f7805b = null;
            this.f7806c = 0;
            int i12 = this.f7817o;
            int i13 = 0;
            while (i13 < i12) {
                int i14 = this.f7816n + i13;
                j jVar2 = this.f7820r;
                if (i14 < jVar2.f7844k1) {
                    g gVar2 = jVar2.f7843j1[i14];
                    if (this.f7804a == 0) {
                        int k2 = gVar2.k();
                        int i15 = jVar2.f7833Y0;
                        if (gVar2.f7756m0 == 8) {
                            i15 = 0;
                        }
                        this.f7814l = k2 + i15 + this.f7814l;
                        int y2 = jVar2.y(gVar2, this.f7819q);
                        if (this.f7805b == null || this.f7806c < y2) {
                            this.f7805b = gVar2;
                            this.f7806c = y2;
                            this.f7815m = y2;
                        }
                    } else {
                        int z2 = jVar2.z(gVar2, this.f7819q);
                        int y3 = jVar2.y(gVar2, this.f7819q);
                        int i16 = jVar2.f7834Z0;
                        if (gVar2.f7756m0 == 8) {
                            i16 = 0;
                        }
                        this.f7815m = y3 + i16 + this.f7815m;
                        if (this.f7805b == null || this.f7806c < z2) {
                            this.f7805b = gVar2;
                            this.f7806c = z2;
                            this.f7814l = z2;
                        }
                    }
                    i13++;
                } else {
                    return;
                }
            }
        }
    }

    public void setStartIndex(int i2) {
        this.f7816n = i2;
    }

    public void setup(int i2, C0821e eVar, C0821e eVar2, C0821e eVar3, C0821e eVar4, int i3, int i4, int i5, int i6, int i7) {
        this.f7804a = i2;
        this.f7807d = eVar;
        this.f7808e = eVar2;
        this.f7809f = eVar3;
        this.f7810g = eVar4;
        this.h = i3;
        this.f7811i = i4;
        this.f7812j = i5;
        this.f7813k = i6;
        this.f7819q = i7;
    }
}
