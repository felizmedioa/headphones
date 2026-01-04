package S;

/* renamed from: S.h0  reason: case insensitive filesystem */
public final class C0136h0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f1628a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f1629b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1630c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1631d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1632e;

    public C0136h0(int i2, Class cls, int i3, int i4, int i5) {
        this.f1632e = i5;
        this.f1628a = i2;
        this.f1629b = cls;
        this.f1631d = i3;
        this.f1630c = i4;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0084, code lost:
        if (r0 == r1) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0086, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0087, code lost:
        r0 = !r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0093, code lost:
        r0 = !r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00bd, code lost:
        if (r0 == r1) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c0, code lost:
        if (r0 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00c2, code lost:
        r0 = S.C0167x0.d(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00c6, code lost:
        if (r0 != null) goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00c8, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00cc, code lost:
        if ((r0 instanceof S.C0121a) == false) goto L_0x00d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ce, code lost:
        r0 = ((S.C0121a) r0).f1598a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d3, code lost:
        r0 = new S.C0123b(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00d9, code lost:
        if (r0 != null) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00db, code lost:
        r0 = new S.C0123b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e0, code lost:
        S.C0167x0.setAccessibilityDelegate(r5, r0);
        r5.setTag(r4.f1628a, r6);
        S.C0167x0.k(r5, r4.f1631d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.view.View r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            int r1 = r4.f1630c
            if (r0 < r1) goto L_0x002b
            int r0 = r4.f1632e
            switch(r0) {
                case 0: goto L_0x0021;
                case 1: goto L_0x001b;
                case 2: goto L_0x0015;
                default: goto L_0x000b;
            }
        L_0x000b:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            S.C0154q0.g(r5, r6)
            goto L_0x002a
        L_0x0015:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            S.C0157s0.f(r5, r6)
            goto L_0x002a
        L_0x001b:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            S.C0154q0.h(r5, r6)
            goto L_0x002a
        L_0x0021:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            S.C0154q0.i(r5, r6)
        L_0x002a:
            return
        L_0x002b:
            int r0 = android.os.Build.VERSION.SDK_INT
            int r1 = r4.f1630c
            if (r0 < r1) goto L_0x0052
            int r0 = r4.f1632e
            switch(r0) {
                case 0: goto L_0x0049;
                case 1: goto L_0x0044;
                case 2: goto L_0x003f;
                default: goto L_0x0036;
            }
        L_0x0036:
            boolean r0 = S.C0154q0.c(r5)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x0062
        L_0x003f:
            java.lang.CharSequence r0 = S.C0157s0.b(r5)
            goto L_0x0062
        L_0x0044:
            java.lang.CharSequence r0 = S.C0154q0.b(r5)
            goto L_0x0062
        L_0x0049:
            boolean r0 = S.C0154q0.d(r5)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x0062
        L_0x0052:
            int r0 = r4.f1628a
            java.lang.Object r0 = r5.getTag(r0)
            java.lang.Class r1 = r4.f1629b
            boolean r1 = r1.isInstance(r0)
            if (r1 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r0 = 0
        L_0x0062:
            int r1 = r4.f1632e
            switch(r1) {
                case 0: goto L_0x00a0;
                case 1: goto L_0x0096;
                case 2: goto L_0x008a;
                default: goto L_0x0067;
            }
        L_0x0067:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r1 = r6
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0078
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0078
            r0 = 1
            goto L_0x0079
        L_0x0078:
            r0 = 0
        L_0x0079:
            if (r1 == 0) goto L_0x0083
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0083
            r1 = 1
            goto L_0x0084
        L_0x0083:
            r1 = 0
        L_0x0084:
            if (r0 != r1) goto L_0x0087
        L_0x0086:
            r3 = 1
        L_0x0087:
            r0 = r3 ^ 1
            goto L_0x00c0
        L_0x008a:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r0 = android.text.TextUtils.equals(r0, r1)
        L_0x0093:
            r0 = r0 ^ 1
            goto L_0x00c0
        L_0x0096:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            goto L_0x0093
        L_0x00a0:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r1 = r6
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x00b1
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00b1
            r0 = 1
            goto L_0x00b2
        L_0x00b1:
            r0 = 0
        L_0x00b2:
            if (r1 == 0) goto L_0x00bc
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x00bc
            r1 = 1
            goto L_0x00bd
        L_0x00bc:
            r1 = 0
        L_0x00bd:
            if (r0 != r1) goto L_0x0087
            goto L_0x0086
        L_0x00c0:
            if (r0 == 0) goto L_0x00ed
            android.view.View$AccessibilityDelegate r0 = S.C0167x0.d(r5)
            if (r0 != 0) goto L_0x00ca
            r0 = 0
            goto L_0x00d9
        L_0x00ca:
            boolean r1 = r0 instanceof S.C0121a
            if (r1 == 0) goto L_0x00d3
            S.a r0 = (S.C0121a) r0
            S.b r0 = r0.f1598a
            goto L_0x00d9
        L_0x00d3:
            S.b r1 = new S.b
            r1.<init>(r0)
            r0 = r1
        L_0x00d9:
            if (r0 != 0) goto L_0x00e0
            S.b r0 = new S.b
            r0.<init>()
        L_0x00e0:
            S.C0167x0.setAccessibilityDelegate(r5, r0)
            int r0 = r4.f1628a
            r5.setTag(r0, r6)
            int r6 = r4.f1631d
            S.C0167x0.k(r5, r6)
        L_0x00ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S.C0136h0.a(android.view.View, java.lang.Object):void");
    }
}
