package z;

import java.util.ArrayList;
import java.util.HashMap;
import u.f;

public class j extends p {

    /* renamed from: M0  reason: collision with root package name */
    public int f7821M0 = -1;

    /* renamed from: N0  reason: collision with root package name */
    public int f7822N0 = -1;

    /* renamed from: O0  reason: collision with root package name */
    public int f7823O0 = -1;

    /* renamed from: P0  reason: collision with root package name */
    public int f7824P0 = -1;

    /* renamed from: Q0  reason: collision with root package name */
    public int f7825Q0 = -1;

    /* renamed from: R0  reason: collision with root package name */
    public int f7826R0 = -1;

    /* renamed from: S0  reason: collision with root package name */
    public float f7827S0 = 0.5f;

    /* renamed from: T0  reason: collision with root package name */
    public float f7828T0 = 0.5f;

    /* renamed from: U0  reason: collision with root package name */
    public float f7829U0 = 0.5f;

    /* renamed from: V0  reason: collision with root package name */
    public float f7830V0 = 0.5f;

    /* renamed from: W0  reason: collision with root package name */
    public float f7831W0 = 0.5f;

    /* renamed from: X0  reason: collision with root package name */
    public float f7832X0 = 0.5f;

    /* renamed from: Y0  reason: collision with root package name */
    public int f7833Y0 = 0;

    /* renamed from: Z0  reason: collision with root package name */
    public int f7834Z0 = 0;

    /* renamed from: a1  reason: collision with root package name */
    public int f7835a1 = 2;

    /* renamed from: b1  reason: collision with root package name */
    public int f7836b1 = 2;

    /* renamed from: c1  reason: collision with root package name */
    public int f7837c1 = 0;

    /* renamed from: d1  reason: collision with root package name */
    public int f7838d1 = -1;

    /* renamed from: e1  reason: collision with root package name */
    public int f7839e1 = 0;

    /* renamed from: f1  reason: collision with root package name */
    public final ArrayList f7840f1 = new ArrayList();

    /* renamed from: g1  reason: collision with root package name */
    public g[] f7841g1 = null;

    /* renamed from: h1  reason: collision with root package name */
    public g[] f7842h1 = null;
    public int[] i1 = null;

    /* renamed from: j1  reason: collision with root package name */
    public g[] f7843j1;

    /* renamed from: k1  reason: collision with root package name */
    public int f7844k1 = 0;

