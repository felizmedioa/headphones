package K;

import android.graphics.Path;

public abstract class g {
    public static boolean a(f[] fVarArr, f[] fVarArr2) {
        if (fVarArr == null || fVarArr2 == null || fVarArr.length != fVarArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (fVarArr[i2].f1201a != fVarArr2[i2].f1201a || fVarArr[i2].f1202b.length != fVarArr2[i2].f1202b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i2) {
        if (i2 >= 0) {
            int length = fArr.length;
            if (length >= 0) {
                int min = Math.min(i2, length);
                float[] fArr2 = new float[i2];
                System.arraycopy(fArr, 0, fArr2, 0, min);
                return fArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0085, code lost:
        r13 = false;
        r15 = true;
        r16 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008f, code lost:
        r13 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0098 A[Catch:{ NumberFormatException -> 0x00ac }, LOOP:3: B:22:0x006a->B:41:0x0098, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0097 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static K.f[] c(java.lang.String r17) {
        /*
            r0 = r17
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r4 = 1
            r5 = 0
        L_0x000a:
            int r6 = r0.length()
            if (r4 >= r6) goto L_0x00e0
        L_0x0010:
            int r6 = r0.length()
            r7 = 69
            r8 = 101(0x65, float:1.42E-43)
            if (r4 >= r6) goto L_0x0036
            char r6 = r0.charAt(r4)
            int r9 = r6 + -65
            int r10 = r6 + -90
            int r10 = r10 * r9
            if (r10 <= 0) goto L_0x002e
            int r9 = r6 + -97
            int r10 = r6 + -122
            int r10 = r10 * r9
            if (r10 > 0) goto L_0x0033
        L_0x002e:
            if (r6 == r8) goto L_0x0033
            if (r6 == r7) goto L_0x0033
            goto L_0x0036
        L_0x0033:
            int r4 = r4 + 1
            goto L_0x0010
        L_0x0036:
            java.lang.String r5 = r0.substring(r5, r4)
            java.lang.String r5 = r5.trim()
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x00d9
            char r6 = r5.charAt(r2)
            r9 = 122(0x7a, float:1.71E-43)
            if (r6 == r9) goto L_0x00cb
            char r6 = r5.charAt(r2)
            r9 = 90
            if (r6 != r9) goto L_0x0056
            goto L_0x00cb
        L_0x0056:
            int r6 = r5.length()     // Catch:{ NumberFormatException -> 0x00ac }
            float[] r6 = new float[r6]     // Catch:{ NumberFormatException -> 0x00ac }
            int r9 = r5.length()     // Catch:{ NumberFormatException -> 0x00ac }
            r10 = 1
            r11 = 0
        L_0x0062:
            if (r10 >= r9) goto L_0x00b6
            r12 = r10
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
        L_0x006a:
            int r3 = r5.length()     // Catch:{ NumberFormatException -> 0x00ac }
            if (r12 >= r3) goto L_0x009c
            char r3 = r5.charAt(r12)     // Catch:{ NumberFormatException -> 0x00ac }
            r2 = 32
            if (r3 == r2) goto L_0x0093
            if (r3 == r7) goto L_0x0091
            if (r3 == r8) goto L_0x0091
            switch(r3) {
                case 44: goto L_0x0093;
                case 45: goto L_0x008a;
                case 46: goto L_0x0080;
                default: goto L_0x007f;
            }     // Catch:{ NumberFormatException -> 0x00ac }
        L_0x007f:
            goto L_0x008f
        L_0x0080:
            if (r14 != 0) goto L_0x0085
            r13 = 0
            r14 = 1
            goto L_0x0095
        L_0x0085:
            r13 = 0
            r15 = 1
            r16 = 1
            goto L_0x0095
        L_0x008a:
            if (r12 == r10) goto L_0x008f
            if (r13 != 0) goto L_0x008f
            goto L_0x0085
        L_0x008f:
            r13 = 0
            goto L_0x0095
        L_0x0091:
            r13 = 1
            goto L_0x0095
        L_0x0093:
            r13 = 0
            r15 = 1
        L_0x0095:
            if (r15 == 0) goto L_0x0098
            goto L_0x009c
        L_0x0098:
            int r12 = r12 + 1
            r2 = 0
            goto L_0x006a
        L_0x009c:
            if (r10 >= r12) goto L_0x00ae
            int r2 = r11 + 1
            java.lang.String r3 = r5.substring(r10, r12)     // Catch:{ NumberFormatException -> 0x00ac }
            float r3 = java.lang.Float.parseFloat(r3)     // Catch:{ NumberFormatException -> 0x00ac }
            r6[r11] = r3     // Catch:{ NumberFormatException -> 0x00ac }
            r11 = r2
            goto L_0x00ae
        L_0x00ac:
            r0 = move-exception
            goto L_0x00bd
        L_0x00ae:
            if (r16 == 0) goto L_0x00b3
            r10 = r12
        L_0x00b1:
            r2 = 0
            goto L_0x0062
        L_0x00b3:
            int r10 = r12 + 1
            goto L_0x00b1
        L_0x00b6:
            float[] r2 = b(r6, r11)     // Catch:{ NumberFormatException -> 0x00ac }
            r3 = r2
            r2 = 0
            goto L_0x00cd
        L_0x00bd:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "error in parsing \""
            java.lang.String r3 = "\""
            java.lang.String r2 = I.c.l(r2, r5, r3)
            r1.<init>(r2, r0)
            throw r1
        L_0x00cb:
            float[] r3 = new float[r2]
        L_0x00cd:
            char r5 = r5.charAt(r2)
            K.f r2 = new K.f
            r2.<init>(r5, r3)
            r1.add(r2)
        L_0x00d9:
            int r2 = r4 + 1
            r5 = r4
            r4 = r2
            r2 = 0
            goto L_0x000a
        L_0x00e0:
            int r4 = r4 - r5
            r2 = 1
            if (r4 != r2) goto L_0x00fa
            int r2 = r0.length()
            if (r5 >= r2) goto L_0x00fa
            char r0 = r0.charAt(r5)
            r2 = 0
            float[] r3 = new float[r2]
            K.f r4 = new K.f
            r4.<init>(r0, r3)
            r1.add(r4)
            goto L_0x00fb
        L_0x00fa:
            r2 = 0
        L_0x00fb:
            K.f[] r0 = new K.f[r2]
            java.lang.Object[] r0 = r1.toArray(r0)
            K.f[] r0 = (K.f[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K.g.c(java.lang.String):K.f[]");
    }

    public static Path d(String str) {
        Path path = new Path();
        try {
            f.nodesToPath(c(str), path);
            return path;
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing ".concat(str), e2);
        }
    }

    public static f[] e(f[] fVarArr) {
        f[] fVarArr2 = new f[fVarArr.length];
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            fVarArr2[i2] = new f(fVarArr[i2]);
        }
        return fVarArr2;
    }

    public static void interpolatePathDataNodes(f[] fVarArr, float f2, f[] fVarArr2, f[] fVarArr3) {
        if (fVarArr.length != fVarArr2.length || fVarArr2.length != fVarArr3.length) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
        } else if (a(fVarArr2, fVarArr3)) {
            for (int i2 = 0; i2 < fVarArr.length; i2++) {
                fVarArr[i2].interpolatePathDataNode(fVarArr2[i2], fVarArr3[i2], f2);
            }
        } else {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    public static void nodesToPath(f[] fVarArr, Path path) {
        int i2;
        float f2;
        float f3;
        float[] fArr;
        int i3;
        int i4;
        char c3;
        float f4;
        float f5;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        float[] fArr2;
        float f6;
        float f7;
        float f8;
        boolean z4;
        char c4;
        boolean z5;
        int i7;
        float f9;
        float f10;
        int i8;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        f[] fVarArr2 = fVarArr;
        Path path2 = path;
        float[] fArr3 = new float[6];
        int length = fVarArr2.length;
        char c5 = 0;
        char c6 = 'm';
        int i9 = 0;
        while (i9 < length) {
            f fVar = fVarArr2[i9];
            char a3 = fVar.f1201a;
            float[] c7 = fVar.f1202b;
            float f19 = fArr3[c5];
            float f20 = fArr3[1];
            float f21 = fArr3[2];
            float f22 = fArr3[3];
            float f23 = fArr3[4];
            float f24 = fArr3[5];
            switch (a3) {
                case 'A':
                case 'a':
                    i2 = 7;
                    break;
                case 'C':
                case 'c':
                    i2 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i2 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i2 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f23, f24);
                    f19 = f23;
                    f21 = f19;
                    f20 = f24;
                    f22 = f20;
                    break;
            }
            i2 = 2;
            float f25 = f20;
            float f26 = f23;
            float f27 = f24;
            float f28 = f19;
            int i10 = 0;
            while (i10 < c7.length) {
                if (a3 == 'A') {
                    i3 = i10;
                    fArr = c7;
                    float f29 = f3;
                    float f30 = f25;
                    i4 = i9;
                    c3 = a3;
                    int i11 = i3 + 5;
                    float f31 = fArr[i11];
                    int i12 = i3 + 6;
                    float f32 = fArr[i12];
                    float f33 = fArr[i3];
                    float f34 = fArr[i3 + 1];
                    float f35 = fArr[i3 + 2];
                    if (fArr[i3 + 3] != 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (fArr[i3 + 4] != 0.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    f.d(path, f29, f30, f31, f32, f33, f34, f35, z2, z3);
                    f21 = fArr[i11];
                    f4 = fArr[i12];
                    f2 = f4;
                    f5 = f21;
                } else if (a3 == 'C') {
                    i3 = i10;
                    i4 = i9;
                    c3 = a3;
                    fArr = c7;
                    int i13 = i3 + 2;
                    int i14 = i3 + 3;
                    int i15 = i3 + 4;
                    int i16 = i3 + 5;
                    path2.cubicTo(fArr[i3], fArr[i3 + 1], fArr[i13], fArr[i14], fArr[i15], fArr[i16]);
                    float f36 = fArr[i15];
                    float f37 = fArr[i16];
                    f21 = fArr[i13];
                    f2 = fArr[i14];
                    f4 = f37;
                    f5 = f36;
                } else if (a3 != 'H') {
                    if (a3 == 'Q') {
                        i5 = i10;
                        i6 = i9;
                        c3 = a3;
                        fArr2 = c7;
                        int i17 = i5 + 1;
                        int i18 = i5 + 2;
                        int i19 = i5 + 3;
                        path2.quadTo(fArr2[i5], fArr2[i17], fArr2[i18], fArr2[i19]);
                        f6 = fArr2[i5];
                        float f38 = fArr2[i17];
                        f7 = fArr2[i18];
                        f2 = f38;
                        f8 = fArr2[i19];
                    } else if (a3 == 'V') {
                        i3 = i10;
                        i4 = i9;
                        fArr = c7;
                        f5 = f3;
                        c3 = a3;
                        path2.lineTo(f5, fArr[i3]);
                        f4 = fArr[i3];
                    } else if (a3 != 'a') {
                        if (a3 == 'c') {
                            i7 = i10;
                            int i20 = i7 + 2;
                            int i21 = i7 + 3;
                            int i22 = i7 + 4;
                            int i23 = i7 + 5;
                            path2.rCubicTo(c7[i7], c7[i7 + 1], c7[i20], c7[i21], c7[i22], c7[i23]);
                            float f39 = c7[i20] + f3;
                            float f40 = f25 + c7[i21];
                            f3 += c7[i22];
                            f25 += c7[i23];
                            f21 = f39;
                            f2 = f40;
                        } else if (a3 != 'h') {
                            if (a3 != 'q') {
                                if (a3 != 'v') {
                                    if (a3 == 'L') {
                                        i3 = i10;
                                        int i24 = i3 + 1;
                                        path2.lineTo(c7[i3], c7[i24]);
                                        f5 = c7[i3];
                                        f4 = c7[i24];
                                    } else if (a3 == 'M') {
                                        i3 = i10;
                                        f5 = c7[i3];
                                        f4 = c7[i3 + 1];
                                        if (i3 > 0) {
                                            path2.lineTo(f5, f4);
                                        } else {
                                            path2.moveTo(f5, f4);
                                            f26 = f5;
                                            f27 = f4;
                                        }
                                    } else if (a3 == 'S') {
                                        i5 = i10;
                                        if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                            f3 = (f3 * 2.0f) - f21;
                                            f25 = (f25 * 2.0f) - f2;
                                        }
                                        float f41 = f3;
                                        float f42 = f25;
                                        int i25 = i5 + 1;
                                        int i26 = i5 + 2;
                                        int i27 = i5 + 3;
                                        path2.cubicTo(f41, f42, c7[i5], c7[i25], c7[i26], c7[i27]);
                                        f6 = c7[i5];
                                        float f43 = c7[i25];
                                        f7 = c7[i26];
                                        f2 = f43;
                                        f8 = c7[i27];
                                        i6 = i9;
                                        c3 = a3;
                                        fArr2 = c7;
                                    } else if (a3 == 'T') {
                                        i7 = i10;
                                        if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                            f3 = (f3 * 2.0f) - f21;
                                            f25 = (f25 * 2.0f) - f2;
                                        }
                                        float f44 = f25;
                                        int i28 = i7 + 1;
                                        path2.quadTo(f3, f44, c7[i7], c7[i28]);
                                        f2 = f44;
                                        f10 = c7[i7];
                                        f9 = c7[i28];
                                        i4 = i9;
                                        fArr = c7;
                                        f21 = f3;
                                        c3 = a3;
                                    } else if (a3 == 'l') {
                                        i7 = i10;
                                        int i29 = i7 + 1;
                                        path2.rLineTo(c7[i7], c7[i29]);
                                        f3 += c7[i7];
                                        f14 = c7[i29];
                                    } else if (a3 == 'm') {
                                        i7 = i10;
                                        float f45 = c7[i7];
                                        f3 += f45;
                                        float f46 = c7[i7 + 1];
                                        f25 += f46;
                                        if (i7 > 0) {
                                            path2.rLineTo(f45, f46);
                                        } else {
                                            path2.rMoveTo(f45, f46);
                                            fArr = c7;
                                            f10 = f3;
                                            f26 = f10;
                                            f9 = f25;
                                            f27 = f9;
                                            i4 = i9;
                                            c3 = a3;
                                        }
                                    } else if (a3 == 's') {
                                        if (c6 == 'c' || c6 == 's' || c6 == 'C' || c6 == 'S') {
                                            f15 = f25 - f2;
                                            f16 = f3 - f21;
                                        } else {
                                            f16 = 0.0f;
                                            f15 = 0.0f;
                                        }
                                        int i30 = i10 + 1;
                                        int i31 = i10 + 2;
                                        int i32 = i10 + 3;
                                        i8 = i10;
                                        path2.rCubicTo(f16, f15, c7[i10], c7[i30], c7[i31], c7[i32]);
                                        f11 = c7[i8] + f3;
                                        f12 = f25 + c7[i30];
                                        f3 += c7[i31];
                                        f13 = c7[i32];
                                    } else if (a3 != 't') {
                                        i7 = i10;
                                    } else {
                                        if (c6 == 'q' || c6 == 't' || c6 == 'Q' || c6 == 'T') {
                                            f17 = f3 - f21;
                                            f18 = f25 - f2;
                                        } else {
                                            f18 = 0.0f;
                                            f17 = 0.0f;
                                        }
                                        int i33 = i10 + 1;
                                        path2.rQuadTo(f17, f18, c7[i10], c7[i33]);
                                        float f47 = f17 + f3;
                                        float f48 = f25 + f18;
                                        f3 += c7[i10];
                                        f25 += c7[i33];
                                        f2 = f48;
                                        i7 = i10;
                                        f21 = f47;
                                    }
                                    i4 = i9;
                                    c3 = a3;
                                    fArr = c7;
                                } else {
                                    i7 = i10;
                                    path2.rLineTo(0.0f, c7[i7]);
                                    f14 = c7[i7];
                                }
                                f25 += f14;
                            } else {
                                i8 = i10;
                                int i34 = i8 + 1;
                                int i35 = i8 + 2;
                                int i36 = i8 + 3;
                                path2.rQuadTo(c7[i8], c7[i34], c7[i35], c7[i36]);
                                f11 = c7[i8] + f3;
                                f12 = f25 + c7[i34];
                                f3 += c7[i35];
                                f13 = c7[i36];
                            }
                            f25 += f13;
                            f21 = f11;
                            f2 = f12;
                        } else {
                            i7 = i10;
                            path2.rLineTo(c7[i7], 0.0f);
                            f3 += c7[i7];
                        }
                        fArr = c7;
                        f10 = f3;
                        f9 = f25;
                        i4 = i9;
                        c3 = a3;
                    } else {
                        i3 = i10;
                        int i37 = i3 + 5;
                        float f49 = c7[i37] + f3;
                        int i38 = i3 + 6;
                        float f50 = c7[i38] + f25;
                        float f51 = c7[i3];
                        float f52 = c7[i3 + 1];
                        float f53 = c7[i3 + 2];
                        if (c7[i3 + 3] != 0.0f) {
                            c4 = a3;
                            z4 = true;
                        } else {
                            c4 = a3;
                            z4 = false;
                        }
                        fArr = c7;
                        if (c7[i3 + 4] != 0.0f) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        float f54 = f3;
                        c3 = c4;
                        float f55 = f54;
                        float f56 = f25;
                        i4 = i9;
                        f.d(path, f55, f56, f49, f50, f51, f52, f53, z4, z5);
                        f5 = f55 + fArr[i37];
                        f4 = f56 + fArr[i38];
                        f21 = f5;
                        f2 = f4;
                    }
                    f21 = f6;
                    f5 = f7;
                } else {
                    i3 = i10;
                    c3 = a3;
                    fArr = c7;
                    f4 = f25;
                    i4 = i9;
                    path2.lineTo(fArr[i3], f4);
                    f5 = fArr[i3];
                }
                a3 = c3;
                i9 = i4;
                c7 = fArr;
                f28 = f5;
                f25 = f4;
                c6 = a3;
                i10 = i3 + i2;
                path2 = path;
            }
            fArr3[0] = f3;
            fArr3[1] = f25;
            fArr3[2] = f21;
            fArr3[3] = f2;
            fArr3[4] = f26;
            fArr3[5] = f27;
            c6 = fVar.f1201a;
            i9++;
            path2 = path;
            c5 = 0;
        }
    }

    public static void updateNodes(f[] fVarArr, f[] fVarArr2) {
        for (int i2 = 0; i2 < fVarArr2.length; i2++) {
            fVarArr[i2].f1201a = fVarArr2[i2].f1201a;
            for (int i3 = 0; i3 < fVarArr2[i2].f1202b.length; i3++) {
                fVarArr[i2].f1202b[i3] = fVarArr2[i2].f1202b[i3];
            }
        }
    }
}
