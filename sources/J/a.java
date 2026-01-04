package J;

import android.graphics.Color;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final float f1127a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1128b;

    /* renamed from: c  reason: collision with root package name */
    public final float f1129c;

    /* renamed from: d  reason: collision with root package name */
    public final float f1130d;

    /* renamed from: e  reason: collision with root package name */
    public final float f1131e;

    /* renamed from: f  reason: collision with root package name */
    public final float f1132f;

    public a(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f1127a = f2;
        this.f1128b = f3;
        this.f1129c = f4;
        this.f1130d = f5;
        this.f1131e = f6;
        this.f1132f = f7;
    }

    public static a a(int i2) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        b(i2, s.f1166k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[4], fArr[5], fArr[6]);
    }

    public static void b(int i2, s sVar, float[] fArr, float[] fArr2) {
        float f2;
        s sVar2 = sVar;
        float g2 = b.g(Color.red(i2));
        float g3 = b.g(Color.green(i2));
        float g4 = b.g(Color.blue(i2));
        float[][] fArr3 = b.f1136d;
        float[] fArr4 = fArr3[0];
        float f3 = fArr4[1] * g3;
        float f4 = (fArr4[2] * g4) + f3 + (fArr4[0] * g2);
        fArr2[0] = f4;
        float[] fArr5 = fArr3[1];
        float f5 = fArr5[1] * g3;
        float f6 = (fArr5[2] * g4) + f5 + (fArr5[0] * g2);
        fArr2[1] = f6;
        float[] fArr6 = fArr3[2];
        float f7 = (g4 * fArr6[2]) + (g3 * fArr6[1]) + (g2 * fArr6[0]);
        fArr2[2] = f7;
        float[][] fArr7 = b.f1133a;
        float[] fArr8 = fArr7[0];
        float f8 = fArr8[1] * f6;
        float f9 = (fArr8[2] * f7) + f8 + (fArr8[0] * f4);
        float[] fArr9 = fArr7[1];
        float f10 = fArr9[1] * f6;
        float f11 = fArr9[2] * f7;
        float[] fArr10 = fArr7[2];
        float f12 = f4 * fArr10[0];
        float f13 = f7 * fArr10[2];
        float[] fArr11 = sVar2.f1173g;
        float f14 = fArr11[0] * f9;
        float f15 = fArr11[1] * (f11 + f10 + (fArr9[0] * f4));
        float f16 = fArr11[2] * (f13 + (f6 * fArr10[1]) + f12);
        float abs = Math.abs(f14);
        float f17 = sVar2.h;
        float pow = (float) Math.pow(((double) (abs * f17)) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow(((double) (Math.abs(f15) * f17)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow(((double) (Math.abs(f16) * f17)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f14) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f15) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f16) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d3 = (double) signum3;
        float f18 = ((float) (((((double) signum2) * -12.0d) + (((double) signum) * 11.0d)) + d3)) / 11.0f;
        float f19 = ((float) (((double) (signum + signum2)) - (d3 * 2.0d))) / 9.0f;
        float f20 = signum2 * 20.0f;
        float f21 = ((21.0f * signum3) + ((signum * 20.0f) + f20)) / 20.0f;
        float f22 = (((signum * 40.0f) + f20) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2((double) f19, (double) f18)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f23 = (3.1415927f * atan2) / 180.0f;
        float f24 = f22 * sVar2.f1168b;
        float f25 = sVar2.f1167a;
        float f26 = f21;
        double d4 = (double) (f24 / f25);
        float f27 = sVar2.f1175j;
        float f28 = sVar2.f1170d;
        float pow4 = ((float) Math.pow(d4, (double) (f27 * f28))) * 100.0f;
        float f29 = f25 + 4.0f;
        float f30 = sVar2.f1174i;
        float sqrt = (4.0f / f28) * ((float) Math.sqrt((double) (pow4 / 100.0f))) * f29 * f30;
        if (((double) atan2) < 20.14d) {
            f2 = 360.0f + atan2;
        } else {
            f2 = atan2;
        }
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, (double) sVar2.f1172f), 0.73d)) * ((float) Math.pow((double) ((((((((float) (Math.cos(((((double) f2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * sVar2.f1171e) * sVar2.f1169c) * ((float) Math.sqrt((double) ((f19 * f19) + (f18 * f18))))) / (0.305f + f26)), 0.9d));
        float sqrt2 = ((float) Math.sqrt(((double) pow4) / 100.0d)) * pow5;
        float f31 = f30 * sqrt2;
        float sqrt3 = ((float) Math.sqrt((double) ((pow5 * f28) / f29))) * 50.0f;
        float f32 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((double) ((0.0228f * f31) + 1.0f))) * 43.85965f;
        double d5 = (double) f23;
        float cos = ((float) Math.cos(d5)) * log;
        float sin = log * ((float) Math.sin(d5));
        fArr2[0] = atan2;
        fArr2[1] = sqrt2;
        if (fArr != null) {
            fArr[0] = pow4;
            fArr[1] = sqrt;
            fArr[2] = f31;
            fArr[3] = sqrt3;
            fArr[4] = f32;
            fArr[5] = cos;
            fArr[6] = sin;
        }
    }

    public static a c(float f2, float f3, float f4) {
        s sVar = s.f1166k;
        float f5 = sVar.f1170d;
        double d3 = ((double) f2) / 100.0d;
        Math.sqrt(d3);
        Math.sqrt((double) (((f3 / ((float) Math.sqrt(d3))) * sVar.f1170d) / (sVar.f1167a + 4.0f)));
        float f6 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float log = ((float) Math.log((((double) (sVar.f1174i * f3)) * 0.0228d) + 1.0d)) * 43.85965f;
        double d4 = (double) ((3.1415927f * f4) / 180.0f);
        return new a(f4, f3, f2, f6, log * ((float) Math.cos(d4)), log * ((float) Math.sin(d4)));
    }

    public static void getM3HCTfromColor(int i2, float[] fArr) {
        b(i2, s.f1166k, (float[]) null, fArr);
        fArr[2] = b.f(i2);
    }

    public final int d(s sVar) {
        float f2;
        s sVar2 = sVar;
        float f3 = this.f1128b;
        float f4 = this.f1129c;
        if (((double) f3) != 0.0d) {
            double d3 = (double) f4;
            if (d3 != 0.0d) {
                f2 = f3 / ((float) Math.sqrt(d3 / 100.0d));
                float pow = (float) Math.pow(((double) f2) / Math.pow(1.64d - Math.pow(0.29d, (double) sVar2.f1172f), 0.73d), 1.1111111111111112d);
                double d4 = (double) ((this.f1127a * 3.1415927f) / 180.0f);
                float pow2 = sVar2.f1167a * ((float) Math.pow(((double) f4) / 100.0d, (1.0d / ((double) sVar2.f1170d)) / ((double) sVar2.f1175j)));
                float cos = ((float) (Math.cos(2.0d + d4) + 3.8d)) * 0.25f * 3846.1538f * sVar2.f1171e * sVar2.f1169c;
                float f5 = pow2 / sVar2.f1168b;
                float sin = (float) Math.sin(d4);
                float cos2 = (float) Math.cos(d4);
                float f6 = 11.0f * pow * cos2;
                float f7 = (((0.305f + f5) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (f6 + (cos * 23.0f)));
                float f8 = cos2 * f7;
                float f9 = f7 * sin;
                float f10 = f5 * 460.0f;
                float f11 = ((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f;
                float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
                float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
                float signum = Math.signum(f11);
                float f14 = 100.0f / sVar2.h;
                float pow3 = signum * f14 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11))))), 2.380952380952381d));
                float signum2 = Math.signum(f12) * f14 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12))))), 2.380952380952381d));
                float[] fArr = sVar2.f1173g;
                float f15 = pow3 / fArr[0];
                float f16 = signum2 / fArr[1];
                float signum3 = ((Math.signum(f13) * f14) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13))))), 2.380952380952381d))) / fArr[2];
                float[][] fArr2 = b.f1134b;
                float[] fArr3 = fArr2[0];
                float f17 = fArr3[1] * f16;
                float f18 = (fArr3[2] * signum3) + f17 + (fArr3[0] * f15);
                float[] fArr4 = fArr2[1];
                float f19 = fArr4[1] * f16;
                float f20 = fArr4[2] * signum3;
                float[] fArr5 = fArr2[2];
                float f21 = f15 * fArr5[0];
                return K.a.a((double) f18, (double) (f20 + f19 + (fArr4[0] * f15)), (double) ((signum3 * fArr5[2]) + (f16 * fArr5[1]) + f21));
            }
        }
        f2 = 0.0f;
        float pow4 = (float) Math.pow(((double) f2) / Math.pow(1.64d - Math.pow(0.29d, (double) sVar2.f1172f), 0.73d), 1.1111111111111112d);
        double d42 = (double) ((this.f1127a * 3.1415927f) / 180.0f);
        float pow22 = sVar2.f1167a * ((float) Math.pow(((double) f4) / 100.0d, (1.0d / ((double) sVar2.f1170d)) / ((double) sVar2.f1175j)));
        float cos3 = ((float) (Math.cos(2.0d + d42) + 3.8d)) * 0.25f * 3846.1538f * sVar2.f1171e * sVar2.f1169c;
        float f52 = pow22 / sVar2.f1168b;
        float sin2 = (float) Math.sin(d42);
        float cos22 = (float) Math.cos(d42);
        float f62 = 11.0f * pow4 * cos22;
        float f72 = (((0.305f + f52) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (f62 + (cos3 * 23.0f)));
        float f82 = cos22 * f72;
        float f92 = f72 * sin2;
        float f102 = f52 * 460.0f;
        float f112 = ((288.0f * f92) + ((451.0f * f82) + f102)) / 1403.0f;
        float f122 = ((f102 - (891.0f * f82)) - (261.0f * f92)) / 1403.0f;
        float f132 = ((f102 - (f82 * 220.0f)) - (f92 * 6300.0f)) / 1403.0f;
        float signum4 = Math.signum(f112);
        float f142 = 100.0f / sVar2.h;
        float pow32 = signum4 * f142 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f112)) * 27.13d) / (400.0d - ((double) Math.abs(f112))))), 2.380952380952381d));
        float signum22 = Math.signum(f122) * f142 * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f122)) * 27.13d) / (400.0d - ((double) Math.abs(f122))))), 2.380952380952381d));
        float[] fArr6 = sVar2.f1173g;
        float f152 = pow32 / fArr6[0];
        float f162 = signum22 / fArr6[1];
        float signum32 = ((Math.signum(f132) * f142) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f132)) * 27.13d) / (400.0d - ((double) Math.abs(f132))))), 2.380952380952381d))) / fArr6[2];
        float[][] fArr22 = b.f1134b;
        float[] fArr32 = fArr22[0];
        float f172 = fArr32[1] * f162;
        float f182 = (fArr32[2] * signum32) + f172 + (fArr32[0] * f152);
        float[] fArr42 = fArr22[1];
        float f192 = fArr42[1] * f162;
        float f202 = fArr42[2] * signum32;
        float[] fArr52 = fArr22[2];
        float f212 = f152 * fArr52[0];
        return K.a.a((double) f182, (double) (f202 + f192 + (fArr42[0] * f152)), (double) ((signum32 * fArr52[2]) + (f162 * fArr52[1]) + f212));
    }
}
