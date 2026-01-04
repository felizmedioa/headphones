package x;

import java.lang.reflect.Array;

public class p extends C0777d {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f7521a;

    /* renamed from: b  reason: collision with root package name */
    public final double[][] f7522b;

    /* renamed from: c  reason: collision with root package name */
    public final double[][] f7523c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f7524d = true;

    /* renamed from: e  reason: collision with root package name */
    public final double[] f7525e;

    public p(double[] dArr, double[][] dArr2) {
        double[] dArr3 = dArr;
        double[][] dArr4 = dArr2;
        int length = dArr3.length;
        int length2 = dArr4[0].length;
        this.f7525e = new double[length2];
        int i2 = length - 1;
        int[] iArr = new int[2];
        iArr[1] = length2;
        iArr[0] = i2;
        Class cls = Double.TYPE;
        double[][] dArr5 = (double[][]) Array.newInstance(cls, iArr);
        int[] iArr2 = new int[2];
        iArr2[1] = length2;
        iArr2[0] = length;
        double[][] dArr6 = (double[][]) Array.newInstance(cls, iArr2);
        for (int i3 = 0; i3 < length2; i3++) {
            int i4 = 0;
            while (i4 < i2) {
                int i5 = i4 + 1;
                double d3 = dArr3[i5] - dArr3[i4];
                double[] dArr7 = dArr5[i4];
                double d4 = (dArr4[i5][i3] - dArr4[i4][i3]) / d3;
                dArr7[i3] = d4;
                if (i4 == 0) {
                    dArr6[i4][i3] = d4;
                } else {
                    dArr6[i4][i3] = (dArr5[i4 - 1][i3] + d4) * 0.5d;
                }
                i4 = i5;
            }
            dArr6[i2][i3] = dArr5[length - 2][i3];
        }
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < length2; i7++) {
                double d5 = dArr5[i6][i7];
                if (d5 == 0.0d) {
                    dArr6[i6][i7] = 0.0d;
                    dArr6[i6 + 1][i7] = 0.0d;
                } else {
                    double d6 = dArr6[i6][i7] / d5;
                    int i8 = i6 + 1;
                    double d7 = dArr6[i8][i7] / d5;
                    double hypot = Math.hypot(d6, d7);
                    if (hypot > 9.0d) {
                        double d8 = 3.0d / hypot;
                        double[] dArr8 = dArr6[i6];
                        double[] dArr9 = dArr5[i6];
                        dArr8[i7] = d6 * d8 * dArr9[i7];
                        dArr6[i8][i7] = d8 * d7 * dArr9[i7];
                    }
                }
            }
        }
        this.f7521a = dArr3;
        this.f7522b = dArr4;
        this.f7523c = dArr6;
    }

    public static double e(double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d4 * d4;
        double d10 = d4 * 6.0d;
        double d11 = 6.0d * d9 * d5;
        double d12 = 3.0d * d3;
        double d13 = d12 * d8 * d9;
        return (d3 * d7) + (((((d12 * d7) * d9) + (d13 + ((d11 + ((d10 * d6) + ((-6.0d * d9) * d6))) - (d10 * d5)))) - (((2.0d * d3) * d8) * d4)) - (((4.0d * d3) * d7) * d4));
    }

    public static double f(double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d4 * d4;
        double d10 = d9 * d4;
        double d11 = 3.0d * d9;
        double d12 = d11 * d6;
        double d13 = d3 * d8;
        double d14 = d13 * d10;
        double d15 = d3 * d7;
        return (d15 * d4) + ((((d10 * d15) + (d14 + (((((d10 * 2.0d) * d5) + (d12 + ((-2.0d * d10) * d6))) - (d11 * d5)) + d5))) - (d13 * d9)) - (((d3 * 2.0d) * d7) * d9));
    }

    public final double b(double d3) {
        double d4;
        double d5;
        double c3;
        double[] dArr = this.f7521a;
        int length = dArr.length;
        boolean z2 = this.f7524d;
        double[][] dArr2 = this.f7522b;
        if (z2) {
            double d6 = dArr[0];
            if (d3 <= d6) {
                d4 = dArr2[0][0];
                d5 = d3 - d6;
                c3 = c(d6);
            } else {
                int i2 = length - 1;
                double d7 = dArr[i2];
                if (d3 >= d7) {
                    d4 = dArr2[i2][0];
                    d5 = d3 - d7;
                    c3 = c(d7);
                }
            }
            return (c3 * d5) + d4;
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
            double d8 = dArr[i4];
            if (d3 == d8) {
                return dArr2[i4][0];
            }
            int i5 = i4 + 1;
            double d9 = dArr[i5];
            if (d3 < d9) {
                double d10 = d9 - d8;
                double d11 = (d3 - d8) / d10;
                double d12 = dArr2[i4][0];
                double d13 = dArr2[i5][0];
                double[][] dArr3 = this.f7523c;
                return f(d10, d11, d12, d13, dArr3[i4][0], dArr3[i5][0]);
            }
            i4 = i5;
        }
        return 0.0d;
    }

    public final double c(double d3) {
        double[] dArr = this.f7521a;
        int length = dArr.length;
        double d4 = dArr[0];
        if (d3 >= d4) {
            d4 = dArr[length - 1];
            if (d3 < d4) {
                d4 = d3;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d5 = dArr[i3];
            if (d4 <= d5) {
                double d6 = dArr[i2];
                double d7 = d5 - d6;
                double[][] dArr2 = this.f7522b;
                double d8 = dArr2[i2][0];
                double d9 = dArr2[i3][0];
                double[][] dArr3 = this.f7523c;
                return e(d7, (d4 - d6) / d7, d8, d9, dArr3[i2][0], dArr3[i3][0]) / d7;
            }
            i2 = i3;
        }
        return 0.0d;
    }

    public final double[] d() {
        return this.f7521a;
    }

    public void getPos(double d3, double[] dArr) {
        double[] dArr2 = this.f7521a;
        int length = dArr2.length;
        double[][] dArr3 = this.f7522b;
        int i2 = 0;
        int length2 = dArr3[0].length;
        if (this.f7524d) {
            double d4 = dArr2[0];
            double[] dArr4 = this.f7525e;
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
                double d8 = d6 - d7;
                double d9 = (d3 - d7) / d8;
                while (i2 < length2) {
                    double d10 = dArr3[i7][i2];
                    double d11 = dArr3[i9][i2];
                    double[][] dArr5 = this.f7523c;
                    dArr[i2] = f(d8, d9, d10, d11, dArr5[i7][i2], dArr5[i9][i2]);
                    i2++;
                }
                return;
            }
            i7 = i9;
        }
    }

    public void getSlope(double d3, double[] dArr) {
        double[] dArr2 = this.f7521a;
        int length = dArr2.length;
        double[][] dArr3 = this.f7522b;
        int length2 = dArr3[0].length;
        double d4 = dArr2[0];
        if (d3 > d4) {
            d4 = dArr2[length - 1];
            if (d3 < d4) {
                d4 = d3;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d5 = dArr2[i3];
            if (d4 <= d5) {
                double d6 = dArr2[i2];
                double d7 = d5 - d6;
                double d8 = (d4 - d6) / d7;
                for (int i4 = 0; i4 < length2; i4++) {
                    double d9 = dArr3[i2][i4];
                    double d10 = dArr3[i3][i4];
                    double[][] dArr4 = this.f7523c;
                    dArr[i4] = e(d7, d8, d9, d10, dArr4[i2][i4], dArr4[i3][i4]) / d7;
                }
                return;
            }
            i2 = i3;
        }
    }

    public void getPos(double d3, float[] fArr) {
        double[] dArr = this.f7521a;
        int length = dArr.length;
        double[][] dArr2 = this.f7522b;
        int i2 = 0;
        int length2 = dArr2[0].length;
        if (this.f7524d) {
            double d4 = dArr[0];
            double[] dArr3 = this.f7525e;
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
                double d8 = d6 - d7;
                double d9 = (d3 - d7) / d8;
                while (i2 < length2) {
                    double d10 = dArr2[i7][i2];
                    double d11 = dArr2[i9][i2];
                    double[][] dArr4 = this.f7523c;
                    fArr[i2] = (float) f(d8, d9, d10, d11, dArr4[i7][i2], dArr4[i9][i2]);
                    i2++;
                }
                return;
            }
            i7 = i9;
        }
    }
}
