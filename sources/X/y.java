package x;

public class y implements x {

    /* renamed from: a  reason: collision with root package name */
    public float f7554a;

    /* renamed from: b  reason: collision with root package name */
    public float f7555b;

    /* renamed from: c  reason: collision with root package name */
    public float f7556c;

    /* renamed from: d  reason: collision with root package name */
    public float f7557d;

    /* renamed from: e  reason: collision with root package name */
    public float f7558e;

    /* renamed from: f  reason: collision with root package name */
    public float f7559f;

    /* renamed from: g  reason: collision with root package name */
    public float f7560g;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public float f7561i;

    /* renamed from: j  reason: collision with root package name */
    public int f7562j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f7563k = false;

    /* renamed from: l  reason: collision with root package name */
    public float f7564l;

    /* renamed from: m  reason: collision with root package name */
    public float f7565m;

    /* renamed from: n  reason: collision with root package name */
    public float f7566n;

    public final boolean a() {
        if (b() >= 1.0E-5f || Math.abs(this.f7561i - this.f7565m) >= 1.0E-5f) {
            return false;
        }
        return true;
    }

    public final float b() {
        if (this.f7563k) {
            return -c(this.f7566n);
        }
        return c(this.f7566n);
    }

    public final float c(float f2) {
        float f3;
        float f4;
        float f5 = this.f7557d;
        if (f2 <= f5) {
            f3 = this.f7554a;
            f4 = this.f7555b;
        } else {
            int i2 = this.f7562j;
            if (i2 == 1) {
                return 0.0f;
            }
            f2 -= f5;
            f5 = this.f7558e;
            if (f2 < f5) {
                f3 = this.f7555b;
                f4 = this.f7556c;
            } else if (i2 == 2) {
                return 0.0f;
            } else {
                float f6 = f2 - f5;
                float f7 = this.f7559f;
                if (f6 >= f7) {
                    return 0.0f;
                }
                float f8 = this.f7556c;
                return f8 - ((f6 * f8) / f7);
            }
        }
        return (((f4 - f3) * f2) / f5) + f3;
    }

    public void config(float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean z2;
        this.f7564l = f2;
        if (f2 > f3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f7563k = z2;
        if (z2) {
            float f8 = f3;
            float f9 = -f4;
            float f10 = f2 - f8;
            float f11 = f7;
            float f12 = f5;
            d(f9, f10, f6, f11, f12);
            return;
        }
        float f13 = f7;
        float f14 = f5;
        float f15 = f3 - f2;
        d(f4, f15, f6, f13, f14);
    }

    public final void d(float f2, float f3, float f4, float f5, float f6) {
        this.f7561i = f3;
        if (f2 == 0.0f) {
            f2 = 1.0E-4f;
        }
        float f7 = f2 / f4;
        float f8 = (f7 * f2) / 2.0f;
        if (f2 < 0.0f) {
            float sqrt = (float) Math.sqrt((double) ((f3 - ((((-f2) / f4) * f2) / 2.0f)) * f4));
            if (sqrt < f5) {
                this.f7562j = 2;
                this.f7554a = f2;
                this.f7555b = sqrt;
                this.f7556c = 0.0f;
                float f9 = (sqrt - f2) / f4;
                this.f7557d = f9;
                this.f7558e = sqrt / f4;
                this.f7560g = ((f2 + sqrt) * f9) / 2.0f;
                this.h = f3;
                this.f7561i = f3;
                return;
            }
            this.f7562j = 3;
            this.f7554a = f2;
            this.f7555b = f5;
            this.f7556c = f5;
            float f10 = (f5 - f2) / f4;
            this.f7557d = f10;
            float f11 = f5 / f4;
            this.f7559f = f11;
            float f12 = ((f2 + f5) * f10) / 2.0f;
            float f13 = (f11 * f5) / 2.0f;
            this.f7558e = ((f3 - f12) - f13) / f5;
            this.f7560g = f12;
            this.h = f3 - f13;
            this.f7561i = f3;
        } else if (f8 >= f3) {
            this.f7562j = 1;
            this.f7554a = f2;
            this.f7555b = 0.0f;
            this.f7560g = f3;
            this.f7557d = (2.0f * f3) / f2;
        } else {
            float f14 = f3 - f8;
            float f15 = f14 / f2;
            if (f15 + f7 < f6) {
                this.f7562j = 2;
                this.f7554a = f2;
                this.f7555b = f2;
                this.f7556c = 0.0f;
                this.f7560g = f14;
                this.h = f3;
                this.f7557d = f15;
                this.f7558e = f7;
                return;
            }
            float sqrt2 = (float) Math.sqrt((double) (((f2 * f2) / 2.0f) + (f4 * f3)));
            float f16 = (sqrt2 - f2) / f4;
            this.f7557d = f16;
            float f17 = sqrt2 / f4;
            this.f7558e = f17;
            if (sqrt2 < f5) {
                this.f7562j = 2;
                this.f7554a = f2;
                this.f7555b = sqrt2;
                this.f7556c = 0.0f;
                this.f7557d = f16;
                this.f7558e = f17;
                this.f7560g = ((f2 + sqrt2) * f16) / 2.0f;
                this.h = f3;
                return;
            }
            this.f7562j = 3;
            this.f7554a = f2;
            this.f7555b = f5;
            this.f7556c = f5;
            float f18 = (f5 - f2) / f4;
            this.f7557d = f18;
            float f19 = f5 / f4;
            this.f7559f = f19;
            float f20 = ((f2 + f5) * f18) / 2.0f;
            float f21 = (f19 * f5) / 2.0f;
            this.f7558e = ((f3 - f20) - f21) / f5;
            this.f7560g = f20;
            this.h = f3 - f21;
            this.f7561i = f3;
        }
    }

    public final float getInterpolation(float f2) {
        float f3;
        float f4 = this.f7557d;
        if (f2 <= f4) {
            float f5 = this.f7554a;
            f3 = ((((this.f7555b - f5) * f2) * f2) / (f4 * 2.0f)) + (f5 * f2);
        } else {
            int i2 = this.f7562j;
            if (i2 == 1) {
                f3 = this.f7560g;
            } else {
                float f6 = f2 - f4;
                float f7 = this.f7558e;
                if (f6 < f7) {
                    float f8 = this.f7560g;
                    float f9 = this.f7555b;
                    f3 = ((((this.f7556c - f9) * f6) * f6) / (f7 * 2.0f)) + (f9 * f6) + f8;
                } else if (i2 == 2) {
                    f3 = this.h;
                } else {
                    float f10 = f6 - f7;
                    float f11 = this.f7559f;
                    if (f10 <= f11) {
                        float f12 = this.h;
                        float f13 = this.f7556c * f10;
                        f3 = (f12 + f13) - ((f13 * f10) / (f11 * 2.0f));
                    } else {
                        f3 = this.f7561i;
                    }
                }
            }
        }
        this.f7565m = f3;
        this.f7566n = f2;
        if (this.f7563k) {
            return this.f7564l - f3;
        }
        return this.f7564l + f3;
    }
}
