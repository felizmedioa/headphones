package z;

import A.b;
import A.c;
import A.f;
import androidx.constraintlayout.widget.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import u.g;

public class h extends q {

    /* renamed from: A0  reason: collision with root package name */
    public final b f7782A0 = new b(this);

    /* renamed from: B0  reason: collision with root package name */
    public final f f7783B0 = new f(this);

    /* renamed from: C0  reason: collision with root package name */
    public int f7784C0;

    /* renamed from: D0  reason: collision with root package name */
    public c f7785D0 = null;

    /* renamed from: E0  reason: collision with root package name */
    public boolean f7786E0 = false;

    /* renamed from: F0  reason: collision with root package name */
    public g f7787F0;

    /* renamed from: G0  reason: collision with root package name */
    public final u.f f7788G0 = new u.f();

    /* renamed from: H0  reason: collision with root package name */
    public int f7789H0;

    /* renamed from: I0  reason: collision with root package name */
    public int f7790I0;

    /* renamed from: J0  reason: collision with root package name */
    public int f7791J0 = 0;

    /* renamed from: K0  reason: collision with root package name */
    public int f7792K0 = 0;

    /* renamed from: L0  reason: collision with root package name */
    public C0819c[] f7793L0 = new C0819c[4];

    /* renamed from: M0  reason: collision with root package name */
    public C0819c[] f7794M0 = new C0819c[4];

    /* renamed from: N0  reason: collision with root package name */
    public int f7795N0 = 257;

    /* renamed from: O0  reason: collision with root package name */
    public boolean f7796O0 = false;

    /* renamed from: P0  reason: collision with root package name */
    public boolean f7797P0 = false;

    /* renamed from: Q0  reason: collision with root package name */
    public WeakReference f7798Q0 = null;

    /* renamed from: R0  reason: collision with root package name */
    public WeakReference f7799R0 = null;

    /* renamed from: S0  reason: collision with root package name */
    public WeakReference f7800S0 = null;

    /* renamed from: T0  reason: collision with root package name */
    public WeakReference f7801T0 = null;

    /* renamed from: U0  reason: collision with root package name */
    public final HashSet f7802U0 = new HashSet();

    /* renamed from: V0  reason: collision with root package name */
    public final b.a f7803V0 = new b.a();

    public h() {
    }

    public static void A(g gVar, c cVar, b.a aVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        int i3;
        if (cVar != null) {
            if (gVar.f7756m0 == 8 || (gVar instanceof k) || (gVar instanceof C0817a)) {
                aVar.f7e = 0;
                aVar.f8f = 0;
                return;
            }
            C0822f[] fVarArr = gVar.f7728W;
            aVar.f3a = fVarArr[0];
            aVar.f4b = fVarArr[1];
            aVar.f5c = gVar.k();
            aVar.f6d = gVar.f();
            aVar.f10i = false;
            aVar.f11j = 0;
            C0822f fVar = aVar.f3a;
            C0822f fVar2 = C0822f.f7704c;
            if (fVar == fVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (aVar.f4b == fVar2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 || gVar.f7733a0 <= 0.0f) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z3 || gVar.f7733a0 <= 0.0f) {
                z5 = false;
            } else {
                z5 = true;
            }
            C0822f fVar3 = C0822f.f7703b;
            C0822f fVar4 = C0822f.f7702a;
            if (z2 && gVar.n(0) && gVar.f7769t == 0 && !z4) {
                aVar.f3a = fVar3;
                if (z3 && gVar.f7771u == 0) {
                    aVar.f3a = fVar4;
                }
                z2 = false;
            }
            if (z3 && gVar.n(1) && gVar.f7771u == 0 && !z5) {
                aVar.f4b = fVar3;
                if (z2 && gVar.f7769t == 0) {
                    aVar.f4b = fVar4;
                }
                z3 = false;
            }
            if (gVar.t()) {
                aVar.f3a = fVar4;
                z2 = false;
            }
            if (gVar.u()) {
                aVar.f4b = fVar4;
                z3 = false;
            }
            int[] iArr = gVar.f7773v;
            if (z4) {
                if (iArr[0] == 4) {
                    aVar.f3a = fVar4;
                } else if (!z3) {
                    if (aVar.f4b == fVar4) {
                        i3 = aVar.f6d;
                    } else {
                        aVar.f3a = fVar3;
                        ((d) cVar).measure(gVar, aVar);
                        i3 = aVar.f8f;
                    }
                    aVar.f3a = fVar4;
                    aVar.f5c = (int) (gVar.f7733a0 * ((float) i3));
                }
            }
            if (z5) {
                if (iArr[1] == 4) {
                    aVar.f4b = fVar4;
                } else if (!z2) {
                    if (aVar.f3a == fVar4) {
                        i2 = aVar.f5c;
                    } else {
                        aVar.f4b = fVar3;
                        ((d) cVar).measure(gVar, aVar);
                        i2 = aVar.f7e;
                    }
                    aVar.f4b = fVar4;
                    if (gVar.f7735b0 == -1) {
                        aVar.f6d = (int) (((float) i2) / gVar.f7733a0);
                    } else {
                        aVar.f6d = (int) (gVar.f7733a0 * ((float) i2));
                    }
                }
            }
            ((d) cVar).measure(gVar, aVar);
            gVar.setWidth(aVar.f7e);
            gVar.setHeight(aVar.f8f);
            gVar.setHasBaseline(aVar.h);
            gVar.setBaselineDistance(aVar.f9g);
            aVar.f11j = 0;
        }
    }

    public final boolean B(int i2) {
        if ((this.f7795N0 & i2) == i2) {
            return true;
        }
        return false;
    }

    public void addHorizontalWrapMaxVariable(C0821e eVar) {
        WeakReference weakReference = this.f7801T0;
        if (weakReference == null || weakReference.get() == null || eVar.c() > ((C0821e) this.f7801T0.get()).c()) {
            this.f7801T0 = new WeakReference(eVar);
        }
    }

    public void addHorizontalWrapMinVariable(C0821e eVar) {
        WeakReference weakReference = this.f7799R0;
        if (weakReference == null || weakReference.get() == null || eVar.c() > ((C0821e) this.f7799R0.get()).c()) {
            this.f7799R0 = new WeakReference(eVar);
        }
    }

    public void defineTerminalWidgets() {
        C0822f[] fVarArr = this.f7728W;
        this.f7783B0.defineTerminalWidgets(fVarArr[0], fVarArr[1]);
    }

    public void fillMetrics(g gVar) {
        this.f7787F0 = gVar;
        this.f7788G0.fillMetrics(gVar);
    }

