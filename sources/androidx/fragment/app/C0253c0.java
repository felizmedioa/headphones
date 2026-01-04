package androidx.fragment.app;

/* renamed from: androidx.fragment.app.c0  reason: case insensitive filesystem */
public final class C0253c0 implements C0263h0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3252a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3253b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f3254c;

    public /* synthetic */ C0253c0(FragmentManager fragmentManager, String str, int i2) {
        this.f3252a = i2;
        this.f3254c = fragmentManager;
        this.f3253b = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a4, code lost:
        if (r6 != 8) goto L_0x00af;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(java.util.ArrayList r23, java.util.ArrayList r24) {
        /*
            r22 = this;
            r0 = r22
            r2 = r23
            r3 = r24
            int r1 = r0.f3252a
            switch(r1) {
                case 0: goto L_0x026b;
                case 1: goto L_0x0262;
                default: goto L_0x000b;
            }
        L_0x000b:
            androidx.fragment.app.FragmentManager r1 = r0.f3254c
            java.lang.String r4 = r0.f3253b
            r5 = -1
            r6 = 1
            int r7 = r1.z(r4, r5, r6)
            if (r7 >= 0) goto L_0x001a
            r6 = 0
            goto L_0x0261
        L_0x001a:
            r9 = r7
        L_0x001b:
            java.util.ArrayList r10 = r1.f3161d
            int r10 = r10.size()
            r11 = 0
            java.lang.String r12 = "saveBackStack(\""
            if (r9 >= r10) goto L_0x0057
            java.util.ArrayList r10 = r1.f3161d
            java.lang.Object r10 = r10.get(r9)
            androidx.fragment.app.a r10 = (androidx.fragment.app.C0248a) r10
            boolean r13 = r10.f3384o
            if (r13 == 0) goto L_0x0035
            int r9 = r9 + 1
            goto L_0x001b
        L_0x0035:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r12)
            r3.append(r4)
            java.lang.String r4 = "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found "
            r3.append(r4)
            r3.append(r10)
            java.lang.String r4 = " that did not use setReorderingAllowed(true)."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            r1.b0(r2)
            throw r11
        L_0x0057:
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            r10 = r7
        L_0x005d:
            java.util.ArrayList r13 = r1.f3161d
            int r13 = r13.size()
            if (r10 >= r13) goto L_0x0127
            java.util.ArrayList r13 = r1.f3161d
            java.lang.Object r13 = r13.get(r10)
            androidx.fragment.app.a r13 = (androidx.fragment.app.C0248a) r13
            r16 = -1
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            java.util.HashSet r8 = new java.util.HashSet
            r8.<init>()
            r18 = r11
            java.util.ArrayList r11 = r13.f3371a
            java.util.Iterator r11 = r11.iterator()
        L_0x0081:
            boolean r19 = r11.hasNext()
            if (r19 == 0) goto L_0x00be
            java.lang.Object r19 = r11.next()
            r14 = r19
            androidx.fragment.app.v0 r14 = (androidx.fragment.app.v0) r14
            androidx.fragment.app.D r15 = r14.f3348b
            if (r15 != 0) goto L_0x0094
            goto L_0x0081
        L_0x0094:
            boolean r6 = r14.f3349c
            if (r6 == 0) goto L_0x00a7
            int r6 = r14.f3347a
            r21 = r10
            r10 = 1
            if (r6 == r10) goto L_0x00a9
            r10 = 2
            if (r6 == r10) goto L_0x00a9
            r10 = 8
            if (r6 != r10) goto L_0x00af
            goto L_0x00a9
        L_0x00a7:
            r21 = r10
        L_0x00a9:
            r9.add(r15)
            r5.add(r15)
        L_0x00af:
            int r6 = r14.f3347a
            r10 = 1
            if (r6 == r10) goto L_0x00b7
            r10 = 2
            if (r6 != r10) goto L_0x00ba
        L_0x00b7:
            r8.add(r15)
        L_0x00ba:
            r10 = r21
            r6 = 1
            goto L_0x0081
        L_0x00be:
            r21 = r10
            r5.removeAll(r8)
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x011f
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r12)
            r3.append(r4)
            java.lang.String r4 = "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment"
            r3.append(r4)
            int r4 = r5.size()
            r10 = 1
            if (r4 != r10) goto L_0x00f6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = " "
            r4.<init>(r6)
            java.util.Iterator r5 = r5.iterator()
            java.lang.Object r5 = r5.next()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            goto L_0x0104
        L_0x00f6:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "s "
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
        L_0x0104:
            r3.append(r4)
            java.lang.String r4 = " in "
            r3.append(r4)
            r3.append(r13)
            java.lang.String r4 = " that were previously added to the FragmentManager through a separate FragmentTransaction."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            r1.b0(r2)
            throw r18
        L_0x011f:
            int r10 = r21 + 1
            r11 = r18
            r5 = -1
            r6 = 1
            goto L_0x005d
        L_0x0127:
            r18 = r11
            r16 = -1
            java.util.ArrayDeque r5 = new java.util.ArrayDeque
            r5.<init>(r9)
        L_0x0130:
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x018e
            java.lang.Object r6 = r5.removeFirst()
            androidx.fragment.app.D r6 = (androidx.fragment.app.D) r6
            boolean r8 = r6.f3076C
            if (r8 == 0) goto L_0x0170
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r12)
            r3.append(r4)
            java.lang.String r4 = "\") must not contain retained fragments. Found "
            r3.append(r4)
            boolean r4 = r9.contains(r6)
            if (r4 == 0) goto L_0x0158
            java.lang.String r4 = "direct reference to retained "
            goto L_0x015a
        L_0x0158:
            java.lang.String r4 = "retained child "
        L_0x015a:
            r3.append(r4)
            java.lang.String r4 = "fragment "
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            r1.b0(r2)
            throw r18
        L_0x0170:
            androidx.fragment.app.j0 r6 = r6.f3118v
            androidx.fragment.app.u0 r6 = r6.f3160c
            java.util.ArrayList r6 = r6.e()
            java.util.Iterator r6 = r6.iterator()
        L_0x017c:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x0130
            java.lang.Object r8 = r6.next()
            androidx.fragment.app.D r8 = (androidx.fragment.app.D) r8
            if (r8 == 0) goto L_0x017c
            r5.addLast(r8)
            goto L_0x017c
        L_0x018e:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r9.iterator()
        L_0x0197:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x01a9
            java.lang.Object r8 = r6.next()
            androidx.fragment.app.D r8 = (androidx.fragment.app.D) r8
            java.lang.String r8 = r8.f3103f
            r5.add(r8)
            goto L_0x0197
        L_0x01a9:
            java.util.ArrayList r6 = new java.util.ArrayList
            java.util.ArrayList r8 = r1.f3161d
            int r8 = r8.size()
            int r8 = r8 - r7
            r6.<init>(r8)
            r8 = r7
        L_0x01b6:
            java.util.ArrayList r9 = r1.f3161d
            int r9 = r9.size()
            if (r8 >= r9) goto L_0x01c6
            r9 = r18
            r6.add(r9)
            int r8 = r8 + 1
            goto L_0x01b6
        L_0x01c6:
            androidx.fragment.app.c r8 = new androidx.fragment.app.c
            r8.<init>(r5, r6)
            java.util.ArrayList r5 = r1.f3161d
            int r5 = r5.size()
            r20 = 1
            int r5 = r5 + -1
        L_0x01d5:
            if (r5 < r7) goto L_0x025a
            java.util.ArrayList r9 = r1.f3161d
            java.lang.Object r9 = r9.remove(r5)
            androidx.fragment.app.a r9 = (androidx.fragment.app.C0248a) r9
            androidx.fragment.app.a r10 = new androidx.fragment.app.a
            r10.<init>((androidx.fragment.app.C0248a) r9)
            java.util.ArrayList r11 = r10.f3371a
            int r12 = r11.size()
            int r12 = r12 + -1
        L_0x01ec:
            if (r12 < 0) goto L_0x023d
            java.lang.Object r13 = r11.get(r12)
            androidx.fragment.app.v0 r13 = (androidx.fragment.app.v0) r13
            boolean r14 = r13.f3349c
            if (r14 != 0) goto L_0x01fb
        L_0x01f8:
            r17 = r5
            goto L_0x0238
        L_0x01fb:
            int r14 = r13.f3347a
            r15 = 8
            if (r14 != r15) goto L_0x020c
            r14 = 0
            r13.f3349c = r14
            int r13 = r12 + -1
            r11.remove(r13)
            int r12 = r12 + -1
            goto L_0x01f8
        L_0x020c:
            r14 = 0
            androidx.fragment.app.D r15 = r13.f3348b
            int r15 = r15.f3121y
            r17 = r5
            r5 = 2
            r13.f3347a = r5
            r13.f3349c = r14
            int r13 = r12 + -1
        L_0x021a:
            if (r13 < 0) goto L_0x0238
            java.lang.Object r18 = r11.get(r13)
            r5 = r18
            androidx.fragment.app.v0 r5 = (androidx.fragment.app.v0) r5
            boolean r14 = r5.f3349c
            if (r14 == 0) goto L_0x0233
            androidx.fragment.app.D r5 = r5.f3348b
            int r5 = r5.f3121y
            if (r5 != r15) goto L_0x0233
            r11.remove(r13)
            int r12 = r12 + -1
        L_0x0233:
            int r13 = r13 + -1
            r5 = 2
            r14 = 0
            goto L_0x021a
        L_0x0238:
            int r12 = r12 + -1
            r5 = r17
            goto L_0x01ec
        L_0x023d:
            r17 = r5
            androidx.fragment.app.b r5 = new androidx.fragment.app.b
            r5.<init>((androidx.fragment.app.C0248a) r10)
            int r10 = r17 - r7
            r6.set(r10, r5)
            r10 = 1
            r9.f3234s = r10
            r2.add(r9)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r3.add(r5)
            int r5 = r17 + -1
            r20 = 1
            goto L_0x01d5
        L_0x025a:
            r10 = 1
            java.util.Map r1 = r1.f3166j
            r1.put(r4, r8)
            r6 = 1
        L_0x0261:
            return r6
        L_0x0262:
            androidx.fragment.app.FragmentManager r1 = r0.f3254c
            java.lang.String r4 = r0.f3253b
            boolean r1 = r1.S(r2, r3, r4)
            return r1
        L_0x026b:
            androidx.fragment.app.FragmentManager r1 = r0.f3254c
            java.lang.String r4 = r0.f3253b
            boolean r5 = r1.S(r2, r3, r4)
            if (r5 != 0) goto L_0x0277
            r1 = 0
            goto L_0x027d
        L_0x0277:
            r5 = -1
            r6 = 1
            boolean r1 = r1.P(r2, r3, r4, r5, r6)
        L_0x027d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0253c0.a(java.util.ArrayList, java.util.ArrayList):boolean");
    }
}
