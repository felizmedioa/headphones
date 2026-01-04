package J;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f1140a = new ThreadLocal();

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0011  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0016  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList a(android.content.res.Resources r4, android.content.res.XmlResourceParser r5, android.content.res.Resources.Theme r6) {
        /*
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r5)
        L_0x0004:
            int r1 = r5.next()
            r2 = 2
            if (r1 == r2) goto L_0x000f
            r3 = 1
            if (r1 == r3) goto L_0x000f
            goto L_0x0004
        L_0x000f:
            if (r1 != r2) goto L_0x0016
            android.content.res.ColorStateList r4 = b(r4, r5, r0, r6)
            return r4
        L_0x0016:
            org.xmlpull.v1.XmlPullParserException r4 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r5 = "No start tag found"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: J.c.a(android.content.res.Resources, android.content.res.XmlResourceParser, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02a4  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x02b8  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0133  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList b(android.content.res.Resources r33, android.content.res.XmlResourceParser r34, android.util.AttributeSet r35, android.content.res.Resources.Theme r36) {
        /*
            r0 = r33
            r1 = r35
            r2 = r36
            java.lang.String r3 = r34.getName()
            java.lang.String r4 = "selector"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x02ff
            int r3 = r34.getDepth()
            r4 = 1
            int r3 = r3 + r4
            r5 = 20
            int[][] r6 = new int[r5][]
            int[] r5 = new int[r5]
            r7 = 0
            r8 = 0
        L_0x0020:
            int r9 = r34.next()
            if (r9 == r4) goto L_0x02ee
            int r10 = r34.getDepth()
            r11 = 3
            if (r10 >= r3) goto L_0x002f
            if (r9 == r11) goto L_0x02ee
        L_0x002f:
            r12 = 2
            if (r9 != r12) goto L_0x0040
            if (r10 > r3) goto L_0x0040
            java.lang.String r9 = r34.getName()
            java.lang.String r10 = "item"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0044
        L_0x0040:
            r31 = r3
            goto L_0x02e2
        L_0x0044:
            int[] r9 = G.a.f944a
            if (r2 != 0) goto L_0x004d
            android.content.res.TypedArray r9 = r0.obtainAttributes(r1, r9)
            goto L_0x0051
        L_0x004d:
            android.content.res.TypedArray r9 = r2.obtainStyledAttributes(r1, r9, r7, r7)
        L_0x0051:
            r10 = -1
            int r13 = r9.getResourceId(r7, r10)
            r14 = -65281(0xffffffffffff00ff, float:NaN)
            r15 = 31
            if (r13 == r10) goto L_0x0090
            java.lang.ThreadLocal r10 = f1140a
            java.lang.Object r16 = r10.get()
            android.util.TypedValue r16 = (android.util.TypedValue) r16
            if (r16 != 0) goto L_0x0070
            android.util.TypedValue r12 = new android.util.TypedValue
            r12.<init>()
            r10.set(r12)
            goto L_0x0072
        L_0x0070:
            r12 = r16
        L_0x0072:
            r0.getValue(r13, r12, r4)
            int r10 = r12.type
            r12 = 28
            if (r10 < r12) goto L_0x007e
            if (r10 > r15) goto L_0x007e
            goto L_0x0090
        L_0x007e:
            android.content.res.XmlResourceParser r10 = r0.getXml(r13)     // Catch:{ Exception -> 0x008b }
            android.content.res.ColorStateList r10 = a(r0, r10, r2)     // Catch:{ Exception -> 0x008b }
            int r10 = r10.getDefaultColor()     // Catch:{ Exception -> 0x008b }
            goto L_0x0094
        L_0x008b:
            int r10 = r9.getColor(r7, r14)
            goto L_0x0094
        L_0x0090:
            int r10 = r9.getColor(r7, r14)
        L_0x0094:
            boolean r12 = r9.hasValue(r4)
            r13 = 1065353216(0x3f800000, float:1.0)
            if (r12 == 0) goto L_0x00a1
            float r11 = r9.getFloat(r4, r13)
            goto L_0x00ae
        L_0x00a1:
            boolean r12 = r9.hasValue(r11)
            if (r12 == 0) goto L_0x00ac
            float r11 = r9.getFloat(r11, r13)
            goto L_0x00ae
        L_0x00ac:
            r11 = 1065353216(0x3f800000, float:1.0)
        L_0x00ae:
            int r12 = android.os.Build.VERSION.SDK_INT
            r14 = 4
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r12 < r15) goto L_0x00c1
            r12 = 2
            boolean r15 = r9.hasValue(r12)
            if (r15 == 0) goto L_0x00c1
            float r4 = r9.getFloat(r12, r4)
            goto L_0x00c5
        L_0x00c1:
            float r4 = r9.getFloat(r14, r4)
        L_0x00c5:
            r9.recycle()
            int r9 = r1.getAttributeCount()
            int[] r12 = new int[r9]
            r13 = 0
            r15 = 0
            r17 = 1065353216(0x3f800000, float:1.0)
        L_0x00d2:
            if (r15 >= r9) goto L_0x0101
            int r14 = r1.getAttributeNameResource(r15)
            r7 = 16843173(0x10101a5, float:2.3694738E-38)
            if (r14 == r7) goto L_0x00fa
            r7 = 16843551(0x101031f, float:2.3695797E-38)
            if (r14 == r7) goto L_0x00fa
            r7 = 2130903086(0x7f03002e, float:1.741298E38)
            if (r14 == r7) goto L_0x00fa
            r7 = 2130903663(0x7f03026f, float:1.741415E38)
            if (r14 == r7) goto L_0x00fa
            int r7 = r13 + 1
            r0 = 0
            boolean r18 = r1.getAttributeBooleanValue(r15, r0)
            if (r18 == 0) goto L_0x00f6
            goto L_0x00f7
        L_0x00f6:
            int r14 = -r14
        L_0x00f7:
            r12[r13] = r14
            r13 = r7
        L_0x00fa:
            int r15 = r15 + 1
            r0 = r33
            r7 = 0
            r14 = 4
            goto L_0x00d2
        L_0x0101:
            int[] r0 = android.util.StateSet.trimStateSet(r12, r13)
            r7 = 1120403456(0x42c80000, float:100.0)
            r9 = 0
            int r12 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r12 < 0) goto L_0x0112
            int r12 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r12 > 0) goto L_0x0112
            r12 = 1
            goto L_0x0113
        L_0x0112:
            r12 = 0
        L_0x0113:
            int r13 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r13 != 0) goto L_0x011f
            if (r12 != 0) goto L_0x011f
            r29 = r0
            r31 = r3
            goto L_0x029d
        L_0x011f:
            int r13 = android.graphics.Color.alpha(r10)
            float r13 = (float) r13
            float r13 = r13 * r11
            r11 = 1056964608(0x3f000000, float:0.5)
            float r13 = r13 + r11
            int r11 = (int) r13
            r13 = 255(0xff, float:3.57E-43)
            r14 = 0
            int r11 = com.bumptech.glide.d.k(r11, r14, r13)
            if (r12 == 0) goto L_0x0291
            J.a r10 = J.a.a(r10)
            J.s r12 = J.s.f1166k
            float r13 = r10.f1128b
            double r14 = (double) r13
            r18 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r20 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r20 < 0) goto L_0x0158
            int r14 = java.lang.Math.round(r4)
            double r14 = (double) r14
            r18 = 0
            int r20 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r20 <= 0) goto L_0x0158
            int r14 = java.lang.Math.round(r4)
            double r14 = (double) r14
            r18 = 4636737291354636288(0x4059000000000000, double:100.0)
            int r20 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r20 < 0) goto L_0x0160
        L_0x0158:
            r29 = r0
            r31 = r3
            r32 = r4
            goto L_0x028c
        L_0x0160:
            float r10 = r10.f1127a
            int r14 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r14 >= 0) goto L_0x0168
            r10 = 0
            goto L_0x016e
        L_0x0168:
            r14 = 1135869952(0x43b40000, float:360.0)
            float r10 = java.lang.Math.min(r14, r10)
        L_0x016e:
            r15 = r13
            r7 = 0
            r18 = 1
            r19 = 0
        L_0x0174:
            float r21 = r19 - r13
            float r21 = java.lang.Math.abs(r21)
            r22 = 1053609165(0x3ecccccd, float:0.4)
            int r21 = (r21 > r22 ? 1 : (r21 == r22 ? 0 : -1))
            if (r21 < 0) goto L_0x027a
            r21 = 1148846080(0x447a0000, float:1000.0)
            r22 = 1148846080(0x447a0000, float:1000.0)
            r23 = 0
            r24 = 1120403456(0x42c80000, float:100.0)
            r25 = 0
        L_0x018b:
            float r26 = r23 - r24
            float r26 = java.lang.Math.abs(r26)
            r27 = 1008981770(0x3c23d70a, float:0.01)
            r28 = 1073741824(0x40000000, float:2.0)
            int r26 = (r26 > r27 ? 1 : (r26 == r27 ? 0 : -1))
            if (r26 <= 0) goto L_0x0238
            float r26 = r24 - r23
            float r26 = r26 / r28
            r27 = 0
            float r9 = r26 + r23
            J.a r14 = J.a.c(r9, r15, r10)
            r29 = r0
            J.s r0 = J.s.f1166k
            int r0 = r14.d(r0)
            float r14 = J.b.f(r0)
            float r30 = r4 - r14
            float r30 = java.lang.Math.abs(r30)
            r31 = 1045220557(0x3e4ccccd, float:0.2)
            int r31 = (r30 > r31 ? 1 : (r30 == r31 ? 0 : -1))
            if (r31 >= 0) goto L_0x0213
            J.a r0 = J.a.a(r0)
            float r1 = r0.f1129c
            float r2 = r0.f1128b
            J.a r1 = J.a.c(r1, r2, r10)
            float r2 = r0.f1130d
            r31 = r2
            float r2 = r1.f1130d
            float r2 = r31 - r2
            r31 = r2
            float r2 = r0.f1131e
            r32 = r2
            float r2 = r1.f1131e
            float r2 = r32 - r2
            r32 = r2
            float r2 = r0.f1132f
            float r1 = r1.f1132f
            float r2 = r2 - r1
            float r1 = r31 * r31
            float r31 = r32 * r32
            float r31 = r31 + r1
            float r2 = r2 * r2
            float r2 = r2 + r31
            double r1 = (double) r2
            double r1 = java.lang.Math.sqrt(r1)
            r31 = r3
            r32 = r4
            r3 = 4603849755075763241(0x3fe428f5c28f5c29, double:0.63)
            double r1 = java.lang.Math.pow(r1, r3)
            r3 = 4609028894647239311(0x3ff68f5c28f5c28f, double:1.41)
            double r1 = r1 * r3
            float r1 = (float) r1
            int r2 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r2 > 0) goto L_0x0217
            r25 = r0
            r22 = r1
            r21 = r30
            goto L_0x0217
        L_0x0213:
            r31 = r3
            r32 = r4
        L_0x0217:
            int r0 = (r21 > r27 ? 1 : (r21 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x0222
            int r0 = (r22 > r27 ? 1 : (r22 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x0222
        L_0x021f:
            r0 = r25
            goto L_0x0241
        L_0x0222:
            int r0 = (r14 > r32 ? 1 : (r14 == r32 ? 0 : -1))
            if (r0 >= 0) goto L_0x0229
            r23 = r9
            goto L_0x022b
        L_0x0229:
            r24 = r9
        L_0x022b:
            r1 = r35
            r2 = r36
            r0 = r29
            r3 = r31
            r4 = r32
            r9 = 0
            goto L_0x018b
        L_0x0238:
            r29 = r0
            r31 = r3
            r32 = r4
            r27 = 0
            goto L_0x021f
        L_0x0241:
            if (r18 == 0) goto L_0x0260
            if (r0 == 0) goto L_0x024b
            int r0 = r0.d(r12)
        L_0x0249:
            r10 = r0
            goto L_0x0295
        L_0x024b:
            float r0 = r13 - r19
            float r0 = r0 / r28
            float r15 = r0 + r19
            r1 = r35
            r2 = r36
            r0 = r29
            r3 = r31
            r4 = r32
            r9 = 0
            r18 = 0
            goto L_0x0174
        L_0x0260:
            if (r0 != 0) goto L_0x0264
            r13 = r15
            goto L_0x0267
        L_0x0264:
            r7 = r0
            r19 = r15
        L_0x0267:
            float r0 = r13 - r19
            float r0 = r0 / r28
            float r15 = r0 + r19
            r1 = r35
            r2 = r36
            r0 = r29
            r3 = r31
            r4 = r32
            r9 = 0
            goto L_0x0174
        L_0x027a:
            r29 = r0
            r31 = r3
            r32 = r4
            if (r7 != 0) goto L_0x0287
            int r0 = J.b.e(r32)
            goto L_0x0249
        L_0x0287:
            int r0 = r7.d(r12)
            goto L_0x0249
        L_0x028c:
            int r0 = J.b.e(r32)
            goto L_0x0249
        L_0x0291:
            r29 = r0
            r31 = r3
        L_0x0295:
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r0 & r10
            int r1 = r11 << 24
            r10 = r0 | r1
        L_0x029d:
            int r0 = r8 + 1
            int r1 = r5.length
            r2 = 8
            if (r0 <= r1) goto L_0x02b3
            r1 = 4
            if (r8 > r1) goto L_0x02aa
            r1 = 8
            goto L_0x02ac
        L_0x02aa:
            int r1 = r8 * 2
        L_0x02ac:
            int[] r1 = new int[r1]
            r14 = 0
            java.lang.System.arraycopy(r5, r14, r1, r14, r8)
            r5 = r1
        L_0x02b3:
            r5[r8] = r10
            int r1 = r6.length
            if (r0 <= r1) goto L_0x02d1
            java.lang.Class r1 = r6.getClass()
            java.lang.Class r1 = r1.getComponentType()
            r3 = 4
            if (r8 > r3) goto L_0x02c4
            goto L_0x02c6
        L_0x02c4:
            int r2 = r8 * 2
        L_0x02c6:
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r14 = 0
            java.lang.System.arraycopy(r6, r14, r1, r14, r8)
            r6 = r1
        L_0x02d1:
            r6[r8] = r29
            int[][] r6 = (int[][]) r6
            r1 = r35
            r2 = r36
            r8 = r0
            r3 = r31
            r4 = 1
            r7 = 0
            r0 = r33
            goto L_0x0020
        L_0x02e2:
            r0 = r33
            r1 = r35
            r2 = r36
            r3 = r31
            r4 = 1
            r7 = 0
            goto L_0x0020
        L_0x02ee:
            int[] r0 = new int[r8]
            int[][] r1 = new int[r8][]
            r14 = 0
            java.lang.System.arraycopy(r5, r14, r0, r14, r8)
            java.lang.System.arraycopy(r6, r14, r1, r14, r8)
            android.content.res.ColorStateList r2 = new android.content.res.ColorStateList
            r2.<init>(r1, r0)
            return r2
        L_0x02ff:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r34.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid color state list tag "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: J.c.b(android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }
}
