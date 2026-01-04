package K;

import android.graphics.Color;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f1194a = new ThreadLocal();

    public static void LABToXYZ(double d3, double d4, double d5, double[] dArr) {
        double d6;
        double d7 = (d3 + 16.0d) / 116.0d;
        double d8 = (d4 / 500.0d) + d7;
        double d9 = d7 - (d5 / 200.0d);
        double pow = Math.pow(d8, 3.0d);
        if (pow <= 0.008856d) {
            pow = ((d8 * 116.0d) - 16.0d) / 903.3d;
        }
        if (d3 > 7.9996247999999985d) {
            d6 = Math.pow(d7, 3.0d);
        } else {
            d6 = d3 / 903.3d;
        }
        double pow2 = Math.pow(d9, 3.0d);
        if (pow2 <= 0.008856d) {
            pow2 = ((d9 * 116.0d) - 16.0d) / 903.3d;
        }
        dArr[0] = pow * 95.047d;
        dArr[1] = d6 * 100.0d;
        dArr[2] = pow2 * 108.883d;
    }

    public static void RGBToHSL(int i2, int i3, int i4, float[] fArr) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6 = ((float) i2) / 255.0f;
        float f7 = ((float) i3) / 255.0f;
        float f8 = ((float) i4) / 255.0f;
        float max = Math.max(f6, Math.max(f7, f8));
        float min = Math.min(f6, Math.min(f7, f8));
        float f9 = max - min;
        float f10 = (max + min) / 2.0f;
        float f11 = 0.0f;
        if (max == min) {
            f2 = 0.0f;
            f3 = 0.0f;
        } else {
            if (max == f6) {
                f2 = ((f7 - f8) / f9) % 6.0f;
            } else if (max == f7) {
                f2 = ((f8 - f6) / f9) + 2.0f;
            } else {
                f2 = 4.0f + ((f6 - f7) / f9);
            }
            f3 = f9 / (1.0f - Math.abs((2.0f * f10) - 1.0f));
        }
        float f12 = (f2 * 60.0f) % 360.0f;
        if (f12 < 0.0f) {
            f12 += 360.0f;
        }
        if (f12 < 0.0f) {
            f4 = 0.0f;
        } else {
            f4 = Math.min(f12, 360.0f);
        }
        fArr[0] = f4;
        if (f3 < 0.0f) {
            f5 = 0.0f;
        } else {
            f5 = Math.min(f3, 1.0f);
        }
        fArr[1] = f5;
        if (f10 >= 0.0f) {
            f11 = Math.min(f10, 1.0f);
        }
        fArr[2] = f11;
    }

    public static void RGBToLAB(int i2, int i3, int i4, double[] dArr) {
        RGBToXYZ(i2, i3, i4, dArr);
        XYZToLAB(dArr[0], dArr[1], dArr[2], dArr);
    }

    public static void RGBToXYZ(int i2, int i3, int i4, double[] dArr) {
        double pow;
        double pow2;
        double d3;
        double[] dArr2 = dArr;
        if (dArr2.length == 3) {
            double d4 = ((double) i2) / 255.0d;
            if (d4 < 0.04045d) {
                pow = d4 / 12.92d;
            } else {
                pow = Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
            }
            double d5 = ((double) i3) / 255.0d;
            if (d5 < 0.04045d) {
                pow2 = d5 / 12.92d;
            } else {
                pow2 = Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
            }
            double d6 = ((double) i4) / 255.0d;
            if (d6 < 0.04045d) {
                d3 = d6 / 12.92d;
            } else {
                d3 = Math.pow((d6 + 0.055d) / 1.055d, 2.4d);
            }
            dArr2[0] = ((0.1805d * d3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
            dArr2[1] = ((0.0722d * d3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
            double d7 = d3 * 0.9505d;
            dArr2[2] = (d7 + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
            return;
        }
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    public static void XYZToLAB(double d3, double d4, double d5, double[] dArr) {
        if (dArr.length == 3) {
            double d6 = d(d3 / 95.047d);
            double d7 = d(d4 / 100.0d);
            double d8 = d(d5 / 108.883d);
            dArr[0] = Math.max(0.0d, (116.0d * d7) - 16.0d);
            dArr[1] = (d6 - d7) * 500.0d;
            dArr[2] = (d7 - d8) * 200.0d;
            return;
        }
        throw new IllegalArgumentException("outLab must have a length of 3.");
    }

    public static int a(double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        int i2;
        int i3;
        double d9 = ((-0.4986d * d5) + ((-1.5372d * d4) + (3.2406d * d3))) / 100.0d;
        double d10 = ((0.0415d * d5) + ((1.8758d * d4) + (-0.9689d * d3))) / 100.0d;
        double d11 = ((1.057d * d5) + ((-0.204d * d4) + (0.0557d * d3))) / 100.0d;
        if (d9 > 0.0031308d) {
            d6 = (Math.pow(d9, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d6 = d9 * 12.92d;
        }
        if (d10 > 0.0031308d) {
            d7 = (Math.pow(d10, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d7 = d10 * 12.92d;
        }
        if (d11 > 0.0031308d) {
            d8 = (Math.pow(d11, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d8 = 12.92d * d11;
        }
        int round = (int) Math.round(d6 * 255.0d);
        int i4 = 0;
        if (round < 0) {
            i2 = 0;
        } else {
            i2 = Math.min(round, 255);
        }
        int round2 = (int) Math.round(d7 * 255.0d);
        if (round2 < 0) {
            i3 = 0;
        } else {
            i3 = Math.min(round2, 255);
        }
        int round3 = (int) Math.round(d8 * 255.0d);
        if (round3 >= 0) {
            i4 = Math.min(round3, 255);
        }
        return Color.rgb(i2, i3, i4);
    }

    public static int b(int i2, int i3) {
        int alpha = Color.alpha(i3);
        int alpha2 = Color.alpha(i2);
        int i4 = 255 - (((255 - alpha2) * (255 - alpha)) / 255);
        return Color.argb(i4, c(Color.red(i2), alpha2, Color.red(i3), alpha, i4), c(Color.green(i2), alpha2, Color.green(i3), alpha, i4), c(Color.blue(i2), alpha2, Color.blue(i3), alpha, i4));
    }

    public static void blendHSL(float[] fArr, float[] fArr2, float f2, float[] fArr3) {
        if (fArr3.length == 3) {
            float f3 = 1.0f - f2;
            float f4 = fArr[0];
            float f5 = fArr2[0];
            if (Math.abs(f5 - f4) > 180.0f) {
                if (f5 > f4) {
                    f4 += 360.0f;
                } else {
                    f5 += 360.0f;
                }
            }
            fArr3[0] = (((f5 - f4) * f2) + f4) % 360.0f;
            fArr3[1] = (fArr2[1] * f2) + (fArr[1] * f3);
            fArr3[2] = (fArr2[2] * f2) + (fArr[2] * f3);
            return;
        }
        throw new IllegalArgumentException("result must have a length of 3.");
    }

    public static void blendLAB(double[] dArr, double[] dArr2, double d3, double[] dArr3) {
        if (dArr3.length == 3) {
            double d4 = 1.0d - d3;
            dArr3[0] = (dArr2[0] * d3) + (dArr[0] * d4);
            dArr3[1] = (dArr2[1] * d3) + (dArr[1] * d4);
            dArr3[2] = (dArr2[2] * d3) + (dArr[2] * d4);
            return;
        }
        throw new IllegalArgumentException("outResult must have a length of 3.");
    }

    public static int c(int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        return (((255 - i3) * (i4 * i5)) + ((i2 * 255) * i3)) / (i6 * 255);
    }

    public static void colorToHSL(int i2, float[] fArr) {
        RGBToHSL(Color.red(i2), Color.green(i2), Color.blue(i2), fArr);
    }

    public static void colorToLAB(int i2, double[] dArr) {
        RGBToLAB(Color.red(i2), Color.green(i2), Color.blue(i2), dArr);
    }

    public static void colorToM3HCT(int i2, float[] fArr) {
        J.a.getM3HCTfromColor(i2, fArr);
    }

    public static void colorToXYZ(int i2, double[] dArr) {
        RGBToXYZ(Color.red(i2), Color.green(i2), Color.blue(i2), dArr);
    }

    public static double d(double d3) {
        if (d3 > 0.008856d) {
            return Math.pow(d3, 0.3333333333333333d);
        }
        return ((d3 * 903.3d) + 16.0d) / 116.0d;
    }

    public static int e(int i2, int i3) {
        if (i3 >= 0 && i3 <= 255) {
            return (i2 & 16777215) | (i3 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }
}