    public void getSceneString(StringBuilder sb) {
        sb.append(this.f7753l + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f7730Y);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f7731Z);
        sb.append("\n");
        Iterator it = this.f7865z0.iterator();
        while (it.hasNext()) {
            ((g) it.next()).getSceneString(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public void invalidateGraph() {
        this.f7783B0.invalidateGraph();
    }

    public void invalidateMeasures() {
        this.f7783B0.invalidateMeasures();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v26, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v25, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v37, resolved type: A.r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v40, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v41, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v45, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r23v1 */
    /* JADX WARNING: type inference failed for: r8v7, types: [boolean] */
    /* JADX WARNING: type inference failed for: r8v9 */
    /* JADX WARNING: type inference failed for: r8v10 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x0458  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x0495  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x04aa  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x04c0  */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x0629  */
    /* JADX WARNING: Removed duplicated region for block: B:353:0x0669  */
    /* JADX WARNING: Removed duplicated region for block: B:359:0x0685 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:377:0x06ff  */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x071c  */
    /* JADX WARNING: Removed duplicated region for block: B:381:0x0729  */
    /* JADX WARNING: Removed duplicated region for block: B:383:0x072c  */
    /* JADX WARNING: Removed duplicated region for block: B:397:0x076c  */
    /* JADX WARNING: Removed duplicated region for block: B:398:0x076e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void layout() {
        /*
            r29 = this;
            r1 = r29
            r2 = 0
            r1.f7737c0 = r2
            r1.f7739d0 = r2
            r1.f7796O0 = r2
            r1.f7797P0 = r2
            java.util.ArrayList r0 = r1.f7865z0
            int r3 = r0.size()
            int r0 = r1.k()
            int r0 = java.lang.Math.max(r2, r0)
            int r4 = r1.f()
            int r4 = java.lang.Math.max(r2, r4)
            z.f[] r5 = r1.f7728W
            r6 = 1
            r7 = r5[r6]
            r5 = r5[r2]
            int r8 = r1.f7784C0
            z.f r9 = z.C0822f.f7704c
            if (r8 != 0) goto L_0x007e
            int r8 = r1.f7795N0
            boolean r8 = z.n.b(r8, r6)
            if (r8 == 0) goto L_0x007e
            A.c r8 = r1.f7785D0
            A.j.solvingPass(r1, r8)
            r8 = 0
        L_0x003c:
            if (r8 >= r3) goto L_0x007e
            java.util.ArrayList r10 = r1.f7865z0
            java.lang.Object r10 = r10.get(r8)
            z.g r10 = (z.g) r10
            boolean r11 = r10.s()
            if (r11 == 0) goto L_0x007b
            boolean r11 = r10 instanceof z.k
            if (r11 != 0) goto L_0x007b
            boolean r11 = r10 instanceof z.C0817a
            if (r11 != 0) goto L_0x007b
            boolean r11 = r10 instanceof z.p
            if (r11 != 0) goto L_0x007b
            boolean r11 = r10.f7715I
            if (r11 != 0) goto L_0x007b
            z.f r11 = r10.e(r2)
            z.f r12 = r10.e(r6)
            if (r11 != r9) goto L_0x0071
            int r11 = r10.f7769t
            if (r11 == r6) goto L_0x0071
            if (r12 != r9) goto L_0x0071
            int r11 = r10.f7771u
            if (r11 == r6) goto L_0x0071
            goto L_0x007b
        L_0x0071:
            A.b$a r11 = new A.b$a
            r11.<init>()
            A.c r12 = r1.f7785D0
            A(r10, r12, r11)
        L_0x007b:
            int r8 = r8 + 1
            goto L_0x003c
        L_0x007e:
            z.f r8 = z.C0822f.f7702a
            z.f r10 = z.C0822f.f7703b
            u.f r11 = r1.f7788G0
            r13 = 2
            if (r3 <= r13) goto L_0x008c
            if (r5 == r10) goto L_0x0091
            if (r7 != r10) goto L_0x008c
            goto L_0x0091
        L_0x008c:
            r20 = r3
            r3 = r4
            goto L_0x04c6
        L_0x0091:
            int r14 = r1.f7795N0
            r15 = 1024(0x400, float:1.435E-42)
            boolean r14 = z.n.b(r14, r15)
            if (r14 == 0) goto L_0x008c
            A.c r14 = r1.f7785D0
            java.util.ArrayList r15 = r1.f7865z0
            int r13 = r15.size()
            r17 = 0
        L_0x00a5:
            if (r2 >= r13) goto L_0x00db
            java.lang.Object r18 = r15.get(r2)
            r12 = r18
            z.g r12 = (z.g) r12
            r18 = 1
            z.f[] r6 = r1.f7728W
            r19 = r2
            r2 = r6[r17]
            r6 = r6[r18]
            r20 = r3
            z.f[] r3 = r12.f7728W
            r21 = r3
            r3 = r21[r17]
            r22 = r4
            r4 = r21[r18]
            boolean r2 = A.k.b(r2, r6, r3, r4)
            if (r2 != 0) goto L_0x00cd
            goto L_0x0490
        L_0x00cd:
            boolean r2 = r12 instanceof z.j
            if (r2 == 0) goto L_0x00d3
            goto L_0x0490
        L_0x00d3:
            int r2 = r19 + 1
            r3 = r20
            r4 = r22
            r6 = 1
            goto L_0x00a5
        L_0x00db:
            r20 = r3
            r22 = r4
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r12 = 0
            r19 = 0
            r21 = 0
        L_0x00e8:
            r18 = 1
            if (r2 >= r13) goto L_0x0200
            java.lang.Object r23 = r15.get(r2)
            r24 = r2
            r2 = r23
            z.g r2 = (z.g) r2
            r23 = r3
            z.f[] r3 = r1.f7728W
            r25 = r3
            r3 = r25[r17]
            r26 = r4
            r4 = r25[r18]
            r25 = r6
            z.f[] r6 = r2.f7728W
            r27 = r6
            r6 = r27[r17]
            r28 = r12
            r12 = r27[r18]
            boolean r3 = A.k.b(r3, r4, r6, r12)
            if (r3 != 0) goto L_0x0119
            A.b$a r3 = r1.f7803V0
            A(r2, r14, r3)
        L_0x0119:
            boolean r3 = r2 instanceof z.k
            if (r3 == 0) goto L_0x014c
            r4 = r2
            z.k r4 = (z.k) r4
            int r6 = r4.f7848D0
            if (r6 != 0) goto L_0x0132
            if (r25 != 0) goto L_0x012c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            goto L_0x012e
        L_0x012c:
            r6 = r25
        L_0x012e:
            r6.add(r4)
            goto L_0x0134
        L_0x0132:
            r6 = r25
        L_0x0134:
            int r12 = r4.f7848D0
            r27 = r3
            r3 = 1
            if (r12 != r3) goto L_0x0149
            if (r23 != 0) goto L_0x0143
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            goto L_0x0145
        L_0x0143:
            r3 = r23
        L_0x0145:
            r3.add(r4)
            goto L_0x0152
        L_0x0149:
            r3 = r23
            goto L_0x0152
        L_0x014c:
            r27 = r3
            r3 = r23
            r6 = r25
        L_0x0152:
            boolean r4 = r2 instanceof z.m
            if (r4 == 0) goto L_0x01ae
            boolean r4 = r2 instanceof z.C0817a
            if (r4 == 0) goto L_0x018e
            r4 = r2
            z.a r4 = (z.C0817a) r4
            int r12 = r4.y()
            if (r12 != 0) goto L_0x0172
            if (r26 != 0) goto L_0x016b
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            goto L_0x016d
        L_0x016b:
            r12 = r26
        L_0x016d:
            r12.add(r4)
            r26 = r12
        L_0x0172:
            int r12 = r4.y()
            r23 = r3
            r3 = 1
            if (r12 != r3) goto L_0x0189
            if (r28 != 0) goto L_0x0183
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            goto L_0x0185
        L_0x0183:
            r12 = r28
        L_0x0185:
            r12.add(r4)
            goto L_0x018b
        L_0x0189:
            r12 = r28
        L_0x018b:
            r4 = r26
            goto L_0x01b4
        L_0x018e:
            r23 = r3
            r3 = r2
            z.m r3 = (z.m) r3
            if (r26 != 0) goto L_0x019b
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            goto L_0x019d
        L_0x019b:
            r4 = r26
        L_0x019d:
            r4.add(r3)
            if (r28 != 0) goto L_0x01a8
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            goto L_0x01aa
        L_0x01a8:
            r12 = r28
        L_0x01aa:
            r12.add(r3)
            goto L_0x01b4
        L_0x01ae:
            r23 = r3
            r4 = r26
            r12 = r28
        L_0x01b4:
            z.e r3 = r2.f7718L
            z.e r3 = r3.f7699f
            if (r3 != 0) goto L_0x01d4
            z.e r3 = r2.N
            z.e r3 = r3.f7699f
            if (r3 != 0) goto L_0x01d4
            if (r27 != 0) goto L_0x01d4
            boolean r3 = r2 instanceof z.C0817a
            if (r3 != 0) goto L_0x01d4
            if (r19 != 0) goto L_0x01cd
            java.util.ArrayList r19 = new java.util.ArrayList
            r19.<init>()
        L_0x01cd:
            r3 = r19
            r3.add(r2)
            r19 = r3
        L_0x01d4:
            z.e r3 = r2.f7719M
            z.e r3 = r3.f7699f
            if (r3 != 0) goto L_0x01fa
            z.e r3 = r2.f7720O
            z.e r3 = r3.f7699f
            if (r3 != 0) goto L_0x01fa
            z.e r3 = r2.f7721P
            z.e r3 = r3.f7699f
            if (r3 != 0) goto L_0x01fa
            if (r27 != 0) goto L_0x01fa
            boolean r3 = r2 instanceof z.C0817a
            if (r3 != 0) goto L_0x01fa
            if (r21 != 0) goto L_0x01f3
            java.util.ArrayList r21 = new java.util.ArrayList
            r21.<init>()
        L_0x01f3:
            r3 = r21
            r3.add(r2)
            r21 = r3
        L_0x01fa:
            int r2 = r24 + 1
            r3 = r23
            goto L_0x00e8
        L_0x0200:
            r23 = r3
            r26 = r4
            r25 = r6
            r28 = r12
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r23 == 0) goto L_0x0227
            java.util.Iterator r3 = r23.iterator()
        L_0x0213:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0227
            java.lang.Object r4 = r3.next()
            z.k r4 = (z.k) r4
            r6 = 0
            r12 = 0
            A.k.a(r4, r6, r2, r12)
            r17 = 0
            goto L_0x0213
        L_0x0227:
            r6 = 0
            r12 = 0
            if (r26 == 0) goto L_0x0248
            java.util.Iterator r3 = r26.iterator()
        L_0x022f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0248
            java.lang.Object r4 = r3.next()
            z.m r4 = (z.m) r4
            A.r r14 = A.k.a(r4, r6, r2, r12)
            r4.addDependents(r2, r6, r14)
            r14.cleanup(r2)
            r6 = 0
            r12 = 0
            goto L_0x022f
        L_0x0248:
            z.d r3 = z.C0820d.f7686a
            z.e r3 = r1.d(r3)
            java.util.HashSet r3 = r3.f7694a
            if (r3 == 0) goto L_0x026a
            java.util.Iterator r3 = r3.iterator()
        L_0x0256:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x026a
            java.lang.Object r4 = r3.next()
            z.e r4 = (z.C0821e) r4
            z.g r4 = r4.f7697d
            r6 = 0
            r12 = 0
            A.k.a(r4, r6, r2, r12)
            goto L_0x0256
        L_0x026a:
            z.d r3 = z.C0820d.f7688c
            z.e r3 = r1.d(r3)
            java.util.HashSet r3 = r3.f7694a
            if (r3 == 0) goto L_0x028c
            java.util.Iterator r3 = r3.iterator()
        L_0x0278:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x028c
            java.lang.Object r4 = r3.next()
            z.e r4 = (z.C0821e) r4
            z.g r4 = r4.f7697d
            r6 = 0
            r12 = 0
            A.k.a(r4, r6, r2, r12)
            goto L_0x0278
        L_0x028c:
            z.d r3 = z.C0820d.f7691f
            z.e r4 = r1.d(r3)
            java.util.HashSet r4 = r4.f7694a
            if (r4 == 0) goto L_0x02ae
            java.util.Iterator r4 = r4.iterator()
        L_0x029a:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x02ae
            java.lang.Object r6 = r4.next()
            z.e r6 = (z.C0821e) r6
            z.g r6 = r6.f7697d
            r12 = 0
            r14 = 0
            A.k.a(r6, r12, r2, r14)
            goto L_0x029a
        L_0x02ae:
            r12 = 0
            r14 = 0
            if (r19 == 0) goto L_0x02c6
            java.util.Iterator r4 = r19.iterator()
        L_0x02b6:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x02c6
            java.lang.Object r6 = r4.next()
            z.g r6 = (z.g) r6
            A.k.a(r6, r12, r2, r14)
            goto L_0x02b6
        L_0x02c6:
            if (r25 == 0) goto L_0x02dd
            java.util.Iterator r4 = r25.iterator()
        L_0x02cc:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x02dd
            java.lang.Object r6 = r4.next()
            z.k r6 = (z.k) r6
            r12 = 1
            A.k.a(r6, r12, r2, r14)
            goto L_0x02cc
        L_0x02dd:
            r12 = 1
            if (r28 == 0) goto L_0x0301
            java.util.Iterator r4 = r28.iterator()
        L_0x02e4:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0301
            java.lang.Object r6 = r4.next()
            z.m r6 = (z.m) r6
            r19 = r4
            A.r r4 = A.k.a(r6, r12, r2, r14)
            r6.addDependents(r2, r12, r4)
            r4.cleanup(r2)
            r4 = r19
            r12 = 1
            r14 = 0
            goto L_0x02e4
        L_0x0301:
            z.d r4 = z.C0820d.f7687b
            z.e r4 = r1.d(r4)
            java.util.HashSet r4 = r4.f7694a
            if (r4 == 0) goto L_0x0323
            java.util.Iterator r4 = r4.iterator()
        L_0x030f:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0323
            java.lang.Object r6 = r4.next()
            z.e r6 = (z.C0821e) r6
            z.g r6 = r6.f7697d
            r12 = 1
            r14 = 0
            A.k.a(r6, r12, r2, r14)
            goto L_0x030f
        L_0x0323:
            z.d r4 = z.C0820d.f7690e
            z.e r4 = r1.d(r4)
            java.util.HashSet r4 = r4.f7694a
            if (r4 == 0) goto L_0x0345
            java.util.Iterator r4 = r4.iterator()
        L_0x0331:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0345
            java.lang.Object r6 = r4.next()
            z.e r6 = (z.C0821e) r6
            z.g r6 = r6.f7697d
            r12 = 1
            r14 = 0
            A.k.a(r6, r12, r2, r14)
            goto L_0x0331
        L_0x0345:
            z.d r4 = z.C0820d.f7689d
            z.e r4 = r1.d(r4)
            java.util.HashSet r4 = r4.f7694a
            if (r4 == 0) goto L_0x0367
            java.util.Iterator r4 = r4.iterator()
        L_0x0353:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0367
            java.lang.Object r6 = r4.next()
            z.e r6 = (z.C0821e) r6
            z.g r6 = r6.f7697d
            r12 = 1
            r14 = 0
            A.k.a(r6, r12, r2, r14)
            goto L_0x0353
        L_0x0367:
            z.e r3 = r1.d(r3)
            java.util.HashSet r3 = r3.f7694a
            if (r3 == 0) goto L_0x0387
            java.util.Iterator r3 = r3.iterator()
        L_0x0373:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0387
            java.lang.Object r4 = r3.next()
            z.e r4 = (z.C0821e) r4
            z.g r4 = r4.f7697d
            r12 = 1
            r14 = 0
            A.k.a(r4, r12, r2, r14)
            goto L_0x0373
        L_0x0387:
            r12 = 1
            r14 = 0
            if (r21 == 0) goto L_0x039f
            java.util.Iterator r3 = r21.iterator()
        L_0x038f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x039f
            java.lang.Object r4 = r3.next()
            z.g r4 = (z.g) r4
            A.k.a(r4, r12, r2, r14)
            goto L_0x038f
        L_0x039f:
            r3 = 0
        L_0x03a0:
            if (r3 >= r13) goto L_0x040d
            java.lang.Object r4 = r15.get(r3)
            z.g r4 = (z.g) r4
            z.f[] r6 = r4.f7728W
            r17 = 0
            r12 = r6[r17]
            if (r12 != r9) goto L_0x0404
            r18 = 1
            r6 = r6[r18]
            if (r6 != r9) goto L_0x0404
            int r6 = r4.f7778x0
            int r12 = r2.size()
            r14 = 0
        L_0x03bd:
            if (r14 >= r12) goto L_0x03d7
            java.lang.Object r19 = r2.get(r14)
            r21 = r3
            r3 = r19
            A.r r3 = (A.r) r3
            r19 = r9
            int r9 = r3.f48b
            if (r6 != r9) goto L_0x03d0
            goto L_0x03dc
        L_0x03d0:
            int r14 = r14 + 1
            r9 = r19
            r3 = r21
            goto L_0x03bd
        L_0x03d7:
            r21 = r3
            r19 = r9
            r3 = 0
        L_0x03dc:
            int r4 = r4.f7780y0
            int r6 = r2.size()
            r9 = 0
        L_0x03e3:
            if (r9 >= r6) goto L_0x03f3
            java.lang.Object r12 = r2.get(r9)
            A.r r12 = (A.r) r12
            int r14 = r12.f48b
            if (r4 != r14) goto L_0x03f0
            goto L_0x03f4
        L_0x03f0:
            int r9 = r9 + 1
            goto L_0x03e3
        L_0x03f3:
            r12 = 0
        L_0x03f4:
            if (r3 == 0) goto L_0x0408
            if (r12 == 0) goto L_0x0408
            r6 = 0
            r3.moveTo(r6, r12)
            r4 = 2
            r12.setOrientation(r4)
            r2.remove(r3)
            goto L_0x0408
        L_0x0404:
            r21 = r3
            r19 = r9
        L_0x0408:
            int r3 = r21 + 1
            r9 = r19
            goto L_0x03a0
        L_0x040d:
            int r3 = r2.size()
            r12 = 1
            if (r3 > r12) goto L_0x0416
            goto L_0x0490
        L_0x0416:
            z.f[] r3 = r1.f7728W
            r17 = 0
            r3 = r3[r17]
            if (r3 != r10) goto L_0x0450
            java.util.Iterator r3 = r2.iterator()
            r4 = 0
            r6 = 0
        L_0x0424:
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto L_0x0443
            java.lang.Object r9 = r3.next()
            A.r r9 = (A.r) r9
            int r12 = r9.f50d
            r13 = 1
            if (r12 != r13) goto L_0x0436
            goto L_0x0424
        L_0x0436:
            r12 = 0
            r9.setAuthoritative(r12)
            int r13 = r9.a(r11, r12)
            if (r13 <= r4) goto L_0x0424
            r6 = r9
            r4 = r13
            goto L_0x0424
        L_0x0443:
            if (r6 == 0) goto L_0x0450
            r1.setHorizontalDimensionBehaviour(r8)
            r1.setWidth(r4)
            r12 = 1
            r6.setAuthoritative(r12)
            goto L_0x0452
        L_0x0450:
            r12 = 1
            r6 = 0
        L_0x0452:
            z.f[] r3 = r1.f7728W
            r3 = r3[r12]
            if (r3 != r10) goto L_0x048a
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
            r4 = 0
        L_0x045e:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L_0x047d
            java.lang.Object r9 = r2.next()
            A.r r9 = (A.r) r9
            int r12 = r9.f50d
            if (r12 != 0) goto L_0x046f
            goto L_0x045e
        L_0x046f:
            r12 = 0
            r9.setAuthoritative(r12)
            r12 = 1
            int r13 = r9.a(r11, r12)
            if (r13 <= r3) goto L_0x045e
            r4 = r9
            r3 = r13
            goto L_0x045e
        L_0x047d:
            r12 = 1
            if (r4 == 0) goto L_0x048a
            r1.setVerticalDimensionBehaviour(r8)
            r1.setHeight(r3)
            r4.setAuthoritative(r12)
            goto L_0x048b
        L_0x048a:
            r4 = 0
        L_0x048b:
            if (r6 != 0) goto L_0x0493
            if (r4 == 0) goto L_0x0490
            goto L_0x0493
        L_0x0490:
            r3 = r22
            goto L_0x04c6
        L_0x0493:
            if (r5 != r10) goto L_0x04a8
            int r2 = r1.k()
            if (r0 >= r2) goto L_0x04a4
            if (r0 <= 0) goto L_0x04a4
            r1.setWidth(r0)
            r12 = 1
            r1.f7796O0 = r12
            goto L_0x04a8
        L_0x04a4:
            int r0 = r1.k()
        L_0x04a8:
            if (r7 != r10) goto L_0x04c0
            int r2 = r1.f()
            r3 = r22
            if (r3 >= r2) goto L_0x04bb
            if (r3 <= 0) goto L_0x04bb
            r1.setHeight(r3)
            r12 = 1
            r1.f7797P0 = r12
            goto L_0x04c2
        L_0x04bb:
            int r4 = r1.f()
            goto L_0x04c3
        L_0x04c0:
            r3 = r22
        L_0x04c2:
            r4 = r3
        L_0x04c3:
            r2 = r0
            r0 = 1
            goto L_0x04c9
        L_0x04c6:
            r2 = r0
            r4 = r3
            r0 = 0
        L_0x04c9:
            r3 = 64
            boolean r6 = r1.B(r3)
            if (r6 != 0) goto L_0x04dc
            r6 = 128(0x80, float:1.794E-43)
            boolean r6 = r1.B(r6)
            if (r6 == 0) goto L_0x04da
            goto L_0x04dc
        L_0x04da:
            r6 = 0
            goto L_0x04dd
        L_0x04dc:
            r6 = 1
        L_0x04dd:
            r11.getClass()
            r12 = 0
            r11.h = r12
            int r9 = r1.f7795N0
            if (r9 == 0) goto L_0x04ed
            if (r6 == 0) goto L_0x04ed
            r13 = 1
            r11.h = r13
            goto L_0x04ee
        L_0x04ed:
            r13 = 1
        L_0x04ee:
            java.util.ArrayList r6 = r1.f7865z0
            z.f[] r9 = r1.f7728W
            r14 = r9[r12]
            if (r14 == r10) goto L_0x04fd
            r9 = r9[r13]
            if (r9 != r10) goto L_0x04fb
            goto L_0x04fd
        L_0x04fb:
            r9 = 0
            goto L_0x04fe
        L_0x04fd:
            r9 = 1
        L_0x04fe:
            r1.f7791J0 = r12
            r1.f7792K0 = r12
            r13 = r20
            r12 = 0
        L_0x0505:
            if (r12 >= r13) goto L_0x051b
            java.util.ArrayList r14 = r1.f7865z0
            java.lang.Object r14 = r14.get(r12)
            z.g r14 = (z.g) r14
            boolean r15 = r14 instanceof z.q
            if (r15 == 0) goto L_0x0518
            z.q r14 = (z.q) r14
            r14.layout()
        L_0x0518:
            int r12 = r12 + 1
            goto L_0x0505
        L_0x051b:
            boolean r12 = r1.B(r3)
            r14 = r0
            r0 = 0
            r15 = 1
        L_0x0522:
            if (r15 == 0) goto L_0x0779
            r18 = 1
            int r3 = r0 + 1
            r11.reset()     // Catch:{ Exception -> 0x060a }
            r20 = r8
            r8 = 0
            r1.f7791J0 = r8     // Catch:{ Exception -> 0x0546 }
            r1.f7792K0 = r8     // Catch:{ Exception -> 0x0546 }
            r1.createObjectVariables(r11)     // Catch:{ Exception -> 0x0546 }
            r0 = 0
        L_0x0536:
            if (r0 >= r13) goto L_0x054e
            java.util.ArrayList r8 = r1.f7865z0     // Catch:{ Exception -> 0x0546 }
            java.lang.Object r8 = r8.get(r0)     // Catch:{ Exception -> 0x0546 }
            z.g r8 = (z.g) r8     // Catch:{ Exception -> 0x0546 }
            r8.createObjectVariables(r11)     // Catch:{ Exception -> 0x0546 }
            int r0 = r0 + 1
            goto L_0x0536
        L_0x0546:
            r0 = move-exception
        L_0x0547:
            r22 = r9
            r23 = r14
            r14 = 0
            goto L_0x060f
        L_0x054e:
            r1.y(r11)     // Catch:{ Exception -> 0x0546 }
            java.lang.ref.WeakReference r0 = r1.f7798Q0     // Catch:{ Exception -> 0x0581 }
            if (r0 == 0) goto L_0x0587
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0581 }
            if (r0 == 0) goto L_0x0587
            java.lang.ref.WeakReference r0 = r1.f7798Q0     // Catch:{ Exception -> 0x0581 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0581 }
            z.e r0 = (z.C0821e) r0     // Catch:{ Exception -> 0x0581 }
            z.e r15 = r1.f7719M     // Catch:{ Exception -> 0x0581 }
            u.m r15 = r11.f(r15)     // Catch:{ Exception -> 0x0581 }
            u.f r8 = r1.f7788G0     // Catch:{ Exception -> 0x0581 }
            u.m r0 = r8.f(r0)     // Catch:{ Exception -> 0x0581 }
            r22 = r9
            r23 = r14
            r9 = 0
            r14 = 5
            r8.addGreaterThan(r0, r15, r9, r14)     // Catch:{ Exception -> 0x057c }
            r14 = 0
            r1.f7798Q0 = r14     // Catch:{ Exception -> 0x057c }
            goto L_0x058b
        L_0x057c:
            r0 = move-exception
        L_0x057d:
            r14 = 0
        L_0x057e:
            r15 = 1
            goto L_0x060f
        L_0x0581:
            r0 = move-exception
            r22 = r9
            r23 = r14
            goto L_0x057d
        L_0x0587:
            r22 = r9
            r23 = r14
        L_0x058b:
            java.lang.ref.WeakReference r0 = r1.f7800S0     // Catch:{ Exception -> 0x057c }
            if (r0 == 0) goto L_0x05b1
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x057c }
            if (r0 == 0) goto L_0x05b1
            java.lang.ref.WeakReference r0 = r1.f7800S0     // Catch:{ Exception -> 0x057c }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x057c }
            z.e r0 = (z.C0821e) r0     // Catch:{ Exception -> 0x057c }
            z.e r8 = r1.f7720O     // Catch:{ Exception -> 0x057c }
            u.m r8 = r11.f(r8)     // Catch:{ Exception -> 0x057c }
            u.f r9 = r1.f7788G0     // Catch:{ Exception -> 0x057c }
            u.m r0 = r9.f(r0)     // Catch:{ Exception -> 0x057c }
            r14 = 0
            r15 = 5
            r9.addGreaterThan(r8, r0, r14, r15)     // Catch:{ Exception -> 0x057c }
            r14 = 0
            r1.f7800S0 = r14     // Catch:{ Exception -> 0x057c }
        L_0x05b1:
            java.lang.ref.WeakReference r0 = r1.f7799R0     // Catch:{ Exception -> 0x057c }
            if (r0 == 0) goto L_0x05d7
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x057c }
            if (r0 == 0) goto L_0x05d7
            java.lang.ref.WeakReference r0 = r1.f7799R0     // Catch:{ Exception -> 0x057c }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x057c }
            z.e r0 = (z.C0821e) r0     // Catch:{ Exception -> 0x057c }
            z.e r8 = r1.f7718L     // Catch:{ Exception -> 0x057c }
            u.m r8 = r11.f(r8)     // Catch:{ Exception -> 0x057c }
            u.f r9 = r1.f7788G0     // Catch:{ Exception -> 0x057c }
            u.m r0 = r9.f(r0)     // Catch:{ Exception -> 0x057c }
            r14 = 0
            r15 = 5
            r9.addGreaterThan(r0, r8, r14, r15)     // Catch:{ Exception -> 0x057c }
            r14 = 0
            r1.f7799R0 = r14     // Catch:{ Exception -> 0x057c }
        L_0x05d7:
            java.lang.ref.WeakReference r0 = r1.f7801T0     // Catch:{ Exception -> 0x057c }
            if (r0 == 0) goto L_0x0604
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x057c }
            if (r0 == 0) goto L_0x0604
            java.lang.ref.WeakReference r0 = r1.f7801T0     // Catch:{ Exception -> 0x057c }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x057c }
            z.e r0 = (z.C0821e) r0     // Catch:{ Exception -> 0x057c }
            z.e r8 = r1.N     // Catch:{ Exception -> 0x057c }
            u.m r8 = r11.f(r8)     // Catch:{ Exception -> 0x057c }
            u.f r9 = r1.f7788G0     // Catch:{ Exception -> 0x0601 }
            u.m r0 = r9.f(r0)     // Catch:{ Exception -> 0x0601 }
            r14 = 0
            r15 = 5
            r9.addGreaterThan(r8, r0, r14, r15)     // Catch:{ Exception -> 0x0601 }
            r14 = 0
            r1.f7801T0 = r14     // Catch:{ Exception -> 0x05fe }
            goto L_0x0605
        L_0x05fe:
            r0 = move-exception
            goto L_0x057e
        L_0x0601:
            r0 = move-exception
            goto L_0x057d
        L_0x0604:
            r14 = 0
        L_0x0605:
            r11.minimize()     // Catch:{ Exception -> 0x05fe }
            r15 = 1
            goto L_0x0625
        L_0x060a:
            r0 = move-exception
            r20 = r8
            goto L_0x0547
        L_0x060f:
            r0.printStackTrace()
            java.io.PrintStream r8 = java.lang.System.out
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r14 = "EXCEPTION : "
            r9.<init>(r14)
            r9.append(r0)
            java.lang.String r0 = r9.toString()
            r8.println(r0)
        L_0x0625:
            boolean[] r0 = z.n.f7853a
            if (r15 == 0) goto L_0x0669
            r16 = 2
            r17 = 0
            r0[r16] = r17
            r8 = 64
            boolean r9 = r1.B(r8)
            r1.updateFromSolver(r11, r9)
            java.util.ArrayList r14 = r1.f7865z0
            int r14 = r14.size()
            r15 = 0
            r19 = 0
        L_0x0641:
            if (r15 >= r14) goto L_0x0666
            java.util.ArrayList r8 = r1.f7865z0
            java.lang.Object r8 = r8.get(r15)
            z.g r8 = (z.g) r8
            r8.updateFromSolver(r11, r9)
            r24 = r0
            int r0 = r8.f7747i
            r25 = r9
            r9 = -1
            if (r0 != r9) goto L_0x065b
            int r0 = r8.f7749j
            if (r0 == r9) goto L_0x065d
        L_0x065b:
            r19 = 1
        L_0x065d:
            int r15 = r15 + 1
            r0 = r24
            r9 = r25
            r8 = 64
            goto L_0x0641
        L_0x0666:
            r24 = r0
            goto L_0x0681
        L_0x0669:
            r24 = r0
            r1.updateFromSolver(r11, r12)
            r0 = 0
        L_0x066f:
            if (r0 >= r13) goto L_0x067f
            java.util.ArrayList r8 = r1.f7865z0
            java.lang.Object r8 = r8.get(r0)
            z.g r8 = (z.g) r8
            r8.updateFromSolver(r11, r12)
            int r0 = r0 + 1
            goto L_0x066f
        L_0x067f:
            r19 = 0
        L_0x0681:
            r0 = 8
            if (r22 == 0) goto L_0x06ed
            if (r3 >= r0) goto L_0x06ed
            r16 = 2
            boolean r8 = r24[r16]
            if (r8 == 0) goto L_0x06ef
            r8 = 0
            r9 = 0
            r14 = 0
        L_0x0690:
            if (r8 >= r13) goto L_0x06b6
            java.util.ArrayList r15 = r1.f7865z0
            java.lang.Object r15 = r15.get(r8)
            z.g r15 = (z.g) r15
            int r0 = r15.f7737c0
            int r25 = r15.k()
            int r0 = r25 + r0
            int r9 = java.lang.Math.max(r9, r0)
            int r0 = r15.f7739d0
            int r15 = r15.f()
            int r15 = r15 + r0
            int r14 = java.lang.Math.max(r14, r15)
            int r8 = r8 + 1
            r0 = 8
            goto L_0x0690
        L_0x06b6:
            int r0 = r1.f7746h0
            int r0 = java.lang.Math.max(r0, r9)
            int r8 = r1.f7748i0
            int r8 = java.lang.Math.max(r8, r14)
            if (r5 != r10) goto L_0x06d7
            int r9 = r1.k()
            if (r9 >= r0) goto L_0x06d7
            r1.setWidth(r0)
            z.f[] r0 = r1.f7728W
            r17 = 0
            r0[r17] = r10
            r19 = 1
            r23 = 1
        L_0x06d7:
            if (r7 != r10) goto L_0x06ef
            int r0 = r1.f()
            if (r0 >= r8) goto L_0x06ef
            r1.setHeight(r8)
            z.f[] r0 = r1.f7728W
            r18 = 1
            r0[r18] = r10
            r19 = 1
            r23 = 1
            goto L_0x06ef
        L_0x06ed:
            r16 = 2
        L_0x06ef:
            int r0 = r1.f7746h0
            int r8 = r1.k()
            int r0 = java.lang.Math.max(r0, r8)
            int r8 = r1.k()
            if (r0 <= r8) goto L_0x070c
            r1.setWidth(r0)
            z.f[] r0 = r1.f7728W
            r17 = 0
            r0[r17] = r20
            r19 = 1
            r23 = 1
        L_0x070c:
            int r0 = r1.f7748i0
            int r8 = r1.f()
            int r0 = java.lang.Math.max(r0, r8)
            int r8 = r1.f()
            if (r0 <= r8) goto L_0x0729
            r1.setHeight(r0)
            z.f[] r0 = r1.f7728W
            r8 = 1
            r0[r8] = r20
            r19 = 1
            r23 = 1
            goto L_0x072a
        L_0x0729:
            r8 = 1
        L_0x072a:
            if (r23 != 0) goto L_0x0766
            z.f[] r0 = r1.f7728W
            r17 = 0
            r0 = r0[r17]
            if (r0 != r10) goto L_0x0749
            if (r2 <= 0) goto L_0x0749
            int r0 = r1.k()
            if (r0 <= r2) goto L_0x0749
            r1.f7796O0 = r8
            z.f[] r0 = r1.f7728W
            r0[r17] = r20
            r1.setWidth(r2)
            r19 = 1
            r23 = 1
        L_0x0749:
            z.f[] r0 = r1.f7728W
            r0 = r0[r8]
            if (r0 != r10) goto L_0x0766
            if (r4 <= 0) goto L_0x0766
            int r0 = r1.f()
            if (r0 <= r4) goto L_0x0766
            r1.f7797P0 = r8
            z.f[] r0 = r1.f7728W
            r0[r8] = r20
            r1.setHeight(r4)
            r0 = 8
            r14 = 1
            r19 = 1
            goto L_0x076a
        L_0x0766:
            r14 = r23
            r0 = 8
        L_0x076a:
            if (r3 <= r0) goto L_0x076e
            r15 = 0
            goto L_0x0770
        L_0x076e:
            r15 = r19
        L_0x0770:
            r0 = r3
            r8 = r20
            r9 = r22
            r3 = 64
            goto L_0x0522
        L_0x0779:
            r23 = r14
            r1.f7865z0 = r6
            if (r23 == 0) goto L_0x0789
            z.f[] r0 = r1.f7728W
            r17 = 0
            r0[r17] = r5
            r18 = 1
            r0[r18] = r7
        L_0x0789:
            u.d r0 = r11.f6958m
            r1.resetSolverVariables(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.h.layout():void");
    }

    public void reset() {
        this.f7788G0.reset();
        this.f7789H0 = 0;
        this.f7790I0 = 0;
        super.reset();
    }

    public void setMeasurer(c cVar) {
        this.f7785D0 = cVar;
        this.f7783B0.setMeasurer(cVar);
    }

    public void setOptimizationLevel(int i2) {
        this.f7795N0 = i2;
        u.f.f6945q = B(512);
    }

    public void setPadding(int i2, int i3, int i4, int i5) {
        this.f7789H0 = i2;
        this.f7790I0 = i3;
    }

    public void setPass(int i2) {
        this.f7784C0 = i2;
    }

    public void setRtl(boolean z2) {
        this.f7786E0 = z2;
    }

    public void updateFromRuns(boolean z2, boolean z3) {
        super.updateFromRuns(z2, z3);
        int size = this.f7865z0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((g) this.f7865z0.get(i2)).updateFromRuns(z2, z3);
        }
    }

    public void updateHierarchy() {
        this.f7782A0.updateHierarchy(this);
    }

    public final void x(g gVar, int i2) {
        if (i2 == 0) {
            int i3 = this.f7791J0 + 1;
            C0819c[] cVarArr = this.f7794M0;
            if (i3 >= cVarArr.length) {
                this.f7794M0 = (C0819c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
            }
            this.f7794M0[this.f7791J0] = new C0819c(gVar, 0, this.f7786E0);
            this.f7791J0++;
        } else if (i2 == 1) {
            int i4 = this.f7792K0 + 1;
            C0819c[] cVarArr2 = this.f7793L0;
            if (i4 >= cVarArr2.length) {
                this.f7793L0 = (C0819c[]) Arrays.copyOf(cVarArr2, cVarArr2.length * 2);
            }
            this.f7793L0[this.f7792K0] = new C0819c(gVar, 1, this.f7786E0);
            this.f7792K0++;
        }
    }

    public final void y(u.f fVar) {
        u.f fVar2;
        h hVar;
        int i2;
        boolean B2 = B(64);
        addToSolver(fVar, B2);
        int size = this.f7865z0.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = (g) this.f7865z0.get(i3);
            boolean[] zArr = gVar.f7727V;
            zArr[0] = false;
            zArr[1] = false;
            if (gVar instanceof C0817a) {
                z2 = true;
            }
        }
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                g gVar2 = (g) this.f7865z0.get(i4);
                if (gVar2 instanceof C0817a) {
                    C0817a aVar = (C0817a) gVar2;
                    for (int i5 = 0; i5 < aVar.f7851A0; i5++) {
                        g gVar3 = aVar.f7852z0[i5];
                        if (aVar.f7667C0 || gVar3.b()) {
                            int i6 = aVar.f7666B0;
                            if (i6 == 0 || i6 == 1) {
                                gVar3.f7727V[0] = true;
                            } else if (i6 == 2 || i6 == 3) {
                                gVar3.f7727V[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f7802U0;
        hashSet.clear();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar4 = (g) this.f7865z0.get(i7);
            gVar4.getClass();
            boolean z3 = gVar4 instanceof p;
            if (z3 || (gVar4 instanceof k)) {
                if (z3) {
                    hashSet.add(gVar4);
                } else {
                    gVar4.addToSolver(fVar, B2);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p pVar = (p) ((g) it.next());
                int i8 = 0;
                while (true) {
                    if (i8 < pVar.f7851A0) {
                        if (hashSet.contains(pVar.f7852z0[i8])) {
                            pVar.addToSolver(fVar, B2);
                            hashSet.remove(pVar);
                            break;
                        }
                        i8++;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((g) it2.next()).addToSolver(fVar, B2);
                }
                hashSet.clear();
            }
        }
        boolean z4 = u.f.f6945q;
        C0822f fVar3 = C0822f.f7703b;
        if (z4) {
            HashSet hashSet2 = new HashSet();
            for (int i9 = 0; i9 < size; i9++) {
                g gVar5 = (g) this.f7865z0.get(i9);
                gVar5.getClass();
                if (!(gVar5 instanceof p) && !(gVar5 instanceof k)) {
                    hashSet2.add(gVar5);
                }
            }
            if (this.f7728W[0] == fVar3) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            hVar = this;
            fVar2 = fVar;
            hVar.addChildrenToSolverByDependency(this, fVar2, hashSet2, i2, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                g gVar6 = (g) it3.next();
                n.a(this, fVar2, gVar6);
                gVar6.addToSolver(fVar2, B2);
            }
        } else {
            hVar = this;
            fVar2 = fVar;
            for (int i10 = 0; i10 < size; i10++) {
                g gVar7 = (g) hVar.f7865z0.get(i10);
                if (gVar7 instanceof h) {
                    C0822f[] fVarArr = gVar7.f7728W;
                    C0822f fVar4 = fVarArr[0];
                    C0822f fVar5 = fVarArr[1];
                    C0822f fVar6 = C0822f.f7702a;
                    if (fVar4 == fVar3) {
                        gVar7.setHorizontalDimensionBehaviour(fVar6);
                    }
                    if (fVar5 == fVar3) {
                        gVar7.setVerticalDimensionBehaviour(fVar6);
                    }
                    gVar7.addToSolver(fVar2, B2);
                    if (fVar4 == fVar3) {
                        gVar7.setHorizontalDimensionBehaviour(fVar4);
                    }
                    if (fVar5 == fVar3) {
                        gVar7.setVerticalDimensionBehaviour(fVar5);
                    }
                } else {
                    n.a(this, fVar2, gVar7);
                    if (!(gVar7 instanceof p) && !(gVar7 instanceof k)) {
                        gVar7.addToSolver(fVar2, B2);
                    }
                }
            }
        }
        if (hVar.f7791J0 > 0) {
            C0818b.applyChainConstraints(this, fVar2, (ArrayList<g>) null, 0);
        }
        if (hVar.f7792K0 > 0) {
            C0818b.applyChainConstraints(this, fVar2, (ArrayList<g>) null, 1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0115 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean z(int r17, boolean r18) {
        /*
            r16 = this;
            r0 = r17
            r1 = r16
            A.f r2 = r1.f7783B0
            z.h r3 = r2.f14a
            r4 = 0
            z.f r5 = r3.e(r4)
            r6 = 1
            z.f r7 = r3.e(r6)
            int r8 = r3.l()
            int r9 = r3.m()
            java.util.ArrayList r10 = r2.f18e
            z.f r11 = z.C0822f.f7702a
            if (r18 == 0) goto L_0x0079
            z.f r12 = z.C0822f.f7703b
            if (r5 == r12) goto L_0x0026
            if (r7 != r12) goto L_0x0079
        L_0x0026:
            java.util.Iterator r13 = r10.iterator()
        L_0x002a:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0042
            java.lang.Object r14 = r13.next()
            A.s r14 = (A.s) r14
            int r15 = r14.f58f
            if (r15 != r0) goto L_0x002a
            boolean r14 = r14.i()
            if (r14 != 0) goto L_0x002a
            r13 = 0
            goto L_0x0044
        L_0x0042:
            r13 = r18
        L_0x0044:
            if (r0 != 0) goto L_0x0060
            if (r13 == 0) goto L_0x0079
            if (r5 != r12) goto L_0x0079
            r3.setHorizontalDimensionBehaviour(r11)
            int r12 = r2.c(r3, r4)
            r3.setWidth(r12)
            A.n r12 = r3.f7738d
            A.i r12 = r12.f57e
            int r13 = r3.k()
            r12.resolve(r13)
            goto L_0x0079
        L_0x0060:
            if (r13 == 0) goto L_0x0079
            if (r7 != r12) goto L_0x0079
            r3.setVerticalDimensionBehaviour(r11)
            int r12 = r2.c(r3, r6)
            r3.setHeight(r12)
            A.p r12 = r3.f7740e
            A.i r12 = r12.f57e
            int r13 = r3.f()
            r12.resolve(r13)
        L_0x0079:
            z.f r12 = z.C0822f.f7705d
            if (r0 != 0) goto L_0x009b
            z.f[] r9 = r3.f7728W
            r9 = r9[r4]
            if (r9 == r11) goto L_0x0085
            if (r9 != r12) goto L_0x00a4
        L_0x0085:
            int r9 = r3.k()
            int r9 = r9 + r8
            A.n r11 = r3.f7738d
            A.h r11 = r11.f60i
            r11.resolve(r9)
            A.n r11 = r3.f7738d
            A.i r11 = r11.f57e
            int r9 = r9 - r8
            r11.resolve(r9)
        L_0x0099:
            r8 = 1
            goto L_0x00bb
        L_0x009b:
            z.f[] r8 = r3.f7728W
            r8 = r8[r6]
            if (r8 == r11) goto L_0x00a6
            if (r8 != r12) goto L_0x00a4
            goto L_0x00a6
        L_0x00a4:
            r8 = 0
            goto L_0x00bb
        L_0x00a6:
            int r8 = r3.f()
            int r8 = r8 + r9
            A.p r11 = r3.f7740e
            A.h r11 = r11.f60i
            r11.resolve(r8)
            A.p r11 = r3.f7740e
            A.i r11 = r11.f57e
            int r8 = r8 - r9
            r11.resolve(r8)
            goto L_0x0099
        L_0x00bb:
            r2.measureWidgets()
            java.util.Iterator r2 = r10.iterator()
        L_0x00c2:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L_0x00e0
            java.lang.Object r9 = r2.next()
            A.s r9 = (A.s) r9
            int r11 = r9.f58f
            if (r11 == r0) goto L_0x00d3
            goto L_0x00c2
        L_0x00d3:
            z.g r11 = r9.f54b
            if (r11 != r3) goto L_0x00dc
            boolean r11 = r9.f59g
            if (r11 != 0) goto L_0x00dc
            goto L_0x00c2
        L_0x00dc:
            r9.applyToWidget()
            goto L_0x00c2
        L_0x00e0:
            java.util.Iterator r2 = r10.iterator()
        L_0x00e4:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L_0x0115
            java.lang.Object r9 = r2.next()
            A.s r9 = (A.s) r9
            int r10 = r9.f58f
            if (r10 == r0) goto L_0x00f5
            goto L_0x00e4
        L_0x00f5:
            if (r8 != 0) goto L_0x00fc
            z.g r10 = r9.f54b
            if (r10 != r3) goto L_0x00fc
            goto L_0x00e4
        L_0x00fc:
            A.h r10 = r9.h
            boolean r10 = r10.f29j
            if (r10 != 0) goto L_0x0103
            goto L_0x0116
        L_0x0103:
            A.h r10 = r9.f60i
            boolean r10 = r10.f29j
            if (r10 != 0) goto L_0x010a
            goto L_0x0116
        L_0x010a:
            boolean r10 = r9 instanceof A.d
            if (r10 != 0) goto L_0x00e4
            A.i r9 = r9.f57e
            boolean r9 = r9.f29j
            if (r9 != 0) goto L_0x00e4
            goto L_0x0116
        L_0x0115:
            r4 = 1
        L_0x0116:
            r3.setHorizontalDimensionBehaviour(r5)
            r3.setVerticalDimensionBehaviour(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: z.h.z(int, boolean):boolean");
    }

    public h(int i2, int i3, int i4, int i5) {
        super(i2, i3, i4, i5);
    }

    public h(int i2, int i3) {
        super(i2, i3);
    }

    public h(String str, int i2, int i3) {
        super(i2, i3);
        setDebugName(str);
    }
}
