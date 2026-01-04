package x;

public class o extends C0777d {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f7517a;

    /* renamed from: b  reason: collision with root package name */
    public final double[][] f7518b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7519c = true;

    /* renamed from: d  reason: collision with root package name */
    public final double[] f7520d;

    public o(double[] dArr, double[][] dArr2) {
        int length = dArr2[0].length;
        this.f7520d = new double[length];
        this.f7517a = dArr;
        this.f7518b = dArr2;
        if (length > 2) {
            double d3 = 0.0d;
            int i2 = 0;
            while (true) {
                double d4 = d3;
                if (i2 < dArr.length) {
                    double d5 = dArr2[i2][0];
                    if (i2 > 0) {
                        Math.hypot(d5 - d3, d5 - d4);
                    }
                    i2++;
                    d3 = d5;
                } else {
                    return;
                }
            }
        }
    }

    public final double b(double d3) {
        double[] dArr = this.f7517a;
        int length = dArr.length;
        boolean z2 = this.f7519c;
        double[][] dArr2 = this.f7518b;
        if (z2) {
            double d4 = dArr[0];
            if (d3 <= d4) {
                return (c(d4) * (d3 - d4)) + dArr2[0][0];
            }
            int i2 = length - 1;
            double d5 = dArr[i2];
            if (d3 >= d5) {
                return (c(d5) * (d3 - d5)) + dArr2[i2][0];
            }
        } else if (d3 <= dArr[0]) {
            return dArr2[0][0];
        } else {
            int i3 = length - 1;
            if (d3 >= dArr[i3]) {
                return dArr2[i3][0];
            }
        }
        int i4 = 0;
        while (i4 < length - 1) {
            double d6 = dArr[i4];
            if (d3 == d6) {
                return dArr2[i4][0];
            }
            int i5 = i4 + 1;
            double d7 = dArr[i5];
            if (d3 < d7) {
                double d8 = (d3 - d6) / (d7 - d6);
                return (dArr2[i5][0] * d8) + ((1.0d - d8) * dArr2[i4][0]);
            }
            i4 = i5;
        }
        return 0.0d;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0012, code lost:
        if (r9 >= r3) goto L_0x000a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double c(double r9) {
        /*
            r8 = this;
            double[] r0 = r8.f7517a
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x000c
        L_0x000a:
            r9 = r3
            goto L_0x0015
        L_0x000c:
            int r3 = r1 + -1
            r3 = r0[r3]
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0015
            goto L_0x000a
        L_0x0015:
            r3 = 0
        L_0x0016:
            int r4 = r1 + -1
            if (r3 >= r4) goto L_0x0034
            int r4 = r3 + 1
            r5 = r0[r4]
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 > 0) goto L_0x0032
            r9 = r0[r3]
            double r5 = r5 - r9
            double[][] r9 = r8.f7518b
            r10 = r9[r3]
            r0 = r10[r2]
            r9 = r9[r4]
            r2 = r9[r2]
            double r2 = r2 - r0
            double r2 = r2 / r5
            return r2
        L_0x0032:
            r3 = r4
            goto L_0x0016
        L_0x0034:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: x.o.c(double):double");
    }

    public final double[] d() {
        return this.f7517a;
    }

    public void getPos(double d3, double[] dArr) {
        double[] dArr2 = this.f7517a;
        int length = dArr2.length;
        double[][] dArr3 = this.f7518b;
        int i2 = 0;
        int length2 = dArr3[0].length;
        if (this.f7519c) {
            double d4 = dArr2[0];
            double[] dArr4 = this.f7520d;
            if (d3 <= d4) {
                getSlope(d4, dArr4);
                for (int i3 = 0; i3 < length2; i3++) {
                    dArr[i3] = ((d3 - dArr2[0]) * dArr4[i3]) + dArr3[0][i3];
                }
                return;
            }
            int i4 = length - 1;
            double d5 = dArr2[i4];
            if (d3 >= d5) {
                getSlope(d5, dArr4);
                while (i2 < length2) {
                    dArr[i2] = ((d3 - dArr2[i4]) * dArr4[i2]) + dArr3[i4][i2];
                    i2++;
                }
                return;
            }
        } else if (d3 <= dArr2[0]) {
            for (int i5 = 0; i5 < length2; i5++) {
                dArr[i5] = dArr3[0][i5];
            }
            return;
        } else {
            int i6 = length - 1;
            if (d3 >= dArr2[i6]) {
                while (i2 < length2) {
                    dArr[i2] = dArr3[i6][i2];
                    i2++;
                }
                return;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            if (d3 == dArr2[i7]) {
                for (int i8 = 0; i8 < length2; i8++) {
                    dArr[i8] = dArr3[i7][i8];
                }
            }
            int i9 = i7 + 1;
            double d6 = dArr2[i9];
            if (d3 < d6) {
                double d7 = dArr2[i7];
                double d8 = (d3 - d7) / (d6 - d7);
                while (i2 < length2) {
                    dArr[i2] = (dArr3[i9][i2] * d8) + ((1.0d - d8) * dArr3[i7][i2]);
                    i2++;
                }
                return;
            }
            i7 = i9;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0017, code lost:
        if (r12 >= r5) goto L_0x000f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void getSlope(double r12, double[] r14) {
        /*
            r11 = this;
            double[] r0 = r11.f7517a
            int r1 = r0.length
            double[][] r2 = r11.f7518b
            r3 = 0
            r4 = r2[r3]
            int r4 = r4.length
            r5 = r0[r3]
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 > 0) goto L_0x0011
        L_0x000f:
            r12 = r5
            goto L_0x001a
        L_0x0011:
            int r5 = r1 + -1
            r5 = r0[r5]
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x001a
            goto L_0x000f
        L_0x001a:
            r5 = 0
        L_0x001b:
            int r6 = r1 + -1
            if (r5 >= r6) goto L_0x003d
            int r6 = r5 + 1
            r7 = r0[r6]
            int r9 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r9 > 0) goto L_0x003b
            r12 = r0[r5]
            double r7 = r7 - r12
        L_0x002a:
            if (r3 >= r4) goto L_0x003d
            r12 = r2[r5]
            r0 = r12[r3]
            r12 = r2[r6]
            r9 = r12[r3]
            double r9 = r9 - r0
            double r9 = r9 / r7
            r14[r3] = r9
            int r3 = r3 + 1
            goto L_0x002a
        L_0x003b:
            r5 = r6
            goto L_0x001b
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.o.getSlope(double, double[]):void");
    }

    public void getPos(double d3, float[] fArr) {
        double[] dArr = this.f7517a;
        int length = dArr.length;
        double[][] dArr2 = this.f7518b;
        int i2 = 0;
        int length2 = dArr2[0].length;
        if (this.f7519c) {
            double d4 = dArr[0];
            double[] dArr3 = this.f7520d;
            if (d3 <= d4) {
                getSlope(d4, dArr3);
                for (int i3 = 0; i3 < length2; i3++) {
                    fArr[i3] = (float) (((d3 - dArr[0]) * dArr3[i3]) + dArr2[0][i3]);
                }
                return;
            }
            int i4 = length - 1;
            double d5 = dArr[i4];
            if (d3 >= d5) {
                getSlope(d5, dArr3);
                while (i2 < length2) {
                    fArr[i2] = (float) (((d3 - dArr[i4]) * dArr3[i2]) + dArr2[i4][i2]);
                    i2++;
                }
                return;
            }
        } else if (d3 <= dArr[0]) {
            for (int i5 = 0; i5 < length2; i5++) {
                fArr[i5] = (float) dArr2[0][i5];
            }
            return;
        } else {
            int i6 = length - 1;
            if (d3 >= dArr[i6]) {
                while (i2 < length2) {
                    fArr[i2] = (float) dArr2[i6][i2];
                    i2++;
                }
                return;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            if (d3 == dArr[i7]) {
                for (int i8 = 0; i8 < length2; i8++) {
                    fArr[i8] = (float) dArr2[i7][i8];
                }
            }
            int i9 = i7 + 1;
            double d6 = dArr[i9];
            if (d3 < d6) {
                double d7 = dArr[i7];
                double d8 = (d3 - d7) / (d6 - d7);
                while (i2 < length2) {
                    fArr[i2] = (float) ((dArr2[i9][i2] * d8) + ((1.0d - d8) * dArr2[i7][i2]));
                    i2++;
                }
                return;
            }
            i7 = i9;
        }
    }
}
