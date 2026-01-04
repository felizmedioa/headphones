package androidx.recyclerview.widget;

import B0.q;
import R.e;
import java.util.ArrayList;
import m0.C0517a;
import m0.j;

/* renamed from: androidx.recyclerview.widget.b  reason: case insensitive filesystem */
public final class C0312b implements j {

    /* renamed from: a  reason: collision with root package name */
    public final e f3770a = new e(30);

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3771b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3772c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final F f3773d;

    /* renamed from: e  reason: collision with root package name */
    public final q f3774e;

    /* renamed from: f  reason: collision with root package name */
    public int f3775f = 0;

    public C0312b(F f2) {
        this.f3773d = f2;
        this.f3774e = new q(10, this);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = this.f3772c;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            C0517a aVar = (C0517a) arrayList.get(i3);
            int i4 = aVar.f5882a;
            if (i4 != 8) {
                if (i4 == 1) {
                    int i5 = aVar.f5883b;
                    int i6 = aVar.f5885d + i5;
                    while (i5 < i6) {
                        if (f(i5, i3 + 1) != i2) {
                            i5++;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
                i3++;
            } else if (f(aVar.f5885d, i3 + 1) != i2) {
                i3++;
            }
            return true;
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.f3772c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f3773d.onDispatchSecondPass((C0517a) arrayList.get(i2));
        }
        k(arrayList);
        this.f3775f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.f3771b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0517a aVar = (C0517a) arrayList.get(i2);
            int i3 = aVar.f5882a;
            F f2 = this.f3773d;
            if (i3 == 1) {
                f2.onDispatchSecondPass(aVar);
                f2.offsetPositionsForAdd(aVar.f5883b, aVar.f5885d);
            } else if (i3 == 2) {
                f2.onDispatchSecondPass(aVar);
                f2.offsetPositionsForRemovingInvisible(aVar.f5883b, aVar.f5885d);
            } else if (i3 == 4) {
                f2.onDispatchSecondPass(aVar);
                f2.markViewHoldersUpdated(aVar.f5883b, aVar.f5885d, aVar.f5884c);
            } else if (i3 == 8) {
                f2.onDispatchSecondPass(aVar);
                f2.offsetPositionsForMove(aVar.f5883b, aVar.f5885d);
            }
        }
        k(arrayList);
        this.f3775f = 0;
    }

    public final void d(C0517a aVar) {
        int i2;
        int i3 = aVar.f5882a;
        if (i3 == 1 || i3 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int l2 = l(aVar.f5883b, i3);
        int i4 = aVar.f5883b;
        int i5 = aVar.f5882a;
        if (i5 == 2) {
            i2 = 0;
        } else if (i5 == 4) {
            i2 = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + aVar);
        }
        int i6 = 1;
        for (int i7 = 1; i7 < aVar.f5885d; i7++) {
            int l3 = l((i2 * i7) + aVar.f5883b, aVar.f5882a);
            int i8 = aVar.f5882a;
            if (i8 == 2 ? l3 != l2 : !(i8 == 4 && l3 == l2 + 1)) {
                C0517a h = h(aVar.f5884c, i8, l2, i6);
                e(h, i4);
                recycleUpdateOp(h);
                if (aVar.f5882a == 4) {
                    i4 += i6;
                }
                l2 = l3;
                i6 = 1;
            } else {
                i6++;
            }
        }
        Object obj = aVar.f5884c;
        recycleUpdateOp(aVar);
        if (i6 > 0) {
            C0517a h2 = h(obj, aVar.f5882a, l2, i6);
            e(h2, i4);
            recycleUpdateOp(h2);
        }
    }

    public final void e(C0517a aVar, int i2) {
        F f2 = this.f3773d;
        f2.onDispatchFirstPass(aVar);
        int i3 = aVar.f5882a;
        if (i3 == 2) {
            f2.offsetPositionsForRemovingInvisible(i2, aVar.f5885d);
        } else if (i3 == 4) {
            f2.markViewHoldersUpdated(i2, aVar.f5885d, aVar.f5884c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = this.f3772c;
        int size = arrayList.size();
        while (i3 < size) {
            C0517a aVar = (C0517a) arrayList.get(i3);
            int i4 = aVar.f5882a;
            if (i4 == 8) {
                int i5 = aVar.f5883b;
                if (i5 == i2) {
                    i2 = aVar.f5885d;
                } else {
                    if (i5 < i2) {
                        i2--;
                    }
                    if (aVar.f5885d <= i2) {
                        i2++;
                    }
                }
            } else {
                int i6 = aVar.f5883b;
                if (i6 > i2) {
                    continue;
                } else if (i4 == 2) {
                    int i7 = aVar.f5885d;
                    if (i2 < i6 + i7) {
                        return -1;
                    }
                    i2 -= i7;
                } else if (i4 == 1) {
                    i2 += aVar.f5885d;
                }
            }
            i3++;
        }
        return i2;
    }

    public final boolean g() {
        if (this.f3771b.size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [m0.a, java.lang.Object] */
    public final C0517a h(Object obj, int i2, int i3, int i4) {
        C0517a aVar = (C0517a) this.f3770a.e();
        if (aVar == null) {
            ? obj2 = new Object();
            obj2.f5882a = i2;
            obj2.f5883b = i3;
            obj2.f5885d = i4;
            obj2.f5884c = obj;
            return obj2;
        }
        aVar.f5882a = i2;
        aVar.f5883b = i3;
        aVar.f5885d = i4;
        aVar.f5884c = obj;
        return aVar;
    }

    public final void i(C0517a aVar) {
        this.f3772c.add(aVar);
        int i2 = aVar.f5882a;
        F f2 = this.f3773d;
        if (i2 == 1) {
            f2.offsetPositionsForAdd(aVar.f5883b, aVar.f5885d);
        } else if (i2 == 2) {
            f2.offsetPositionsForRemovingLaidOutOrNewView(aVar.f5883b, aVar.f5885d);
        } else if (i2 == 4) {
            f2.markViewHoldersUpdated(aVar.f5883b, aVar.f5885d, aVar.f5884c);
        } else if (i2 == 8) {
            f2.offsetPositionsForMove(aVar.f5883b, aVar.f5885d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:175:0x0009 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r17 = this;
            r0 = r17
            java.util.ArrayList r1 = r0.f3771b
            B0.q r2 = r0.f3774e
            r2.getClass()
        L_0x0009:
            int r3 = r1.size()
            r4 = 1
            int r3 = r3 - r4
            r6 = 0
        L_0x0010:
            r7 = -1
            r8 = 8
            if (r3 < 0) goto L_0x0026
            java.lang.Object r9 = r1.get(r3)
            m0.a r9 = (m0.C0517a) r9
            int r9 = r9.f5882a
            if (r9 != r8) goto L_0x0022
            if (r6 == 0) goto L_0x0023
            goto L_0x0027
        L_0x0022:
            r6 = 1
        L_0x0023:
            int r3 = r3 + -1
            goto L_0x0010
        L_0x0026:
            r3 = -1
        L_0x0027:
            r6 = 0
            r9 = 4
            r10 = 2
            if (r3 == r7) goto L_0x01b2
            int r8 = r3 + 1
            java.lang.Object r11 = r1.get(r3)
            m0.a r11 = (m0.C0517a) r11
            java.lang.Object r12 = r1.get(r8)
            m0.a r12 = (m0.C0517a) r12
            int r13 = r12.f5882a
            if (r13 == r4) goto L_0x0188
            java.lang.Object r7 = r2.f279b
            androidx.recyclerview.widget.b r7 = (androidx.recyclerview.widget.C0312b) r7
            if (r13 == r10) goto L_0x00a0
            if (r13 == r9) goto L_0x0047
            goto L_0x0009
        L_0x0047:
            int r5 = r11.f5885d
            int r10 = r12.f5883b
            if (r5 >= r10) goto L_0x0052
            int r10 = r10 + -1
            r12.f5883b = r10
            goto L_0x0064
        L_0x0052:
            int r13 = r12.f5885d
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0064
            int r13 = r13 + -1
            r12.f5885d = r13
            int r5 = r11.f5883b
            java.lang.Object r10 = r12.f5884c
            m0.a r4 = r7.h(r10, r9, r5, r4)
            goto L_0x0065
        L_0x0064:
            r4 = r6
        L_0x0065:
            int r5 = r11.f5883b
            int r10 = r12.f5883b
            if (r5 > r10) goto L_0x0070
            int r10 = r10 + 1
            r12.f5883b = r10
            goto L_0x0083
        L_0x0070:
            int r13 = r12.f5885d
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0083
            int r10 = r10 - r5
            int r5 = r5 + 1
            java.lang.Object r6 = r12.f5884c
            m0.a r6 = r7.h(r6, r9, r5, r10)
            int r5 = r12.f5885d
            int r5 = r5 - r10
            r12.f5885d = r5
        L_0x0083:
            r1.set(r8, r11)
            int r5 = r12.f5885d
            if (r5 <= 0) goto L_0x008e
            r1.set(r3, r12)
            goto L_0x0094
        L_0x008e:
            r1.remove(r3)
            r7.recycleUpdateOp(r12)
        L_0x0094:
            if (r4 == 0) goto L_0x0099
            r1.add(r3, r4)
        L_0x0099:
            if (r6 == 0) goto L_0x0009
            r1.add(r3, r6)
            goto L_0x0009
        L_0x00a0:
            int r9 = r11.f5883b
            int r13 = r11.f5885d
            if (r9 >= r13) goto L_0x00b5
            int r14 = r12.f5883b
            if (r14 != r9) goto L_0x00b3
            int r14 = r12.f5885d
            int r9 = r13 - r9
            if (r14 != r9) goto L_0x00b3
            r5 = 1
        L_0x00b1:
            r9 = 0
            goto L_0x00c5
        L_0x00b3:
            r5 = 0
            goto L_0x00b1
        L_0x00b5:
            int r14 = r12.f5883b
            int r15 = r13 + 1
            if (r14 != r15) goto L_0x00c3
            int r14 = r12.f5885d
            int r9 = r9 - r13
            if (r14 != r9) goto L_0x00c3
            r5 = 1
        L_0x00c1:
            r9 = 1
            goto L_0x00c5
        L_0x00c3:
            r5 = 0
            goto L_0x00c1
        L_0x00c5:
            int r14 = r12.f5883b
            if (r13 >= r14) goto L_0x00ce
            int r14 = r14 + -1
            r12.f5883b = r14
            goto L_0x00e7
        L_0x00ce:
            int r15 = r12.f5885d
            int r14 = r14 + r15
            if (r13 >= r14) goto L_0x00e7
            int r15 = r15 + -1
            r12.f5885d = r15
            r11.f5882a = r10
            r11.f5885d = r4
            int r3 = r12.f5885d
            if (r3 != 0) goto L_0x0009
            r1.remove(r8)
            r7.recycleUpdateOp(r12)
            goto L_0x0009
        L_0x00e7:
            int r4 = r11.f5883b
            int r13 = r12.f5883b
            if (r4 > r13) goto L_0x00f2
            int r13 = r13 + 1
            r12.f5883b = r13
            goto L_0x0105
        L_0x00f2:
            int r14 = r12.f5885d
            int r13 = r13 + r14
            if (r4 >= r13) goto L_0x0105
            int r13 = r13 - r4
            int r4 = r4 + 1
            m0.a r6 = r7.h(r6, r10, r4, r13)
            int r4 = r11.f5883b
            int r10 = r12.f5883b
            int r4 = r4 - r10
            r12.f5885d = r4
        L_0x0105:
            if (r5 == 0) goto L_0x0112
            r1.set(r3, r12)
            r1.remove(r8)
            r7.recycleUpdateOp(r11)
            goto L_0x0009
        L_0x0112:
            if (r9 == 0) goto L_0x0143
            if (r6 == 0) goto L_0x012c
            int r4 = r11.f5883b
            int r5 = r6.f5883b
            if (r4 <= r5) goto L_0x0121
            int r5 = r6.f5885d
            int r4 = r4 - r5
            r11.f5883b = r4
        L_0x0121:
            int r4 = r11.f5885d
            int r5 = r6.f5883b
            if (r4 <= r5) goto L_0x012c
            int r5 = r6.f5885d
            int r4 = r4 - r5
            r11.f5885d = r4
        L_0x012c:
            int r4 = r11.f5883b
            int r5 = r12.f5883b
            if (r4 <= r5) goto L_0x0137
            int r5 = r12.f5885d
            int r4 = r4 - r5
            r11.f5883b = r4
        L_0x0137:
            int r4 = r11.f5885d
            int r5 = r12.f5883b
            if (r4 <= r5) goto L_0x0171
            int r5 = r12.f5885d
            int r4 = r4 - r5
            r11.f5885d = r4
            goto L_0x0171
        L_0x0143:
            if (r6 == 0) goto L_0x015b
            int r4 = r11.f5883b
            int r5 = r6.f5883b
            if (r4 < r5) goto L_0x0150
            int r5 = r6.f5885d
            int r4 = r4 - r5
            r11.f5883b = r4
        L_0x0150:
            int r4 = r11.f5885d
            int r5 = r6.f5883b
            if (r4 < r5) goto L_0x015b
            int r5 = r6.f5885d
            int r4 = r4 - r5
            r11.f5885d = r4
        L_0x015b:
            int r4 = r11.f5883b
            int r5 = r12.f5883b
            if (r4 < r5) goto L_0x0166
            int r5 = r12.f5885d
            int r4 = r4 - r5
            r11.f5883b = r4
        L_0x0166:
            int r4 = r11.f5885d
            int r5 = r12.f5883b
            if (r4 < r5) goto L_0x0171
            int r5 = r12.f5885d
            int r4 = r4 - r5
            r11.f5885d = r4
        L_0x0171:
            r1.set(r3, r12)
            int r4 = r11.f5883b
            int r5 = r11.f5885d
            if (r4 == r5) goto L_0x017e
            r1.set(r8, r11)
            goto L_0x0181
        L_0x017e:
            r1.remove(r8)
        L_0x0181:
            if (r6 == 0) goto L_0x0009
            r1.add(r3, r6)
            goto L_0x0009
        L_0x0188:
            int r4 = r11.f5885d
            int r6 = r12.f5883b
            if (r4 >= r6) goto L_0x0190
            r5 = -1
            goto L_0x0191
        L_0x0190:
            r5 = 0
        L_0x0191:
            int r7 = r11.f5883b
            if (r7 >= r6) goto L_0x0197
            int r5 = r5 + 1
        L_0x0197:
            if (r6 > r7) goto L_0x019e
            int r6 = r12.f5885d
            int r7 = r7 + r6
            r11.f5883b = r7
        L_0x019e:
            int r6 = r12.f5883b
            if (r6 > r4) goto L_0x01a7
            int r7 = r12.f5885d
            int r4 = r4 + r7
            r11.f5885d = r4
        L_0x01a7:
            int r6 = r6 + r5
            r12.f5883b = r6
            r1.set(r3, r12)
            r1.set(r8, r11)
            goto L_0x0009
        L_0x01b2:
            int r2 = r1.size()
            r3 = 0
        L_0x01b7:
            if (r3 >= r2) goto L_0x027d
            java.lang.Object r11 = r1.get(r3)
            m0.a r11 = (m0.C0517a) r11
            int r12 = r11.f5882a
            if (r12 == r4) goto L_0x0275
            androidx.recyclerview.widget.F r13 = r0.f3773d
            if (r12 == r10) goto L_0x0220
            if (r12 == r9) goto L_0x01d2
            if (r12 == r8) goto L_0x01cd
            goto L_0x0278
        L_0x01cd:
            r0.i(r11)
            goto L_0x0278
        L_0x01d2:
            int r12 = r11.f5883b
            int r14 = r11.f5885d
            int r14 = r14 + r12
            r15 = r12
            r5 = 0
        L_0x01d9:
            if (r12 >= r14) goto L_0x0209
            androidx.recyclerview.widget.RecyclerView$o r16 = r13.b(r12)
            if (r16 != 0) goto L_0x01f7
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L_0x01e8
            goto L_0x01f7
        L_0x01e8:
            if (r7 != r4) goto L_0x01f5
            java.lang.Object r7 = r11.f5884c
            m0.a r5 = r0.h(r7, r9, r15, r5)
            r0.i(r5)
            r15 = r12
            r5 = 0
        L_0x01f5:
            r7 = 0
            goto L_0x0205
        L_0x01f7:
            if (r7 != 0) goto L_0x0204
            java.lang.Object r7 = r11.f5884c
            m0.a r5 = r0.h(r7, r9, r15, r5)
            r0.d(r5)
            r15 = r12
            r5 = 0
        L_0x0204:
            r7 = 1
        L_0x0205:
            int r5 = r5 + r4
            int r12 = r12 + 1
            goto L_0x01d9
        L_0x0209:
            int r12 = r11.f5885d
            if (r5 == r12) goto L_0x0216
            java.lang.Object r12 = r11.f5884c
            r0.recycleUpdateOp(r11)
            m0.a r11 = r0.h(r12, r9, r15, r5)
        L_0x0216:
            if (r7 != 0) goto L_0x021c
            r0.d(r11)
            goto L_0x0278
        L_0x021c:
            r0.i(r11)
            goto L_0x0278
        L_0x0220:
            int r5 = r11.f5883b
            int r7 = r11.f5885d
            int r7 = r7 + r5
            r12 = r5
            r14 = 0
            r15 = -1
        L_0x0228:
            if (r12 >= r7) goto L_0x0260
            androidx.recyclerview.widget.RecyclerView$o r16 = r13.b(r12)
            if (r16 != 0) goto L_0x0246
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L_0x0237
            goto L_0x0246
        L_0x0237:
            if (r15 != r4) goto L_0x0242
            m0.a r15 = r0.h(r6, r10, r5, r14)
            r0.i(r15)
            r15 = 1
            goto L_0x0243
        L_0x0242:
            r15 = 0
        L_0x0243:
            r16 = 0
            goto L_0x0254
        L_0x0246:
            if (r15 != 0) goto L_0x0251
            m0.a r15 = r0.h(r6, r10, r5, r14)
            r0.d(r15)
            r15 = 1
            goto L_0x0252
        L_0x0251:
            r15 = 0
        L_0x0252:
            r16 = 1
        L_0x0254:
            if (r15 == 0) goto L_0x025a
            int r12 = r12 - r14
            int r7 = r7 - r14
            r14 = 1
            goto L_0x025c
        L_0x025a:
            int r14 = r14 + 1
        L_0x025c:
            int r12 = r12 + r4
            r15 = r16
            goto L_0x0228
        L_0x0260:
            int r7 = r11.f5885d
            if (r14 == r7) goto L_0x026b
            r0.recycleUpdateOp(r11)
            m0.a r11 = r0.h(r6, r10, r5, r14)
        L_0x026b:
            if (r15 != 0) goto L_0x0271
            r0.d(r11)
            goto L_0x0278
        L_0x0271:
            r0.i(r11)
            goto L_0x0278
        L_0x0275:
            r0.i(r11)
        L_0x0278:
            int r3 = r3 + 1
            r7 = -1
            goto L_0x01b7
        L_0x027d:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0312b.j():void");
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            recycleUpdateOp((C0517a) arrayList.get(i2));
        }
        arrayList.clear();
    }

    public final int l(int i2, int i3) {
        int i4;
        int i5;
        ArrayList arrayList = this.f3772c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0517a aVar = (C0517a) arrayList.get(size);
            int i6 = aVar.f5882a;
            if (i6 == 8) {
                int i7 = aVar.f5883b;
                int i8 = aVar.f5885d;
                if (i7 < i8) {
                    i5 = i7;
                    i4 = i8;
                } else {
                    i4 = i7;
                    i5 = i8;
                }
                if (i2 < i5 || i2 > i4) {
                    if (i2 < i7) {
                        if (i3 == 1) {
                            aVar.f5883b = i7 + 1;
                            aVar.f5885d = i8 + 1;
                        } else if (i3 == 2) {
                            aVar.f5883b = i7 - 1;
                            aVar.f5885d = i8 - 1;
                        }
                    }
                } else if (i5 == i7) {
                    if (i3 == 1) {
                        aVar.f5885d = i8 + 1;
                    } else if (i3 == 2) {
                        aVar.f5885d = i8 - 1;
                    }
                    i2++;
                } else {
                    if (i3 == 1) {
                        aVar.f5883b = i7 + 1;
                    } else if (i3 == 2) {
                        aVar.f5883b = i7 - 1;
                    }
                    i2--;
                }
            } else {
                int i9 = aVar.f5883b;
                if (i9 <= i2) {
                    if (i6 == 1) {
                        i2 -= aVar.f5885d;
                    } else if (i6 == 2) {
                        i2 += aVar.f5885d;
                    }
                } else if (i3 == 1) {
                    aVar.f5883b = i9 + 1;
                } else if (i3 == 2) {
                    aVar.f5883b = i9 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0517a aVar2 = (C0517a) arrayList.get(size2);
            if (aVar2.f5882a == 8) {
                int i10 = aVar2.f5885d;
                if (i10 == aVar2.f5883b || i10 < 0) {
                    arrayList.remove(size2);
                    recycleUpdateOp(aVar2);
                }
            } else if (aVar2.f5885d <= 0) {
                arrayList.remove(size2);
                recycleUpdateOp(aVar2);
            }
        }
        return i2;
    }

    public void recycleUpdateOp(C0517a aVar) {
        aVar.f5884c = null;
        this.f3770a.a(aVar);
    }
}
