package S;

import android.view.animation.Interpolator;

public abstract class V0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f1578a;

    /* renamed from: b  reason: collision with root package name */
    public float f1579b;

    /* renamed from: c  reason: collision with root package name */
    public final Interpolator f1580c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1581d;

    public V0(int i2, Interpolator interpolator, long j2) {
        this.f1578a = i2;
        this.f1580c = interpolator;
        this.f1581d = j2;
    }

    public long a() {
        return this.f1581d;
    }

    public float b() {
        Interpolator interpolator = this.f1580c;
        if (interpolator != null) {
            return interpolator.getInterpolation(this.f1579b);
        }
        return this.f1579b;
    }

    public int c() {
        return this.f1578a;
    }

    public void setFraction(float f2) {
        this.f1579b = f2;
    }

    public void setAlpha(float f2) {
    }
}
