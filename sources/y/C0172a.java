package Y;

import android.view.animation.AnimationUtils;

/* renamed from: Y.a  reason: case insensitive filesystem */
public final class C0172a {

    /* renamed from: a  reason: collision with root package name */
    public int f1877a;

    /* renamed from: b  reason: collision with root package name */
    public int f1878b;

    /* renamed from: c  reason: collision with root package name */
    public float f1879c;

    /* renamed from: d  reason: collision with root package name */
    public float f1880d;

    /* renamed from: e  reason: collision with root package name */
    public long f1881e;

    /* renamed from: f  reason: collision with root package name */
    public long f1882f;

    /* renamed from: g  reason: collision with root package name */
    public int f1883g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public long f1884i;

    /* renamed from: j  reason: collision with root package name */
    public float f1885j;

    /* renamed from: k  reason: collision with root package name */
    public int f1886k;

    public final float a(long j2) {
        long j3 = this.f1881e;
        if (j2 < j3) {
            return 0.0f;
        }
        long j4 = this.f1884i;
        if (j4 < 0 || j2 < j4) {
            return C0174c.c(((float) (j2 - j3)) / ((float) this.f1877a), 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.f1885j;
        return (C0174c.c(((float) (j2 - j4)) / ((float) this.f1886k), 0.0f, 1.0f) * f2) + (1.0f - f2);
    }

    public void computeScrollDelta() {
        if (this.f1882f != 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float a3 = a(currentAnimationTimeMillis);
            this.f1882f = currentAnimationTimeMillis;
            float f2 = ((float) (currentAnimationTimeMillis - this.f1882f)) * ((a3 * 4.0f) + (-4.0f * a3 * a3));
            this.f1883g = (int) (this.f1879c * f2);
            this.h = (int) (f2 * this.f1880d);
            return;
        }
        throw new RuntimeException("Cannot compute scroll delta before calling start()");
    }

    public void requestStop() {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (currentAnimationTimeMillis - this.f1881e);
        int i3 = this.f1878b;
        int i4 = C0174c.f1888q;
        if (i2 > i3) {
            i2 = i3;
        } else if (i2 < 0) {
            i2 = 0;
        }
        this.f1886k = i2;
        this.f1885j = a(currentAnimationTimeMillis);
        this.f1884i = currentAnimationTimeMillis;
    }

    public void setRampDownDuration(int i2) {
        this.f1878b = i2;
    }

    public void setRampUpDuration(int i2) {
        this.f1877a = i2;
    }

    public void setTargetVelocity(float f2, float f3) {
        this.f1879c = f2;
        this.f1880d = f3;
    }

    public void start() {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f1881e = currentAnimationTimeMillis;
        this.f1884i = -1;
        this.f1882f = currentAnimationTimeMillis;
        this.f1885j = 0.5f;
        this.f1883g = 0;
        this.h = 0;
    }
}
