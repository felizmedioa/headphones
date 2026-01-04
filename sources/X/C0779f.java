package x;

/* renamed from: x.f  reason: case insensitive filesystem */
public class C0779f {

    /* renamed from: b  reason: collision with root package name */
    public static final C0779f f7486b = new C0779f();

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f7487c = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: a  reason: collision with root package name */
    public String f7488a = "identity";

    /* JADX WARNING: type inference failed for: r1v21, types: [x.f, x.s] */
    /* JADX WARNING: type inference failed for: r6v4, types: [x.w, x.f] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x015d, code lost:
        if (r0.equals("linear") == false) goto L_0x013f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static x.C0779f c(java.lang.String r21) {
        /*
            r0 = r21
            r1 = 3
            r2 = -1
            r3 = 0
            r4 = 2
            r5 = 1
            if (r0 != 0) goto L_0x000b
            r0 = 0
            return r0
        L_0x000b:
            java.lang.String r6 = "cubic"
            boolean r6 = r0.startsWith(r6)
            if (r6 == 0) goto L_0x0019
            x.e r1 = new x.e
            r1.<init>(r0)
            return r1
        L_0x0019:
            java.lang.String r6 = "spline"
            boolean r6 = r0.startsWith(r6)
            r7 = 44
            r8 = 40
            if (r6 == 0) goto L_0x00fa
            x.w r6 = new x.w
            r6.<init>()
            r6.f7488a = r0
            int r9 = r0.length()
            int r9 = r9 / r4
            double[] r9 = new double[r9]
            int r8 = r0.indexOf(r8)
            int r8 = r8 + r5
            int r10 = r0.indexOf(r7, r8)
            r11 = 0
        L_0x003d:
            if (r10 == r2) goto L_0x0057
            java.lang.String r8 = r0.substring(r8, r10)
            java.lang.String r8 = r8.trim()
            int r12 = r11 + 1
            double r13 = java.lang.Double.parseDouble(r8)
            r9[r11] = r13
            int r8 = r10 + 1
            int r10 = r0.indexOf(r7, r8)
            r11 = r12
            goto L_0x003d
        L_0x0057:
            r2 = 41
            int r2 = r0.indexOf(r2, r8)
            java.lang.String r0 = r0.substring(r8, r2)
            java.lang.String r0 = r0.trim()
            int r2 = r11 + 1
            double r7 = java.lang.Double.parseDouble(r0)
            r9[r11] = r7
            double[] r0 = java.util.Arrays.copyOf(r9, r2)
            int r2 = r0.length
            int r2 = r2 * 3
            int r2 = r2 - r4
            int r1 = r0.length
            int r1 = r1 - r5
            double r7 = (double) r1
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r9 / r7
            int[] r11 = new int[r4]
            r11[r5] = r5
            r11[r3] = r2
            java.lang.Class r12 = java.lang.Double.TYPE
            java.lang.Object r11 = java.lang.reflect.Array.newInstance(r12, r11)
            double[][] r11 = (double[][]) r11
            double[] r2 = new double[r2]
            r12 = 0
        L_0x008d:
            int r13 = r0.length
            if (r12 >= r13) goto L_0x00c2
            r13 = r0[r12]
            int r15 = r12 + r1
            r16 = r11[r15]
            r16[r3] = r13
            r16 = 0
            r17 = 2
            double r3 = (double) r12
            double r3 = r3 * r7
            r2[r15] = r3
            if (r12 <= 0) goto L_0x00be
            int r15 = r1 * 2
            int r15 = r15 + r12
            r18 = r11[r15]
            double r19 = r13 + r9
            r18[r16] = r19
            double r18 = r3 + r9
            r2[r15] = r18
            int r15 = r12 + -1
            r18 = r11[r15]
            double r13 = r13 - r9
            double r13 = r13 - r7
            r18[r16] = r13
            r13 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r3 = r3 + r13
            double r3 = r3 - r7
            r2[r15] = r3
        L_0x00be:
            int r12 = r12 + r5
            r3 = 0
            r4 = 2
            goto L_0x008d
        L_0x00c2:
            x.p r0 = new x.p
            r0.<init>(r2, r11)
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = " 0 "
            r2.<init>(r3)
            r3 = 0
            double r3 = r0.b(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = " 1 "
            r2.<init>(r3)
            double r3 = r0.b(r9)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            r6.f7553d = r0
            return r6
        L_0x00fa:
            r16 = 0
            r17 = 2
            java.lang.String r3 = "Schlick"
            boolean r3 = r0.startsWith(r3)
            if (r3 == 0) goto L_0x0138
            x.s r1 = new x.s
            r1.<init>()
            r1.f7488a = r0
            int r2 = r0.indexOf(r8)
            int r3 = r0.indexOf(r7, r2)
            int r2 = r2 + r5
            java.lang.String r2 = r0.substring(r2, r3)
            java.lang.String r2 = r2.trim()
            double r8 = java.lang.Double.parseDouble(r2)
            r1.f7535d = r8
            int r3 = r3 + r5
            int r2 = r0.indexOf(r7, r3)
            java.lang.String r0 = r0.substring(r3, r2)
            java.lang.String r0 = r0.trim()
            double r2 = java.lang.Double.parseDouble(r0)
            r1.f7536e = r2
            return r1
        L_0x0138:
            int r3 = r0.hashCode()
            switch(r3) {
                case -1354466595: goto L_0x0176;
                case -1263948740: goto L_0x016b;
                case -1197605014: goto L_0x0160;
                case -1102672091: goto L_0x0157;
                case -749065269: goto L_0x014c;
                case 1312628413: goto L_0x0141;
                default: goto L_0x013f;
            }
        L_0x013f:
            r1 = -1
            goto L_0x0180
        L_0x0141:
            java.lang.String r1 = "standard"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x014a
            goto L_0x013f
        L_0x014a:
            r1 = 5
            goto L_0x0180
        L_0x014c:
            java.lang.String r1 = "overshoot"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0155
            goto L_0x013f
        L_0x0155:
            r1 = 4
            goto L_0x0180
        L_0x0157:
            java.lang.String r3 = "linear"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0180
            goto L_0x013f
        L_0x0160:
            java.lang.String r1 = "anticipate"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0169
            goto L_0x013f
        L_0x0169:
            r1 = 2
            goto L_0x0180
        L_0x016b:
            java.lang.String r1 = "decelerate"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0174
            goto L_0x013f
        L_0x0174:
            r1 = 1
            goto L_0x0180
        L_0x0176:
            java.lang.String r1 = "accelerate"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x017f
            goto L_0x013f
        L_0x017f:
            r1 = 0
        L_0x0180:
            switch(r1) {
                case 0: goto L_0x01c7;
                case 1: goto L_0x01bf;
                case 2: goto L_0x01b7;
                case 3: goto L_0x01af;
                case 4: goto L_0x01a7;
                case 5: goto L_0x019f;
                default: goto L_0x0183;
            }
        L_0x0183:
            java.io.PrintStream r0 = java.lang.System.err
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or "
            r1.<init>(r2)
            java.lang.String[] r2 = f7487c
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
            x.f r0 = f7486b
            return r0
        L_0x019f:
            x.e r0 = new x.e
            java.lang.String r1 = "cubic(0.4, 0.0, 0.2, 1)"
            r0.<init>(r1)
            return r0
        L_0x01a7:
            x.e r0 = new x.e
            java.lang.String r1 = "cubic(0.34, 1.56, 0.64, 1)"
            r0.<init>(r1)
            return r0
        L_0x01af:
            x.e r0 = new x.e
            java.lang.String r1 = "cubic(1, 1, 0, 0)"
            r0.<init>(r1)
            return r0
        L_0x01b7:
            x.e r0 = new x.e
            java.lang.String r1 = "cubic(0.36, 0, 0.66, -0.56)"
            r0.<init>(r1)
            return r0
        L_0x01bf:
            x.e r0 = new x.e
            java.lang.String r1 = "cubic(0.0, 0.0, 0.2, 0.95)"
            r0.<init>(r1)
            return r0
        L_0x01c7:
            x.e r0 = new x.e
            java.lang.String r1 = "cubic(0.4, 0.05, 0.8, 0.7)"
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x.C0779f.c(java.lang.String):x.f");
    }

    public double b(double d3) {
        return 1.0d;
    }

    public final String toString() {
        return this.f7488a;
    }

    public double a(double d3) {
        return d3;
    }
}