    public void addToSolver(f fVar, boolean z2) {
        boolean z3;
        boolean z4;
        g gVar;
        float f2;
        int i2;
        boolean z5;
        super.addToSolver(fVar, z2);
        g gVar2 = this.f7729X;
        if (gVar2 == null || !((h) gVar2).f7786E0) {
            z3 = false;
        } else {
            z3 = true;
        }
        int i3 = this.f7837c1;
        ArrayList arrayList = this.f7840f1;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    i iVar = (i) arrayList.get(i4);
                    if (i4 == size - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    iVar.createConstraints(z3, i4, z4);
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    int size2 = arrayList.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        i iVar2 = (i) arrayList.get(i5);
                        if (i5 == size2 - 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        iVar2.createConstraints(z3, i5, z5);
                    }
                }
            } else if (!(this.i1 == null || this.f7842h1 == null || this.f7841g1 == null)) {
                for (int i6 = 0; i6 < this.f7844k1; i6++) {
                    this.f7843j1[i6].resetAnchors();
                }
                int[] iArr = this.i1;
                int i7 = iArr[0];
                int i8 = iArr[1];
                float f3 = this.f7827S0;
                g gVar3 = null;
                int i9 = 0;
                while (i9 < i7) {
                    if (z3) {
                        i2 = (i7 - i9) - 1;
                        f2 = 1.0f - this.f7827S0;
                    } else {
                        f2 = f3;
                        i2 = i9;
                    }
                    g gVar4 = this.f7842h1[i2];
                    if (!(gVar4 == null || gVar4.f7756m0 == 8)) {
                        C0821e eVar = gVar4.f7718L;
                        if (i9 == 0) {
                            gVar4.connect(eVar, this.f7718L, this.f7858F0);
                            gVar4.setHorizontalChainStyle(this.f7821M0);
                            gVar4.setHorizontalBiasPercent(f2);
                        }
                        if (i9 == i7 - 1) {
                            gVar4.connect(gVar4.N, this.N, this.f7859G0);
                        }
                        if (i9 > 0 && gVar3 != null) {
                            int i10 = this.f7833Y0;
                            C0821e eVar2 = gVar3.N;
                            gVar4.connect(eVar, eVar2, i10);
                            gVar3.connect(eVar2, eVar, 0);
                        }
                        gVar3 = gVar4;
                    }
                    i9++;
                    f3 = f2;
                }
                for (int i11 = 0; i11 < i8; i11++) {
                    g gVar5 = this.f7841g1[i11];
                    if (!(gVar5 == null || gVar5.f7756m0 == 8)) {
                        C0821e eVar3 = gVar5.f7719M;
                        if (i11 == 0) {
                            gVar5.connect(eVar3, this.f7719M, this.f7854B0);
                            gVar5.setVerticalChainStyle(this.f7822N0);
                            gVar5.setVerticalBiasPercent(this.f7828T0);
                        }
                        if (i11 == i8 - 1) {
                            gVar5.connect(gVar5.f7720O, this.f7720O, this.f7855C0);
                        }
                        if (i11 > 0 && gVar3 != null) {
                            int i12 = this.f7834Z0;
                            C0821e eVar4 = gVar3.f7720O;
                            gVar5.connect(eVar3, eVar4, i12);
                            gVar3.connect(eVar4, eVar3, 0);
                        }
                        gVar3 = gVar5;
                    }
                }
                for (int i13 = 0; i13 < i7; i13++) {
                    for (int i14 = 0; i14 < i8; i14++) {
                        int i15 = (i14 * i7) + i13;
                        if (this.f7839e1 == 1) {
                            i15 = (i13 * i8) + i14;
                        }
                        g[] gVarArr = this.f7843j1;
                        if (!(i15 >= gVarArr.length || (gVar = gVarArr[i15]) == null || gVar.f7756m0 == 8)) {
                            g gVar6 = this.f7842h1[i13];
                            g gVar7 = this.f7841g1[i14];
                            if (gVar != gVar6) {
                                gVar.connect(gVar.f7718L, gVar6.f7718L, 0);
                                gVar.connect(gVar.N, gVar6.N, 0);
                            }
                            if (gVar != gVar7) {
                                gVar.connect(gVar.f7719M, gVar7.f7719M, 0);
                                gVar.connect(gVar.f7720O, gVar7.f7720O, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((i) arrayList.get(0)).createConstraints(z3, 0, true);
        }
        this.f7860H0 = false;
    }

    public void copy(g gVar, HashMap<g, g> hashMap) {
        super.copy(gVar, hashMap);
        j jVar = (j) gVar;
        this.f7821M0 = jVar.f7821M0;
        this.f7822N0 = jVar.f7822N0;
        this.f7823O0 = jVar.f7823O0;
        this.f7824P0 = jVar.f7824P0;
        this.f7825Q0 = jVar.f7825Q0;
        this.f7826R0 = jVar.f7826R0;
        this.f7827S0 = jVar.f7827S0;
        this.f7828T0 = jVar.f7828T0;
        this.f7829U0 = jVar.f7829U0;
        this.f7830V0 = jVar.f7830V0;
        this.f7831W0 = jVar.f7831W0;
        this.f7832X0 = jVar.f7832X0;
        this.f7833Y0 = jVar.f7833Y0;
        this.f7834Z0 = jVar.f7834Z0;
        this.f7835a1 = jVar.f7835a1;
        this.f7836b1 = jVar.f7836b1;
        this.f7837c1 = jVar.f7837c1;
        this.f7838d1 = jVar.f7838d1;
        this.f7839e1 = jVar.f7839e1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v2, resolved type: z.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v2, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v3, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v4, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v5, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v42, resolved type: int} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x037c  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x03ab  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x03af  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x03b6  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x03fd  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x0415  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x0430 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0438 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:377:0x06a2  */
    /* JADX WARNING: Removed duplicated region for block: B:379:0x06a7  */
    /* JADX WARNING: Removed duplicated region for block: B:385:0x06b8  */
    /* JADX WARNING: Removed duplicated region for block: B:386:0x06bb  */
    /* JADX WARNING: Removed duplicated region for block: B:392:0x06d5  */
    /* JADX WARNING: Removed duplicated region for block: B:393:0x06d7  */
    /* JADX WARNING: Removed duplicated region for block: B:434:0x0440 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void measure(int r39, int r40, int r41, int r42) {
        /*
            r38 = this;
            r1 = r38
            r8 = r39
            int r0 = r1.f7851A0
            z.f r12 = z.C0822f.f7703b
            z.f r13 = z.C0822f.f7704c
            r14 = 0
            r15 = 1
            if (r0 <= 0) goto L_0x0076
            z.g r0 = r1.f7729X
            if (r0 == 0) goto L_0x0017
            z.h r0 = (z.h) r0
            A.c r0 = r0.f7785D0
            goto L_0x0018
        L_0x0017:
            r0 = 0
        L_0x0018:
            if (r0 != 0) goto L_0x0020
            r1.setMeasure(r14, r14)
            r1.f7860H0 = r14
            return
        L_0x0020:
            r3 = 0
        L_0x0021:
            int r4 = r1.f7851A0
            if (r3 >= r4) goto L_0x0076
            z.g[] r4 = r1.f7852z0
            r4 = r4[r3]
            if (r4 != 0) goto L_0x002c
            goto L_0x0073
        L_0x002c:
            boolean r5 = r4 instanceof z.k
            if (r5 == 0) goto L_0x0031
            goto L_0x0073
        L_0x0031:
            z.f r5 = r4.e(r14)
            z.f r6 = r4.e(r15)
            if (r5 != r13) goto L_0x0046
            int r7 = r4.f7769t
            if (r7 == r15) goto L_0x0046
            if (r6 != r13) goto L_0x0046
            int r7 = r4.f7771u
            if (r7 == r15) goto L_0x0046
            goto L_0x0073
        L_0x0046:
            if (r5 != r13) goto L_0x0049
            r5 = r12
        L_0x0049:
            if (r6 != r13) goto L_0x004c
            r6 = r12
        L_0x004c:
            A.b$a r7 = r1.f7863K0
            r7.f3a = r5
            r7.f4b = r6
            int r5 = r4.k()
            r7.f5c = r5
            int r5 = r4.f()
            r7.f6d = r5
            r5 = r0
            androidx.constraintlayout.widget.d r5 = (androidx.constraintlayout.widget.d) r5
            r5.measure(r4, r7)
            int r5 = r7.f7e
            r4.setWidth(r5)
            int r5 = r7.f8f
            r4.setHeight(r5)
            int r5 = r7.f9g
            r4.setBaselineDistance(r5)
        L_0x0073:
            int r3 = r3 + 1
            goto L_0x0021
        L_0x0076:
            int r0 = r1.f7858F0
            int r3 = r1.f7859G0
            int r4 = r1.f7854B0
            int r5 = r1.f7855C0
            r6 = 2
            int[] r7 = new int[r6]
            int r16 = r40 - r0
            int r16 = r16 - r3
            int r2 = r1.f7839e1
            if (r2 != r15) goto L_0x008d
            int r16 = r42 - r4
            int r16 = r16 - r5
        L_0x008d:
            r28 = r16
            r6 = -1
            if (r2 != 0) goto L_0x009f
            int r2 = r1.f7821M0
            if (r2 != r6) goto L_0x0098
            r1.f7821M0 = r14
        L_0x0098:
            int r2 = r1.f7822N0
            if (r2 != r6) goto L_0x00ab
            r1.f7822N0 = r14
            goto L_0x00ab
        L_0x009f:
            int r2 = r1.f7821M0
            if (r2 != r6) goto L_0x00a5
            r1.f7821M0 = r14
        L_0x00a5:
            int r2 = r1.f7822N0
            if (r2 != r6) goto L_0x00ab
            r1.f7822N0 = r14
        L_0x00ab:
            z.g[] r2 = r1.f7852z0
            r6 = 0
            r18 = 0
            r29 = 0
        L_0x00b2:
            int r14 = r1.f7851A0
            r15 = 8
            if (r6 >= r14) goto L_0x00c6
            z.g[] r14 = r1.f7852z0
            r14 = r14[r6]
            int r14 = r14.f7756m0
            if (r14 != r15) goto L_0x00c2
            int r18 = r18 + 1
        L_0x00c2:
            int r6 = r6 + 1
            r15 = 1
            goto L_0x00b2
        L_0x00c6:
            if (r18 <= 0) goto L_0x00f3
            int r14 = r14 - r18
            z.g[] r2 = new z.g[r14]
            r6 = 0
            r14 = 0
        L_0x00ce:
            int r15 = r1.f7851A0
            if (r6 >= r15) goto L_0x00eb
            z.g[] r15 = r1.f7852z0
            r15 = r15[r6]
            r19 = r0
            int r0 = r15.f7756m0
            r20 = r2
            r2 = 8
            if (r0 == r2) goto L_0x00e4
            r20[r14] = r15
            int r14 = r14 + 1
        L_0x00e4:
            int r6 = r6 + 1
            r0 = r19
            r2 = r20
            goto L_0x00ce
        L_0x00eb:
            r20 = r2
            r15 = r14
            r14 = r20
        L_0x00f0:
            r19 = r0
            goto L_0x00f6
        L_0x00f3:
            r15 = r14
            r14 = r2
            goto L_0x00f0
        L_0x00f6:
            r1.f7843j1 = r14
            r1.f7844k1 = r15
            int r0 = r1.f7837c1
            java.util.ArrayList r2 = r1.f7840f1
            if (r0 == 0) goto L_0x0616
            z.e r6 = r1.f7719M
            z.e r11 = r1.f7718L
            r18 = r11
            z.e r11 = r1.N
            r31 = r11
            z.e r11 = r1.f7720O
            r20 = r2
            r2 = 1
            if (r0 == r2) goto L_0x0449
            r2 = 2
            if (r0 == r2) goto L_0x030d
            r2 = 3
            if (r0 == r2) goto L_0x0125
        L_0x0117:
            r33 = r3
            r34 = r4
            r35 = r5
            r36 = r7
            r32 = r19
        L_0x0121:
            r30 = 1
            goto L_0x0690
        L_0x0125:
            int r2 = r1.f7839e1
            if (r15 != 0) goto L_0x012a
            goto L_0x0117
        L_0x012a:
            r20.clear()
            z.i r0 = new z.i
            r16 = r3
            z.e r3 = r1.f7718L
            r17 = r4
            z.e r4 = r1.f7719M
            r21 = r5
            z.e r5 = r1.N
            r22 = r6
            z.e r6 = r1.f7720O
            r36 = r7
            r37 = r11
            r33 = r16
            r34 = r17
            r32 = r19
            r11 = r20
            r35 = r21
            r7 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.add(r0)
            if (r2 != 0) goto L_0x01c1
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
        L_0x015b:
            if (r3 >= r15) goto L_0x0223
            r30 = 1
            int r4 = r4 + 1
            r10 = r14[r3]
            int r16 = r1.z(r10, r7)
            r19 = r2
            z.f[] r2 = r10.f7728W
            r2 = r2[r29]
            if (r2 != r13) goto L_0x0171
            int r5 = r5 + 1
        L_0x0171:
            r17 = r5
            if (r6 == r7) goto L_0x017c
            int r2 = r1.f7833Y0
            int r2 = r2 + r6
            int r2 = r2 + r16
            if (r2 <= r7) goto L_0x0182
        L_0x017c:
            z.g r2 = r0.f7805b
            if (r2 == 0) goto L_0x0182
            r2 = 1
            goto L_0x0183
        L_0x0182:
            r2 = 0
        L_0x0183:
            if (r2 != 0) goto L_0x018e
            if (r3 <= 0) goto L_0x018e
            int r5 = r1.f7838d1
            if (r5 <= 0) goto L_0x018e
            if (r4 <= r5) goto L_0x018e
            r2 = 1
        L_0x018e:
            if (r2 == 0) goto L_0x01ab
            z.i r0 = new z.i
            r2 = r3
            z.e r3 = r1.f7718L
            z.e r4 = r1.f7719M
            z.e r5 = r1.N
            z.e r6 = r1.f7720O
            r9 = r2
            r2 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.setStartIndex(r9)
            r11.add(r0)
            r6 = r16
            r4 = 1
            goto L_0x01b9
        L_0x01ab:
            r9 = r3
            r2 = r19
            if (r9 <= 0) goto L_0x01b7
            int r3 = r1.f7833Y0
            int r3 = r3 + r16
            int r3 = r3 + r6
            r6 = r3
            goto L_0x01b9
        L_0x01b7:
            r6 = r16
        L_0x01b9:
            r0.add(r10)
            int r3 = r9 + 1
            r5 = r17
            goto L_0x015b
        L_0x01c1:
            r3 = 0
            r4 = 0
            r5 = 0
            r9 = 0
        L_0x01c5:
            if (r9 >= r15) goto L_0x0222
            r30 = 1
            int r3 = r3 + 1
            r10 = r14[r9]
            int r16 = r1.y(r10, r7)
            z.f[] r6 = r10.f7728W
            r6 = r6[r30]
            if (r6 != r13) goto L_0x01d9
            int r4 = r4 + 1
        L_0x01d9:
            r17 = r4
            if (r5 == r7) goto L_0x01e4
            int r4 = r1.f7834Z0
            int r4 = r4 + r5
            int r4 = r4 + r16
            if (r4 <= r7) goto L_0x01ea
        L_0x01e4:
            z.g r4 = r0.f7805b
            if (r4 == 0) goto L_0x01ea
            r4 = 1
            goto L_0x01eb
        L_0x01ea:
            r4 = 0
        L_0x01eb:
            if (r4 != 0) goto L_0x01f6
            if (r9 <= 0) goto L_0x01f6
            int r6 = r1.f7838d1
            if (r6 <= 0) goto L_0x01f6
            if (r3 <= r6) goto L_0x01f6
            r4 = 1
        L_0x01f6:
            if (r4 == 0) goto L_0x020f
            z.i r0 = new z.i
            z.e r3 = r1.f7718L
            z.e r4 = r1.f7719M
            z.e r5 = r1.N
            z.e r6 = r1.f7720O
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.setStartIndex(r9)
            r11.add(r0)
            r5 = r16
            r3 = 1
            goto L_0x021a
        L_0x020f:
            if (r9 <= 0) goto L_0x0218
            int r4 = r1.f7834Z0
            int r4 = r4 + r16
            int r4 = r4 + r5
            r5 = r4
            goto L_0x021a
        L_0x0218:
            r5 = r16
        L_0x021a:
            r0.add(r10)
            int r9 = r9 + 1
            r4 = r17
            goto L_0x01c5
        L_0x0222:
            r5 = r4
        L_0x0223:
            int r0 = r11.size()
            int r3 = r1.f7858F0
            int r4 = r1.f7854B0
            int r6 = r1.f7859G0
            int r9 = r1.f7855C0
            z.f[] r10 = r1.f7728W
            r13 = r10[r29]
            if (r13 == r12) goto L_0x023e
            r30 = 1
            r10 = r10[r30]
            if (r10 != r12) goto L_0x023c
            goto L_0x023e
        L_0x023c:
            r10 = 0
            goto L_0x023f
        L_0x023e:
            r10 = 1
        L_0x023f:
            if (r5 <= 0) goto L_0x0264
            if (r10 == 0) goto L_0x0264
            r5 = 0
        L_0x0244:
            if (r5 >= r0) goto L_0x0264
            java.lang.Object r10 = r11.get(r5)
            z.i r10 = (z.i) r10
            if (r2 != 0) goto L_0x0258
            int r12 = r10.b()
            int r12 = r7 - r12
            r10.measureMatchConstraints(r12)
            goto L_0x0261
        L_0x0258:
            int r12 = r10.a()
            int r12 = r7 - r12
            r10.measureMatchConstraints(r12)
        L_0x0261:
            int r5 = r5 + 1
            goto L_0x0244
        L_0x0264:
            r24 = r3
            r25 = r4
            r26 = r6
            r27 = r9
            r20 = r18
            r21 = r22
            r22 = r31
            r23 = r37
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x0277:
            if (r3 >= r0) goto L_0x0305
            java.lang.Object r6 = r11.get(r3)
            z.i r6 = (z.i) r6
            if (r2 != 0) goto L_0x02c1
            int r9 = r0 + -1
            if (r3 >= r9) goto L_0x0296
            int r9 = r3 + 1
            java.lang.Object r9 = r11.get(r9)
            z.i r9 = (z.i) r9
            z.g r9 = r9.f7805b
            z.e r9 = r9.f7719M
            r23 = r9
            r27 = 0
            goto L_0x029c
        L_0x0296:
            int r9 = r1.f7855C0
            r27 = r9
            r23 = r37
        L_0x029c:
            z.g r9 = r6.f7805b
            z.e r9 = r9.f7720O
            r19 = r2
            r18 = r6
            r28 = r7
            r18.setup(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            int r10 = r6.b()
            int r4 = java.lang.Math.max(r4, r10)
            int r6 = r6.a()
            int r6 = r6 + r5
            if (r3 <= 0) goto L_0x02bb
            int r5 = r1.f7834Z0
            int r6 = r6 + r5
        L_0x02bb:
            r5 = r6
            r21 = r9
            r25 = 0
            goto L_0x0301
        L_0x02c1:
            int r9 = r0 + -1
            if (r3 >= r9) goto L_0x02d6
            int r9 = r3 + 1
            java.lang.Object r9 = r11.get(r9)
            z.i r9 = (z.i) r9
            z.g r9 = r9.f7805b
            z.e r9 = r9.f7718L
            r22 = r9
            r26 = 0
            goto L_0x02dc
        L_0x02d6:
            int r9 = r1.f7859G0
            r26 = r9
            r22 = r31
        L_0x02dc:
            z.g r9 = r6.f7805b
            z.e r9 = r9.N
            r19 = r2
            r18 = r6
            r28 = r7
            r18.setup(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            int r6 = r18.b()
            int r6 = r6 + r4
            int r4 = r18.a()
            int r4 = java.lang.Math.max(r5, r4)
            if (r3 <= 0) goto L_0x02fb
            int r5 = r1.f7833Y0
            int r6 = r6 + r5
        L_0x02fb:
            r5 = r4
            r4 = r6
            r20 = r9
            r24 = 0
        L_0x0301:
            int r3 = r3 + 1
            goto L_0x0277
        L_0x0305:
            r36[r29] = r4
            r30 = 1
            r36[r30] = r5
            goto L_0x0121
        L_0x030d:
            r33 = r3
            r34 = r4
            r35 = r5
            r36 = r7
            r32 = r19
            r7 = r28
            int r0 = r1.f7839e1
            if (r0 != 0) goto L_0x0342
            int r2 = r1.f7838d1
            if (r2 > 0) goto L_0x0340
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0324:
            if (r2 >= r15) goto L_0x033e
            if (r2 <= 0) goto L_0x032b
            int r5 = r1.f7833Y0
            int r3 = r3 + r5
        L_0x032b:
            r5 = r14[r2]
            if (r5 != 0) goto L_0x0330
            goto L_0x033b
        L_0x0330:
            int r5 = r1.z(r5, r7)
            int r5 = r5 + r3
            if (r5 <= r7) goto L_0x0338
            goto L_0x033e
        L_0x0338:
            int r4 = r4 + 1
            r3 = r5
        L_0x033b:
            int r2 = r2 + 1
            goto L_0x0324
        L_0x033e:
            r2 = 0
            goto L_0x0365
        L_0x0340:
            r4 = r2
            goto L_0x033e
        L_0x0342:
            int r2 = r1.f7838d1
            if (r2 > 0) goto L_0x0364
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0349:
            if (r2 >= r15) goto L_0x0363
            if (r2 <= 0) goto L_0x0350
            int r5 = r1.f7834Z0
            int r3 = r3 + r5
        L_0x0350:
            r5 = r14[r2]
            if (r5 != 0) goto L_0x0355
            goto L_0x0360
        L_0x0355:
            int r5 = r1.y(r5, r7)
            int r5 = r5 + r3
            if (r5 <= r7) goto L_0x035d
            goto L_0x0363
        L_0x035d:
            int r4 = r4 + 1
            r3 = r5
        L_0x0360:
            int r2 = r2 + 1
            goto L_0x0349
        L_0x0363:
            r2 = r4
        L_0x0364:
            r4 = 0
        L_0x0365:
            int[] r3 = r1.i1
            if (r3 != 0) goto L_0x036e
            r3 = 2
            int[] r3 = new int[r3]
            r1.i1 = r3
        L_0x036e:
            if (r2 != 0) goto L_0x0373
            r3 = 1
            if (r0 == r3) goto L_0x0377
        L_0x0373:
            if (r4 != 0) goto L_0x0379
            if (r0 != 0) goto L_0x0379
        L_0x0377:
            r3 = 1
            goto L_0x037a
        L_0x0379:
            r3 = 0
        L_0x037a:
            if (r3 != 0) goto L_0x0440
            if (r0 != 0) goto L_0x0388
            float r2 = (float) r15
            float r5 = (float) r4
            float r2 = r2 / r5
            double r5 = (double) r2
            double r5 = java.lang.Math.ceil(r5)
            int r2 = (int) r5
            goto L_0x0391
        L_0x0388:
            float r4 = (float) r15
            float r5 = (float) r2
            float r4 = r4 / r5
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
        L_0x0391:
            z.g[] r5 = r1.f7842h1
            if (r5 == 0) goto L_0x0398
            int r6 = r5.length
            if (r6 >= r4) goto L_0x039a
        L_0x0398:
            r6 = 0
            goto L_0x039f
        L_0x039a:
            r6 = 0
            java.util.Arrays.fill(r5, r6)
            goto L_0x03a3
        L_0x039f:
            z.g[] r5 = new z.g[r4]
            r1.f7842h1 = r5
        L_0x03a3:
            z.g[] r5 = r1.f7841g1
            if (r5 == 0) goto L_0x03af
            int r9 = r5.length
            if (r9 >= r2) goto L_0x03ab
            goto L_0x03af
        L_0x03ab:
            java.util.Arrays.fill(r5, r6)
            goto L_0x03b3
        L_0x03af:
            z.g[] r5 = new z.g[r2]
            r1.f7841g1 = r5
        L_0x03b3:
            r5 = 0
        L_0x03b4:
            if (r5 >= r4) goto L_0x03f9
            r9 = 0
        L_0x03b7:
            if (r9 >= r2) goto L_0x03f6
            int r10 = r9 * r4
            int r10 = r10 + r5
            r11 = 1
            if (r0 != r11) goto L_0x03c2
            int r10 = r5 * r2
            int r10 = r10 + r9
        L_0x03c2:
            int r11 = r14.length
            if (r10 < r11) goto L_0x03c6
            goto L_0x03f3
        L_0x03c6:
            r10 = r14[r10]
            if (r10 != 0) goto L_0x03cb
            goto L_0x03f3
        L_0x03cb:
            int r11 = r1.z(r10, r7)
            z.g[] r12 = r1.f7842h1
            r12 = r12[r5]
            if (r12 == 0) goto L_0x03db
            int r12 = r12.k()
            if (r12 >= r11) goto L_0x03df
        L_0x03db:
            z.g[] r11 = r1.f7842h1
            r11[r5] = r10
        L_0x03df:
            int r11 = r1.y(r10, r7)
            z.g[] r12 = r1.f7841g1
            r12 = r12[r9]
            if (r12 == 0) goto L_0x03ef
            int r12 = r12.f()
            if (r12 >= r11) goto L_0x03f3
        L_0x03ef:
            z.g[] r11 = r1.f7841g1
            r11[r9] = r10
        L_0x03f3:
            int r9 = r9 + 1
            goto L_0x03b7
        L_0x03f6:
            int r5 = r5 + 1
            goto L_0x03b4
        L_0x03f9:
            r5 = 0
            r9 = 0
        L_0x03fb:
            if (r5 >= r4) goto L_0x0411
            z.g[] r10 = r1.f7842h1
            r10 = r10[r5]
            if (r10 == 0) goto L_0x040e
            if (r5 <= 0) goto L_0x0408
            int r11 = r1.f7833Y0
            int r9 = r9 + r11
        L_0x0408:
            int r10 = r1.z(r10, r7)
            int r10 = r10 + r9
            r9 = r10
        L_0x040e:
            int r5 = r5 + 1
            goto L_0x03fb
        L_0x0411:
            r5 = 0
            r10 = 0
        L_0x0413:
            if (r5 >= r2) goto L_0x0429
            z.g[] r11 = r1.f7841g1
            r11 = r11[r5]
            if (r11 == 0) goto L_0x0426
            if (r5 <= 0) goto L_0x0420
            int r12 = r1.f7834Z0
            int r10 = r10 + r12
        L_0x0420:
            int r11 = r1.y(r11, r7)
            int r11 = r11 + r10
            r10 = r11
        L_0x0426:
            int r5 = r5 + 1
            goto L_0x0413
        L_0x0429:
            r36[r29] = r9
            r11 = 1
            r36[r11] = r10
            if (r0 != 0) goto L_0x0438
            if (r9 <= r7) goto L_0x0377
            if (r4 <= r11) goto L_0x0377
            int r4 = r4 + -1
            goto L_0x037a
        L_0x0438:
            if (r10 <= r7) goto L_0x0377
            if (r2 <= r11) goto L_0x0377
            int r2 = r2 + -1
            goto L_0x037a
        L_0x0440:
            r11 = 1
            int[] r0 = r1.i1
            r0[r29] = r4
            r0[r11] = r2
            goto L_0x0121
        L_0x0449:
            r33 = r3
            r34 = r4
            r35 = r5
            r22 = r6
            r36 = r7
            r37 = r11
            r32 = r19
            r11 = r20
            r7 = r28
            int r2 = r1.f7839e1
            if (r15 != 0) goto L_0x0461
            goto L_0x0121
        L_0x0461:
            r11.clear()
            z.i r0 = new z.i
            z.e r3 = r1.f7718L
            z.e r4 = r1.f7719M
            z.e r5 = r1.N
            z.e r6 = r1.f7720O
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.add(r0)
            if (r2 != 0) goto L_0x04d0
            r3 = 0
            r4 = 0
            r9 = 0
        L_0x0479:
            if (r9 >= r15) goto L_0x052c
            r10 = r14[r9]
            int r16 = r1.z(r10, r7)
            z.f[] r5 = r10.f7728W
            r5 = r5[r29]
            if (r5 != r13) goto L_0x0489
            int r3 = r3 + 1
        L_0x0489:
            r17 = r3
            if (r4 == r7) goto L_0x0494
            int r3 = r1.f7833Y0
            int r3 = r3 + r4
            int r3 = r3 + r16
            if (r3 <= r7) goto L_0x049a
        L_0x0494:
            z.g r3 = r0.f7805b
            if (r3 == 0) goto L_0x049a
            r3 = 1
            goto L_0x049b
        L_0x049a:
            r3 = 0
        L_0x049b:
            if (r3 != 0) goto L_0x04a8
            if (r9 <= 0) goto L_0x04a8
            int r5 = r1.f7838d1
            if (r5 <= 0) goto L_0x04a8
            int r5 = r9 % r5
            if (r5 != 0) goto L_0x04a8
            r3 = 1
        L_0x04a8:
            if (r3 == 0) goto L_0x04c0
            z.i r0 = new z.i
            z.e r3 = r1.f7718L
            z.e r4 = r1.f7719M
            z.e r5 = r1.N
            z.e r6 = r1.f7720O
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.setStartIndex(r9)
            r11.add(r0)
        L_0x04bd:
            r4 = r16
            goto L_0x04c8
        L_0x04c0:
            if (r9 <= 0) goto L_0x04bd
            int r3 = r1.f7833Y0
            int r3 = r3 + r16
            int r3 = r3 + r4
            r4 = r3
        L_0x04c8:
            r0.add(r10)
            int r9 = r9 + 1
            r3 = r17
            goto L_0x0479
        L_0x04d0:
            r3 = 0
            r4 = 0
            r9 = 0
        L_0x04d3:
            if (r9 >= r15) goto L_0x052c
            r10 = r14[r9]
            int r16 = r1.y(r10, r7)
            z.f[] r5 = r10.f7728W
            r30 = 1
            r5 = r5[r30]
            if (r5 != r13) goto L_0x04e5
            int r3 = r3 + 1
        L_0x04e5:
            r17 = r3
            if (r4 == r7) goto L_0x04f0
            int r3 = r1.f7834Z0
            int r3 = r3 + r4
            int r3 = r3 + r16
            if (r3 <= r7) goto L_0x04f6
        L_0x04f0:
            z.g r3 = r0.f7805b
            if (r3 == 0) goto L_0x04f6
            r3 = 1
            goto L_0x04f7
        L_0x04f6:
            r3 = 0
        L_0x04f7:
            if (r3 != 0) goto L_0x0504
            if (r9 <= 0) goto L_0x0504
            int r5 = r1.f7838d1
            if (r5 <= 0) goto L_0x0504
            int r5 = r9 % r5
            if (r5 != 0) goto L_0x0504
            r3 = 1
        L_0x0504:
            if (r3 == 0) goto L_0x051c
            z.i r0 = new z.i
            z.e r3 = r1.f7718L
            z.e r4 = r1.f7719M
            z.e r5 = r1.N
            z.e r6 = r1.f7720O
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.setStartIndex(r9)
            r11.add(r0)
        L_0x0519:
            r4 = r16
            goto L_0x0524
        L_0x051c:
            if (r9 <= 0) goto L_0x0519
            int r3 = r1.f7834Z0
            int r3 = r3 + r16
            int r3 = r3 + r4
            r4 = r3
        L_0x0524:
            r0.add(r10)
            int r9 = r9 + 1
            r3 = r17
            goto L_0x04d3
        L_0x052c:
            int r0 = r11.size()
            int r4 = r1.f7858F0
            int r5 = r1.f7854B0
            int r6 = r1.f7859G0
            int r9 = r1.f7855C0
            z.f[] r10 = r1.f7728W
            r13 = r10[r29]
            if (r13 == r12) goto L_0x0547
            r30 = 1
            r10 = r10[r30]
            if (r10 != r12) goto L_0x0545
            goto L_0x0547
        L_0x0545:
            r10 = 0
            goto L_0x0548
        L_0x0547:
            r10 = 1
        L_0x0548:
            if (r3 <= 0) goto L_0x056d
            if (r10 == 0) goto L_0x056d
            r3 = 0
        L_0x054d:
            if (r3 >= r0) goto L_0x056d
            java.lang.Object r10 = r11.get(r3)
            z.i r10 = (z.i) r10
            if (r2 != 0) goto L_0x0561
            int r12 = r10.b()
            int r12 = r7 - r12
            r10.measureMatchConstraints(r12)
            goto L_0x056a
        L_0x0561:
            int r12 = r10.a()
            int r12 = r7 - r12
            r10.measureMatchConstraints(r12)
        L_0x056a:
            int r3 = r3 + 1
            goto L_0x054d
        L_0x056d:
            r24 = r4
            r25 = r5
            r26 = r6
            r27 = r9
            r20 = r18
            r21 = r22
            r22 = r31
            r23 = r37
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x0580:
            if (r3 >= r0) goto L_0x060e
            java.lang.Object r6 = r11.get(r3)
            z.i r6 = (z.i) r6
            if (r2 != 0) goto L_0x05ca
            int r9 = r0 + -1
            if (r3 >= r9) goto L_0x059f
            int r9 = r3 + 1
            java.lang.Object r9 = r11.get(r9)
            z.i r9 = (z.i) r9
            z.g r9 = r9.f7805b
            z.e r9 = r9.f7719M
            r23 = r9
            r27 = 0
            goto L_0x05a5
        L_0x059f:
            int r9 = r1.f7855C0
            r27 = r9
            r23 = r37
        L_0x05a5:
            z.g r9 = r6.f7805b
            z.e r9 = r9.f7720O
            r19 = r2
            r18 = r6
            r28 = r7
            r18.setup(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            int r10 = r6.b()
            int r4 = java.lang.Math.max(r4, r10)
            int r6 = r6.a()
            int r6 = r6 + r5
            if (r3 <= 0) goto L_0x05c4
            int r5 = r1.f7834Z0
            int r6 = r6 + r5
        L_0x05c4:
            r5 = r6
            r21 = r9
            r25 = 0
            goto L_0x060a
        L_0x05ca:
            int r9 = r0 + -1
            if (r3 >= r9) goto L_0x05df
            int r9 = r3 + 1
            java.lang.Object r9 = r11.get(r9)
            z.i r9 = (z.i) r9
            z.g r9 = r9.f7805b
            z.e r9 = r9.f7718L
            r22 = r9
            r26 = 0
            goto L_0x05e5
        L_0x05df:
            int r9 = r1.f7859G0
            r26 = r9
            r22 = r31
        L_0x05e5:
            z.g r9 = r6.f7805b
            z.e r9 = r9.N
            r19 = r2
            r18 = r6
            r28 = r7
            r18.setup(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            int r6 = r18.b()
            int r6 = r6 + r4
            int r4 = r18.a()
            int r4 = java.lang.Math.max(r5, r4)
            if (r3 <= 0) goto L_0x0604
            int r5 = r1.f7833Y0
            int r6 = r6 + r5
        L_0x0604:
            r5 = r4
            r4 = r6
            r20 = r9
            r24 = 0
        L_0x060a:
            int r3 = r3 + 1
            goto L_0x0580
        L_0x060e:
            r36[r29] = r4
            r30 = 1
            r36[r30] = r5
            goto L_0x0121
        L_0x0616:
            r11 = r2
            r33 = r3
            r34 = r4
            r35 = r5
            r36 = r7
            r32 = r19
            r7 = r28
            int r2 = r1.f7839e1
            if (r15 != 0) goto L_0x0629
            goto L_0x0121
        L_0x0629:
            int r0 = r11.size()
            if (r0 != 0) goto L_0x0640
            z.i r0 = new z.i
            z.e r3 = r1.f7718L
            z.e r4 = r1.f7719M
            z.e r5 = r1.N
            z.e r6 = r1.f7720O
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r11.add(r0)
            goto L_0x0675
        L_0x0640:
            r0 = 0
            java.lang.Object r3 = r11.get(r0)
            r18 = r3
            z.i r18 = (z.i) r18
            r18.clear()
            int r0 = r1.f7858F0
            int r3 = r1.f7854B0
            int r4 = r1.f7859G0
            int r5 = r1.f7855C0
            z.e r6 = r1.N
            z.e r9 = r1.f7720O
            z.e r10 = r1.f7718L
            z.e r11 = r1.f7719M
            r24 = r0
            r19 = r2
            r25 = r3
            r26 = r4
            r27 = r5
            r22 = r6
            r28 = r7
            r23 = r9
            r20 = r10
            r21 = r11
            r18.setup(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r0 = r18
        L_0x0675:
            r2 = 0
        L_0x0676:
            if (r2 >= r15) goto L_0x0680
            r3 = r14[r2]
            r0.add(r3)
            int r2 = r2 + 1
            goto L_0x0676
        L_0x0680:
            int r2 = r0.b()
            r29 = 0
            r36[r29] = r2
            int r0 = r0.a()
            r30 = 1
            r36[r30] = r0
        L_0x0690:
            r0 = r36[r29]
            int r0 = r0 + r32
            int r0 = r0 + r33
            r2 = r36[r30]
            int r2 = r2 + r34
            int r2 = r2 + r35
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1073741824(0x40000000, float:2.0)
            if (r8 != r4) goto L_0x06a7
            r0 = r40
        L_0x06a4:
            r10 = r41
            goto L_0x06b6
        L_0x06a7:
            if (r8 != r3) goto L_0x06b0
            r9 = r40
            int r0 = java.lang.Math.min(r0, r9)
            goto L_0x06a4
        L_0x06b0:
            r10 = r41
            if (r8 != 0) goto L_0x06b5
            goto L_0x06b6
        L_0x06b5:
            r0 = 0
        L_0x06b6:
            if (r10 != r4) goto L_0x06bb
            r2 = r42
            goto L_0x06c8
        L_0x06bb:
            if (r10 != r3) goto L_0x06c4
            r11 = r42
            int r2 = java.lang.Math.min(r2, r11)
            goto L_0x06c8
        L_0x06c4:
            if (r10 != 0) goto L_0x06c7
            goto L_0x06c8
        L_0x06c7:
            r2 = 0
        L_0x06c8:
            r1.setMeasure(r0, r2)
            r1.setWidth(r0)
            r1.setHeight(r2)
            int r0 = r1.f7851A0
            if (r0 <= 0) goto L_0x06d7
            r14 = 1
            goto L_0x06d8
        L_0x06d7:
            r14 = 0
        L_0x06d8:
            r1.f7860H0 = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.j.measure(int, int, int, int):void");
    }

    public void setFirstHorizontalBias(float f2) {
        this.f7829U0 = f2;
    }

    public void setFirstHorizontalStyle(int i2) {
        this.f7823O0 = i2;
    }

    public void setFirstVerticalBias(float f2) {
        this.f7830V0 = f2;
    }

    public void setFirstVerticalStyle(int i2) {
        this.f7824P0 = i2;
    }

    public void setHorizontalAlign(int i2) {
        this.f7835a1 = i2;
    }

    public void setHorizontalBias(float f2) {
        this.f7827S0 = f2;
    }

    public void setHorizontalGap(int i2) {
        this.f7833Y0 = i2;
    }

    public void setHorizontalStyle(int i2) {
        this.f7821M0 = i2;
    }

    public void setLastHorizontalBias(float f2) {
        this.f7831W0 = f2;
    }

    public void setLastHorizontalStyle(int i2) {
        this.f7825Q0 = i2;
    }

    public void setLastVerticalBias(float f2) {
        this.f7832X0 = f2;
    }

    public void setLastVerticalStyle(int i2) {
        this.f7826R0 = i2;
    }

    public void setMaxElementsWrap(int i2) {
        this.f7838d1 = i2;
    }

    public void setOrientation(int i2) {
        this.f7839e1 = i2;
    }

    public void setVerticalAlign(int i2) {
        this.f7836b1 = i2;
    }

    public void setVerticalBias(float f2) {
        this.f7828T0 = f2;
    }

    public void setVerticalGap(int i2) {
        this.f7834Z0 = i2;
    }

    public void setVerticalStyle(int i2) {
        this.f7822N0 = i2;
    }

    public void setWrapMode(int i2) {
        this.f7837c1 = i2;
    }

    public final int y(g gVar, int i2) {
        g gVar2;
        if (gVar == null) {
            return 0;
        }
        if (gVar.f7728W[1] == C0822f.f7704c) {
            int i3 = gVar.f7771u;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (gVar.f7708B * ((float) i2));
                if (i4 != gVar.f()) {
                    gVar.setMeasureRequested(true);
                    x(gVar, gVar.f7728W[0], gVar.k(), C0822f.f7702a, i4);
                }
                return i4;
            }
            gVar2 = gVar;
            if (i3 == 1) {
                return gVar2.f();
            }
            if (i3 == 3) {
                return (int) ((((float) gVar2.k()) * gVar2.f7733a0) + 0.5f);
            }
        } else {
            gVar2 = gVar;
        }
        return gVar2.f();
    }

    public final int z(g gVar, int i2) {
        g gVar2;
        if (gVar == null) {
            return 0;
        }
        if (gVar.f7728W[0] == C0822f.f7704c) {
            int i3 = gVar.f7769t;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (gVar.f7779y * ((float) i2));
                if (i4 != gVar.k()) {
                    gVar.setMeasureRequested(true);
                    x(gVar, C0822f.f7702a, i4, gVar.f7728W[1], gVar.f());
                }
                return i4;
            }
            gVar2 = gVar;
            if (i3 == 1) {
                return gVar2.k();
            }
            if (i3 == 3) {
                return (int) ((((float) gVar2.f()) * gVar2.f7733a0) + 0.5f);
            }
        } else {
            gVar2 = gVar;
        }
        return gVar2.k();
    }
}
