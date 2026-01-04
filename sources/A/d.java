package A;

import java.util.ArrayList;
import java.util.Iterator;
import z.C0821e;
import z.g;
import z.h;

public class d extends s {

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f12k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public int f13l;

    public d(g gVar, int i2) {
        super(gVar);
        g gVar2;
        Object obj;
        int i3;
        Object obj2;
        this.f58f = i2;
        g gVar3 = this.f54b;
        g h = gVar3.h(i2);
        while (true) {
            g gVar4 = h;
            gVar2 = gVar3;
            gVar3 = gVar4;
            if (gVar3 == null) {
                break;
            }
            h = gVar3.h(this.f58f);
        }
        this.f54b = gVar2;
        int i4 = this.f58f;
        if (i4 == 0) {
            obj = gVar2.f7738d;
        } else if (i4 == 1) {
            obj = gVar2.f7740e;
        } else {
            obj = null;
        }
        ArrayList arrayList = this.f12k;
        arrayList.add(obj);
        g g2 = gVar2.g(this.f58f);
        while (g2 != null) {
            int i5 = this.f58f;
            if (i5 == 0) {
                obj2 = g2.f7738d;
            } else if (i5 == 1) {
                obj2 = g2.f7740e;
            } else {
                obj2 = null;
            }
            arrayList.add(obj2);
            g2 = g2.g(this.f58f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            int i6 = this.f58f;
            if (i6 == 0) {
                sVar.f54b.f7734b = this;
            } else if (i6 == 1) {
                sVar.f54b.f7736c = this;
            }
        }
        if (this.f58f == 0 && ((h) this.f54b.f7729X).f7786E0 && arrayList.size() > 1) {
            this.f54b = ((s) arrayList.get(arrayList.size() - 1)).f54b;
        }
        if (this.f58f == 0) {
            i3 = this.f54b.f7764q0;
        } else {
            i3 = this.f54b.f7766r0;
        }
        this.f13l = i3;
    }

    public void applyToWidget() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f12k;
            if (i2 < arrayList.size()) {
                ((s) arrayList.get(i2)).applyToWidget();
                i2++;
            } else {
                return;
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.f12k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((s) it.next()).c();
        }
        int size = arrayList.size();
        if (size >= 1) {
            g gVar = ((s) arrayList.get(0)).f54b;
            g gVar2 = ((s) arrayList.get(size - 1)).f54b;
            int i2 = this.f58f;
            h hVar = this.f60i;
            h hVar2 = this.h;
            if (i2 == 0) {
                C0821e eVar = gVar.f7718L;
                C0821e eVar2 = gVar2.N;
                h g2 = s.g(eVar, 0);
                int d3 = eVar.d();
                g k2 = k();
                if (k2 != null) {
                    d3 = k2.f7718L.d();
                }
                if (g2 != null) {
                    s.a(hVar2, g2, d3);
                }
                h g3 = s.g(eVar2, 0);
                int d4 = eVar2.d();
                g l2 = l();
                if (l2 != null) {
                    d4 = l2.N.d();
                }
                if (g3 != null) {
                    s.a(hVar, g3, -d4);
                }
            } else {
                C0821e eVar3 = gVar.f7719M;
                C0821e eVar4 = gVar2.f7720O;
                h g4 = s.g(eVar3, 1);
                int d5 = eVar3.d();
                g k3 = k();
                if (k3 != null) {
                    d5 = k3.f7719M.d();
                }
                if (g4 != null) {
                    s.a(hVar2, g4, d5);
                }
                h g5 = s.g(eVar4, 1);
                int d6 = eVar4.d();
                g l3 = l();
                if (l3 != null) {
                    d6 = l3.f7720O.d();
                }
                if (g5 != null) {
                    s.a(hVar, g5, -d6);
                }
            }
            hVar2.f21a = this;
            hVar.f21a = this;
        }
    }

    public final void d() {
        this.f55c = null;
        Iterator it = this.f12k.iterator();
        while (it.hasNext()) {
            ((s) it.next()).d();
        }
    }

