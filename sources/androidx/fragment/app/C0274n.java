package androidx.fragment.app;

import B0.g;

/* renamed from: androidx.fragment.app.n  reason: case insensitive filesystem */
public final class C0274n extends C0275o {

    /* renamed from: c  reason: collision with root package name */
    public boolean f3300c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3301d;

    /* renamed from: e  reason: collision with root package name */
    public g f3302e;

    /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x00f1 */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00f1 A[SYNTHETIC, Splitter:B:73:0x00f1] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B0.g j(android.content.Context r9) {
        /*
            r8 = this;
            boolean r0 = r8.f3301d
            if (r0 == 0) goto L_0x0007
            B0.g r9 = r8.f3302e
            return r9
        L_0x0007:
            java.lang.Object r0 = r8.f3309a
            androidx.fragment.app.L0 r0 = (androidx.fragment.app.L0) r0
            int r1 = r0.f3204a
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 != r3) goto L_0x0014
            r1 = 1
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            androidx.fragment.app.D r0 = r0.f3206c
            androidx.fragment.app.C r3 = r0.f3085L
            if (r3 != 0) goto L_0x001d
            r5 = 0
            goto L_0x001f
        L_0x001d:
            int r5 = r3.f3058f
        L_0x001f:
            boolean r6 = r8.f3300c
            if (r6 == 0) goto L_0x0032
            if (r1 == 0) goto L_0x002c
            if (r3 != 0) goto L_0x0029
        L_0x0027:
            r3 = 0
            goto L_0x003f
        L_0x0029:
            int r3 = r3.f3056d
            goto L_0x003f
        L_0x002c:
            if (r3 != 0) goto L_0x002f
            goto L_0x0027
        L_0x002f:
            int r3 = r3.f3057e
            goto L_0x003f
        L_0x0032:
            if (r1 == 0) goto L_0x003a
            if (r3 != 0) goto L_0x0037
            goto L_0x0027
        L_0x0037:
            int r3 = r3.f3054b
            goto L_0x003f
        L_0x003a:
            if (r3 != 0) goto L_0x003d
            goto L_0x0027
        L_0x003d:
            int r3 = r3.f3055c
        L_0x003f:
            r0.s(r2, r2, r2, r2)
            android.view.ViewGroup r2 = r0.f3081H
            r6 = 0
            if (r2 == 0) goto L_0x0055
            r7 = 2131231262(0x7f08021e, float:1.80786E38)
            java.lang.Object r2 = r2.getTag(r7)
            if (r2 == 0) goto L_0x0055
            android.view.ViewGroup r2 = r0.f3081H
            r2.setTag(r7, r6)
        L_0x0055:
            android.view.ViewGroup r0 = r0.f3081H
            if (r0 == 0) goto L_0x0061
            android.animation.LayoutTransition r0 = r0.getLayoutTransition()
            if (r0 == 0) goto L_0x0061
            goto L_0x010d
        L_0x0061:
            if (r3 != 0) goto L_0x00d0
            if (r5 == 0) goto L_0x00d0
            r0 = 4097(0x1001, float:5.741E-42)
            if (r5 == r0) goto L_0x00c1
            r0 = 8194(0x2002, float:1.1482E-41)
            if (r5 == r0) goto L_0x00b1
            r0 = 8197(0x2005, float:1.1486E-41)
            if (r5 == r0) goto L_0x009f
            r0 = 4099(0x1003, float:5.744E-42)
            if (r5 == r0) goto L_0x008f
            r0 = 4100(0x1004, float:5.745E-42)
            if (r5 == r0) goto L_0x007c
            r0 = -1
            r3 = -1
            goto L_0x00d0
        L_0x007c:
            if (r1 == 0) goto L_0x0087
            r0 = 16842936(0x10100b8, float:2.3694074E-38)
            int r0 = Y1.H.L(r9, r0)
        L_0x0085:
            r3 = r0
            goto L_0x00d0
        L_0x0087:
            r0 = 16842937(0x10100b9, float:2.3694076E-38)
            int r0 = Y1.H.L(r9, r0)
            goto L_0x0085
        L_0x008f:
            if (r1 == 0) goto L_0x0098
            r0 = 2130837509(0x7f020005, float:1.7279974E38)
            r3 = 2130837509(0x7f020005, float:1.7279974E38)
            goto L_0x00d0
        L_0x0098:
            r0 = 2130837510(0x7f020006, float:1.7279976E38)
            r3 = 2130837510(0x7f020006, float:1.7279976E38)
            goto L_0x00d0
        L_0x009f:
            if (r1 == 0) goto L_0x00a9
            r0 = 16842938(0x10100ba, float:2.369408E-38)
            int r0 = Y1.H.L(r9, r0)
            goto L_0x0085
        L_0x00a9:
            r0 = 16842939(0x10100bb, float:2.3694082E-38)
            int r0 = Y1.H.L(r9, r0)
            goto L_0x0085
        L_0x00b1:
            if (r1 == 0) goto L_0x00ba
            r0 = 2130837507(0x7f020003, float:1.727997E38)
            r3 = 2130837507(0x7f020003, float:1.727997E38)
            goto L_0x00d0
        L_0x00ba:
            r0 = 2130837508(0x7f020004, float:1.7279972E38)
            r3 = 2130837508(0x7f020004, float:1.7279972E38)
            goto L_0x00d0
        L_0x00c1:
            if (r1 == 0) goto L_0x00ca
            r0 = 2130837511(0x7f020007, float:1.7279978E38)
            r3 = 2130837511(0x7f020007, float:1.7279978E38)
            goto L_0x00d0
        L_0x00ca:
            r0 = 2130837512(0x7f020008, float:1.727998E38)
            r3 = 2130837512(0x7f020008, float:1.727998E38)
        L_0x00d0:
            if (r3 == 0) goto L_0x010d
            android.content.res.Resources r0 = r9.getResources()
            java.lang.String r0 = r0.getResourceTypeName(r3)
            java.lang.String r1 = "anim"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x00f1
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r9, r3)     // Catch:{ NotFoundException -> 0x00ef, RuntimeException -> 0x00f1 }
            if (r1 == 0) goto L_0x010d
            B0.g r2 = new B0.g     // Catch:{ NotFoundException -> 0x00ef, RuntimeException -> 0x00f1 }
            r2.<init>((android.view.animation.Animation) r1)     // Catch:{ NotFoundException -> 0x00ef, RuntimeException -> 0x00f1 }
        L_0x00ed:
            r6 = r2
            goto L_0x010d
        L_0x00ef:
            r9 = move-exception
            throw r9
        L_0x00f1:
            android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r9, r3)     // Catch:{ RuntimeException -> 0x00fd }
            if (r1 == 0) goto L_0x010d
            B0.g r2 = new B0.g     // Catch:{ RuntimeException -> 0x00fd }
            r2.<init>((android.animation.Animator) r1)     // Catch:{ RuntimeException -> 0x00fd }
            goto L_0x00ed
        L_0x00fd:
            r1 = move-exception
            if (r0 != 0) goto L_0x010c
            android.view.animation.Animation r9 = android.view.animation.AnimationUtils.loadAnimation(r9, r3)
            if (r9 == 0) goto L_0x010d
            B0.g r6 = new B0.g
            r6.<init>((android.view.animation.Animation) r9)
            goto L_0x010d
        L_0x010c:
            throw r1
        L_0x010d:
            r8.f3302e = r6
            r8.f3301d = r4
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0274n.j(android.content.Context):B0.g");
    }
}
