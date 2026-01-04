package C;

public final class z extends u {

    /* renamed from: a  reason: collision with root package name */
    public float f678a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public float f679b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public float f680c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ H f681d;

    public z(H h) {
        this.f681d = h;
    }

    public final float a() {
        return this.f681d.f381v;
    }

    public void config(float f2, float f3, float f4) {
        this.f678a = f2;
        this.f679b = f3;
        this.f680c = f4;
    }

    public final float getInterpolation(float f2) {
        float f3 = this.f678a;
        H h = this.f681d;
        if (f3 > 0.0f) {
            float f4 = this.f680c;
            if (f3 / f4 < f2) {
                f2 = f3 / f4;
            }
            h.f381v = f3 - (f4 * f2);
            return ((f3 * f2) - (((f4 * f2) * f2) / 2.0f)) + this.f679b;
        }
        float f5 = this.f680c;
        if ((-f3) / f5 < f2) {
            f2 = (-f3) / f5;
        }
        h.f381v = (f5 * f2) + f3;
        return (((f5 * f2) * f2) / 2.0f) + (f3 * f2) + this.f679b;
    }
}