    public final long h() {
        ArrayList arrayList = this.f12k;
        int size = arrayList.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = (s) arrayList.get(i2);
            j2 = ((long) sVar.f60i.f26f) + sVar.h() + j2 + ((long) sVar.h.f26f);
        }
        return j2;
    }

    public final boolean i() {
        ArrayList arrayList = this.f12k;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((s) arrayList.get(i2)).i()) {
                return false;
            }
        }
        return true;
    }

    public final g k() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f12k;
            if (i2 >= arrayList.size()) {
                return null;
            }
            g gVar = ((s) arrayList.get(i2)).f54b;
            if (gVar.f7756m0 != 8) {
                return gVar;
            }
            i2++;
        }
    }

    public final g l() {
        ArrayList arrayList = this.f12k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g gVar = ((s) arrayList.get(size)).f54b;
            if (gVar.f7756m0 != 8) {
                return gVar;
            }
        }
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.f58f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        Iterator it = this.f12k.iterator();
        while (it.hasNext()) {
            sb.append("<");
            sb.append((s) it.next());
            sb.append("> ");
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00e4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void update(A.e r30) {
        /*
            r29 = this;
            r0 = r29
            A.h r1 = r0.h
            boolean r2 = r1.f29j
            if (r2 == 0) goto L_0x03c1
            A.h r2 = r0.f60i
            boolean r3 = r2.f29j
            if (r3 != 0) goto L_0x0010
            goto L_0x03c1
        L_0x0010:
            z.g r3 = r0.f54b
            z.g r3 = r3.f7729X
            boolean r4 = r3 instanceof z.h
            if (r4 == 0) goto L_0x001d
            z.h r3 = (z.h) r3
            boolean r3 = r3.f7786E0
            goto L_0x001e
        L_0x001d:
            r3 = 0
        L_0x001e:
            int r4 = r2.f27g
            int r6 = r1.f27g
            int r4 = r4 - r6
            java.util.ArrayList r6 = r0.f12k
            int r7 = r6.size()
            r8 = 0
        L_0x002a:
            r9 = -1
            r10 = 8
            if (r8 >= r7) goto L_0x003e
            java.lang.Object r11 = r6.get(r8)
            A.s r11 = (A.s) r11
            z.g r11 = r11.f54b
            int r11 = r11.f7756m0
            if (r11 != r10) goto L_0x003f
            int r8 = r8 + 1
            goto L_0x002a
        L_0x003e:
            r8 = -1
        L_0x003f:
            int r11 = r7 + -1
            r12 = r11
        L_0x0042:
            if (r12 < 0) goto L_0x0054
            java.lang.Object r13 = r6.get(r12)
            A.s r13 = (A.s) r13
            z.g r13 = r13.f54b
            int r13 = r13.f7756m0
            if (r13 != r10) goto L_0x0053
            int r12 = r12 + -1
            goto L_0x0042
        L_0x0053:
            r9 = r12
        L_0x0054:
            r12 = 0
        L_0x0055:
            z.f r13 = z.C0822f.f7704c
            r30 = 0
            r15 = 2
            if (r12 >= r15) goto L_0x0110
            r5 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
        L_0x0064:
            if (r5 >= r7) goto L_0x00fa
            java.lang.Object r21 = r6.get(r5)
            r14 = r21
            A.s r14 = (A.s) r14
            z.g r10 = r14.f54b
            r23 = r3
            int r3 = r10.f7756m0
            r24 = r12
            r12 = 8
            if (r3 != r12) goto L_0x007c
            goto L_0x00f0
        L_0x007c:
            int r19 = r19 + 1
            if (r5 <= 0) goto L_0x0087
            if (r5 < r8) goto L_0x0087
            A.h r3 = r14.h
            int r3 = r3.f26f
            int r15 = r15 + r3
        L_0x0087:
            A.i r3 = r14.f57e
            int r12 = r3.f27g
            r25 = r12
            z.f r12 = r14.f56d
            if (r12 == r13) goto L_0x0093
            r12 = 1
            goto L_0x0094
        L_0x0093:
            r12 = 0
        L_0x0094:
            if (r12 == 0) goto L_0x00b6
            int r3 = r0.f58f
            r26 = r12
            if (r3 != 0) goto L_0x00a6
            A.n r12 = r10.f7738d
            A.i r12 = r12.f57e
            boolean r12 = r12.f29j
            if (r12 != 0) goto L_0x00a6
            goto L_0x03c1
        L_0x00a6:
            r12 = 1
            if (r3 != r12) goto L_0x00b3
            A.p r3 = r10.f7740e
            A.i r3 = r3.f57e
            boolean r3 = r3.f29j
            if (r3 != 0) goto L_0x00b3
            goto L_0x03c1
        L_0x00b3:
            r27 = r15
            goto L_0x00cf
        L_0x00b6:
            r26 = r12
            r27 = r15
            r12 = 1
            int r15 = r14.f53a
            if (r15 != r12) goto L_0x00c8
            if (r24 != 0) goto L_0x00c8
            int r12 = r3.f32m
            int r18 = r18 + 1
        L_0x00c5:
            r26 = 1
            goto L_0x00d1
        L_0x00c8:
            boolean r3 = r3.f29j
            if (r3 == 0) goto L_0x00cf
            r12 = r25
            goto L_0x00c5
        L_0x00cf:
            r12 = r25
        L_0x00d1:
            if (r26 != 0) goto L_0x00e4
            int r18 = r18 + 1
            float[] r3 = r10.f7768s0
            int r10 = r0.f58f
            r3 = r3[r10]
            int r10 = (r3 > r30 ? 1 : (r3 == r30 ? 0 : -1))
            if (r10 < 0) goto L_0x00e1
            float r20 = r20 + r3
        L_0x00e1:
            r15 = r27
            goto L_0x00e6
        L_0x00e4:
            int r15 = r27 + r12
        L_0x00e6:
            if (r5 >= r11) goto L_0x00f0
            if (r5 >= r9) goto L_0x00f0
            A.h r3 = r14.f60i
            int r3 = r3.f26f
            int r3 = -r3
            int r15 = r15 + r3
        L_0x00f0:
            int r5 = r5 + 1
            r3 = r23
            r12 = r24
            r10 = 8
            goto L_0x0064
        L_0x00fa:
            r23 = r3
            r24 = r12
            if (r15 < r4) goto L_0x010b
            if (r18 != 0) goto L_0x0103
            goto L_0x010b
        L_0x0103:
            int r12 = r24 + 1
            r3 = r23
            r10 = 8
            goto L_0x0055
        L_0x010b:
            r3 = r18
            r5 = r19
            goto L_0x0117
        L_0x0110:
            r23 = r3
            r3 = 0
            r5 = 0
            r15 = 0
            r20 = 0
        L_0x0117:
            int r1 = r1.f27g
            if (r23 == 0) goto L_0x011d
            int r1 = r2.f27g
        L_0x011d:
            r2 = 1056964608(0x3f000000, float:0.5)
            if (r15 <= r4) goto L_0x0134
            r10 = 1073741824(0x40000000, float:2.0)
            if (r23 == 0) goto L_0x012d
            int r12 = r15 - r4
            float r12 = (float) r12
            float r12 = r12 / r10
            float r12 = r12 + r2
            int r10 = (int) r12
            int r1 = r1 + r10
            goto L_0x0134
        L_0x012d:
            int r12 = r15 - r4
            float r12 = (float) r12
            float r12 = r12 / r10
            float r12 = r12 + r2
            int r10 = (int) r12
            int r1 = r1 - r10
        L_0x0134:
            if (r3 <= 0) goto L_0x0205
            int r10 = r4 - r15
            float r10 = (float) r10
            float r12 = (float) r3
            float r12 = r10 / r12
            float r12 = r12 + r2
            int r12 = (int) r12
            r14 = 0
            r18 = 0
        L_0x0141:
            if (r14 >= r7) goto L_0x01be
            java.lang.Object r19 = r6.get(r14)
            r24 = 1056964608(0x3f000000, float:0.5)
            r2 = r19
            A.s r2 = (A.s) r2
            r19 = r1
            z.g r1 = r2.f54b
            r25 = r3
            int r3 = r1.f7756m0
            r26 = r10
            r10 = 8
            if (r3 != r10) goto L_0x0160
        L_0x015b:
            r27 = r12
            r28 = r14
            goto L_0x01b1
        L_0x0160:
            z.f r3 = r2.f56d
            if (r3 != r13) goto L_0x015b
            A.i r3 = r2.f57e
            boolean r10 = r3.f29j
            if (r10 != 0) goto L_0x015b
            int r10 = (r20 > r30 ? 1 : (r20 == r30 ? 0 : -1))
            if (r10 <= 0) goto L_0x0180
            float[] r10 = r1.f7768s0
            r27 = r10
            int r10 = r0.f58f
            r10 = r27[r10]
            float r10 = r10 * r26
            float r10 = r10 / r20
            float r10 = r10 + r24
            int r10 = (int) r10
            r27 = r12
            goto L_0x0183
        L_0x0180:
            r10 = r12
            r27 = r10
        L_0x0183:
            int r12 = r0.f58f
            if (r12 != 0) goto L_0x018c
            int r12 = r1.f7777x
            int r1 = r1.f7775w
            goto L_0x0190
        L_0x018c:
            int r12 = r1.f7707A
            int r1 = r1.f7781z
        L_0x0190:
            int r2 = r2.f53a
            r28 = r14
            r14 = 1
            if (r2 != r14) goto L_0x019e
            int r2 = r3.f32m
            int r2 = java.lang.Math.min(r10, r2)
            goto L_0x019f
        L_0x019e:
            r2 = r10
        L_0x019f:
            int r1 = java.lang.Math.max(r1, r2)
            if (r12 <= 0) goto L_0x01a9
            int r1 = java.lang.Math.min(r12, r1)
        L_0x01a9:
            if (r1 == r10) goto L_0x01ae
            int r18 = r18 + 1
            r10 = r1
        L_0x01ae:
            r3.resolve(r10)
        L_0x01b1:
            int r14 = r28 + 1
            r1 = r19
            r3 = r25
            r10 = r26
            r12 = r27
            r2 = 1056964608(0x3f000000, float:0.5)
            goto L_0x0141
        L_0x01be:
            r19 = r1
            r25 = r3
            r24 = 1056964608(0x3f000000, float:0.5)
            if (r18 <= 0) goto L_0x01f6
            int r3 = r25 - r18
            r1 = 0
            r15 = 0
        L_0x01ca:
            if (r1 >= r7) goto L_0x01f8
            java.lang.Object r2 = r6.get(r1)
            A.s r2 = (A.s) r2
            z.g r10 = r2.f54b
            int r10 = r10.f7756m0
            r12 = 8
            if (r10 != r12) goto L_0x01db
            goto L_0x01f3
        L_0x01db:
            if (r1 <= 0) goto L_0x01e4
            if (r1 < r8) goto L_0x01e4
            A.h r10 = r2.h
            int r10 = r10.f26f
            int r15 = r15 + r10
        L_0x01e4:
            A.i r10 = r2.f57e
            int r10 = r10.f27g
            int r15 = r15 + r10
            if (r1 >= r11) goto L_0x01f3
            if (r1 >= r9) goto L_0x01f3
            A.h r2 = r2.f60i
            int r2 = r2.f26f
            int r2 = -r2
            int r15 = r15 + r2
        L_0x01f3:
            int r1 = r1 + 1
            goto L_0x01ca
        L_0x01f6:
            r3 = r25
        L_0x01f8:
            int r1 = r0.f13l
            r2 = 2
            if (r1 != r2) goto L_0x0203
            if (r18 != 0) goto L_0x0203
            r1 = 0
            r0.f13l = r1
            goto L_0x020d
        L_0x0203:
            r1 = 0
            goto L_0x020d
        L_0x0205:
            r19 = r1
            r25 = r3
            r1 = 0
            r2 = 2
            r24 = 1056964608(0x3f000000, float:0.5)
        L_0x020d:
            if (r15 <= r4) goto L_0x0211
            r0.f13l = r2
        L_0x0211:
            if (r5 <= 0) goto L_0x0219
            if (r3 != 0) goto L_0x0219
            if (r8 != r9) goto L_0x0219
            r0.f13l = r2
        L_0x0219:
            int r2 = r0.f13l
            r14 = 1
            if (r2 != r14) goto L_0x02ad
            if (r5 <= r14) goto L_0x0224
            int r4 = r4 - r15
            int r5 = r5 - r14
            int r4 = r4 / r5
            goto L_0x022d
        L_0x0224:
            if (r5 != r14) goto L_0x022c
            int r4 = r4 - r15
            r17 = 2
            int r4 = r4 / 2
            goto L_0x022d
        L_0x022c:
            r4 = 0
        L_0x022d:
            if (r3 <= 0) goto L_0x0230
            r4 = 0
        L_0x0230:
            r1 = r19
            r5 = 0
        L_0x0233:
            if (r5 >= r7) goto L_0x03c1
            if (r23 == 0) goto L_0x023c
            int r2 = r5 + 1
            int r2 = r7 - r2
            goto L_0x023d
        L_0x023c:
            r2 = r5
        L_0x023d:
            java.lang.Object r2 = r6.get(r2)
            A.s r2 = (A.s) r2
            z.g r3 = r2.f54b
            int r3 = r3.f7756m0
            A.h r10 = r2.f60i
            A.h r12 = r2.h
            r14 = 8
            if (r3 != r14) goto L_0x0256
            r12.resolve(r1)
            r10.resolve(r1)
            goto L_0x02aa
        L_0x0256:
            if (r5 <= 0) goto L_0x025d
            if (r23 == 0) goto L_0x025c
            int r1 = r1 - r4
            goto L_0x025d
        L_0x025c:
            int r1 = r1 + r4
        L_0x025d:
            if (r5 <= 0) goto L_0x026a
            if (r5 < r8) goto L_0x026a
            if (r23 == 0) goto L_0x0267
            int r3 = r12.f26f
            int r1 = r1 - r3
            goto L_0x026a
        L_0x0267:
            int r3 = r12.f26f
            int r1 = r1 + r3
        L_0x026a:
            if (r23 == 0) goto L_0x0270
            r10.resolve(r1)
            goto L_0x0273
        L_0x0270:
            r12.resolve(r1)
        L_0x0273:
            A.i r3 = r2.f57e
            int r14 = r3.f27g
            z.f r15 = r2.f56d
            if (r15 != r13) goto L_0x0285
            int r15 = r2.f53a
            r16 = r1
            r1 = 1
            if (r15 != r1) goto L_0x0287
            int r14 = r3.f32m
            goto L_0x0287
        L_0x0285:
            r16 = r1
        L_0x0287:
            if (r23 == 0) goto L_0x028c
            int r1 = r16 - r14
            goto L_0x028e
        L_0x028c:
            int r1 = r16 + r14
        L_0x028e:
            if (r23 == 0) goto L_0x0295
            r12.resolve(r1)
        L_0x0293:
            r14 = 1
            goto L_0x0299
        L_0x0295:
            r10.resolve(r1)
            goto L_0x0293
        L_0x0299:
            r2.f59g = r14
            if (r5 >= r11) goto L_0x02aa
            if (r5 >= r9) goto L_0x02aa
            if (r23 == 0) goto L_0x02a6
            int r2 = r10.f26f
            int r2 = -r2
            int r1 = r1 - r2
            goto L_0x02aa
        L_0x02a6:
            int r2 = r10.f26f
            int r2 = -r2
            int r1 = r1 + r2
        L_0x02aa:
            int r5 = r5 + 1
            goto L_0x0233
        L_0x02ad:
            if (r2 != 0) goto L_0x032c
            int r4 = r4 - r15
            r22 = 1
            int r5 = r5 + 1
            int r4 = r4 / r5
            if (r3 <= 0) goto L_0x02b8
            r4 = 0
        L_0x02b8:
            r1 = r19
            r5 = 0
        L_0x02bb:
            if (r5 >= r7) goto L_0x03c1
            if (r23 == 0) goto L_0x02c4
            int r2 = r5 + 1
            int r2 = r7 - r2
            goto L_0x02c5
        L_0x02c4:
            r2 = r5
        L_0x02c5:
            java.lang.Object r2 = r6.get(r2)
            A.s r2 = (A.s) r2
            z.g r3 = r2.f54b
            int r3 = r3.f7756m0
            A.h r10 = r2.f60i
            A.h r12 = r2.h
            r14 = 8
            if (r3 != r14) goto L_0x02de
            r12.resolve(r1)
            r10.resolve(r1)
            goto L_0x0329
        L_0x02de:
            if (r23 == 0) goto L_0x02e2
            int r1 = r1 - r4
            goto L_0x02e3
        L_0x02e2:
            int r1 = r1 + r4
        L_0x02e3:
            if (r5 <= 0) goto L_0x02f0
            if (r5 < r8) goto L_0x02f0
            if (r23 == 0) goto L_0x02ed
            int r3 = r12.f26f
            int r1 = r1 - r3
            goto L_0x02f0
        L_0x02ed:
            int r3 = r12.f26f
            int r1 = r1 + r3
        L_0x02f0:
            if (r23 == 0) goto L_0x02f6
            r10.resolve(r1)
            goto L_0x02f9
        L_0x02f6:
            r12.resolve(r1)
        L_0x02f9:
            A.i r3 = r2.f57e
            int r14 = r3.f27g
            z.f r15 = r2.f56d
            if (r15 != r13) goto L_0x030c
            int r2 = r2.f53a
            r15 = 1
            if (r2 != r15) goto L_0x030c
            int r2 = r3.f32m
            int r14 = java.lang.Math.min(r14, r2)
        L_0x030c:
            if (r23 == 0) goto L_0x0310
            int r1 = r1 - r14
            goto L_0x0311
        L_0x0310:
            int r1 = r1 + r14
        L_0x0311:
            if (r23 == 0) goto L_0x0317
            r12.resolve(r1)
            goto L_0x031a
        L_0x0317:
            r10.resolve(r1)
        L_0x031a:
            if (r5 >= r11) goto L_0x0329
            if (r5 >= r9) goto L_0x0329
            if (r23 == 0) goto L_0x0325
            int r2 = r10.f26f
            int r2 = -r2
            int r1 = r1 - r2
            goto L_0x0329
        L_0x0325:
            int r2 = r10.f26f
            int r2 = -r2
            int r1 = r1 + r2
        L_0x0329:
            int r5 = r5 + 1
            goto L_0x02bb
        L_0x032c:
            r5 = 2
            if (r2 != r5) goto L_0x03c1
            int r2 = r0.f58f
            if (r2 != 0) goto L_0x0338
            z.g r2 = r0.f54b
            float r2 = r2.f7750j0
            goto L_0x033c
        L_0x0338:
            z.g r2 = r0.f54b
            float r2 = r2.f7752k0
        L_0x033c:
            if (r23 == 0) goto L_0x0342
            r5 = 1065353216(0x3f800000, float:1.0)
            float r2 = r5 - r2
        L_0x0342:
            int r4 = r4 - r15
            float r4 = (float) r4
            float r4 = r4 * r2
            float r4 = r4 + r24
            int r2 = (int) r4
            if (r2 < 0) goto L_0x034d
            if (r3 <= 0) goto L_0x034e
        L_0x034d:
            r2 = 0
        L_0x034e:
            if (r23 == 0) goto L_0x0353
            int r2 = r19 - r2
            goto L_0x0355
        L_0x0353:
            int r2 = r19 + r2
        L_0x0355:
            r5 = 0
        L_0x0356:
            if (r5 >= r7) goto L_0x03c1
            if (r23 == 0) goto L_0x035f
            int r1 = r5 + 1
            int r1 = r7 - r1
            goto L_0x0360
        L_0x035f:
            r1 = r5
        L_0x0360:
            java.lang.Object r1 = r6.get(r1)
            A.s r1 = (A.s) r1
            z.g r3 = r1.f54b
            int r3 = r3.f7756m0
            A.h r4 = r1.f60i
            A.h r10 = r1.h
            r14 = 8
            if (r3 != r14) goto L_0x037a
            r10.resolve(r2)
            r4.resolve(r2)
            r15 = 1
            goto L_0x03be
        L_0x037a:
            if (r5 <= 0) goto L_0x0387
            if (r5 < r8) goto L_0x0387
            if (r23 == 0) goto L_0x0384
            int r3 = r10.f26f
            int r2 = r2 - r3
            goto L_0x0387
        L_0x0384:
            int r3 = r10.f26f
            int r2 = r2 + r3
        L_0x0387:
            if (r23 == 0) goto L_0x038d
            r4.resolve(r2)
            goto L_0x0390
        L_0x038d:
            r10.resolve(r2)
        L_0x0390:
            A.i r3 = r1.f57e
            int r12 = r3.f27g
            z.f r15 = r1.f56d
            if (r15 != r13) goto L_0x03a0
            int r1 = r1.f53a
            r15 = 1
            if (r1 != r15) goto L_0x03a1
            int r12 = r3.f32m
            goto L_0x03a1
        L_0x03a0:
            r15 = 1
        L_0x03a1:
            if (r23 == 0) goto L_0x03a5
            int r2 = r2 - r12
            goto L_0x03a6
        L_0x03a5:
            int r2 = r2 + r12
        L_0x03a6:
            if (r23 == 0) goto L_0x03ac
            r10.resolve(r2)
            goto L_0x03af
        L_0x03ac:
            r4.resolve(r2)
        L_0x03af:
            if (r5 >= r11) goto L_0x03be
            if (r5 >= r9) goto L_0x03be
            if (r23 == 0) goto L_0x03ba
            int r1 = r4.f26f
            int r1 = -r1
            int r2 = r2 - r1
            goto L_0x03be
        L_0x03ba:
            int r1 = r4.f26f
            int r1 = -r1
            int r2 = r2 + r1
        L_0x03be:
            int r5 = r5 + 1
            goto L_0x0356
        L_0x03c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A.d.update(A.e):void");
    }
}
