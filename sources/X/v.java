package x;

public class v implements x {

    /* renamed from: a  reason: collision with root package name */
    public double f7545a = 0.5d;

    /* renamed from: b  reason: collision with root package name */
    public double f7546b;

    /* renamed from: c  reason: collision with root package name */
    public double f7547c;

    /* renamed from: d  reason: collision with root package name */
    public float f7548d;

    /* renamed from: e  reason: collision with root package name */
    public float f7549e;

    /* renamed from: f  reason: collision with root package name */
    public float f7550f;

    /* renamed from: g  reason: collision with root package name */
    public float f7551g;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public int f7552i = 0;

    public final boolean a() {
        double d3 = ((double) this.f7549e) - this.f7547c;
        double d4 = this.f7546b;
        double d5 = (double) this.f7550f;
        if (Math.sqrt((((d4 * d3) * d3) + ((d5 * d5) * ((double) this.f7551g))) / d4) <= ((double) this.h)) {
            return true;
        }
        return false;
    }

    public final float b() {
        return 0.0f;
    }

    public final float getInterpolation(float f2) {
        float f3 = f2;
        double d3 = (double) (f3 - this.f7548d);
        if (d3 > 0.0d) {
            double d4 = this.f7546b;
            double d5 = this.f7545a;
            int sqrt = (int) ((9.0d / ((Math.sqrt(d4 / ((double) this.f7551g)) * d3) * 4.0d)) + 1.0d);
            double d6 = d3 / ((double) sqrt);
            int i2 = 0;
            while (i2 < sqrt) {
                float f4 = this.f7549e;
                double d7 = (double) f4;
                double d8 = this.f7547c;
                double d9 = d6;
                float f5 = this.f7550f;
                double d10 = (-d4) * (d7 - d8);
                double d11 = (double) f5;
                double d12 = d10 - (d5 * d11);
                double d13 = d11;
                double d14 = (double) this.f7551g;
                double d15 = (((d12 / d14) * d9) / 2.0d) + d13;
                double d16 = ((((-((((d9 * d15) / 2.0d) + d7) - d8)) * d4) - (d15 * d5)) / d14) * d9;
                float f6 = f5 + ((float) d16);
                this.f7550f = f6;
                float f7 = f4 + ((float) (((d16 / 2.0d) + d13) * d9));
                this.f7549e = f7;
                int i3 = this.f7552i;
                if (i3 > 0) {
                    if (f7 < 0.0f && (i3 & 1) == 1) {
                        this.f7549e = -f7;
                        this.f7550f = -f6;
                    }
                    float f8 = this.f7549e;
                    if (f8 > 1.0f && (i3 & 2) == 2) {
                        this.f7549e = 2.0f - f8;
                        this.f7550f = -this.f7550f;
                    }
                }
                i2++;
                d6 = d9;
            }
        }
        this.f7548d = f3;
        if (a()) {
            this.f7549e = (float) this.f7547c;
        }
        return this.f7549e;
    }

    public void springConfig(float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i2) {
        this.f7547c = (double) f3;
        this.f7545a = (double) f7;
        this.f7549e = f2;
        this.f7546b = (double) f6;
        this.f7551g = f5;
        this.h = f8;
        this.f7552i = i2;
        this.f7548d = 0.0f;
    }
}
