package h0;

import I.c;
import android.view.animation.Interpolator;

/* renamed from: h0.d  reason: case insensitive filesystem */
public abstract class C0469d implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f5480a;

    /* renamed from: b  reason: collision with root package name */
    public final float f5481b;

    public C0469d(float[] fArr) {
        this.f5480a = fArr;
        this.f5481b = 1.0f / ((float) (fArr.length - 1));
    }

    public final float getInterpolation(float f2) {
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f5480a;
        int min = Math.min((int) (((float) (fArr.length - 1)) * f2), fArr.length - 2);
        float f3 = this.f5481b;
        float f4 = fArr[min];
        return c.g(fArr[min + 1], f4, (f2 - (((float) min) * f3)) / f3, f4);
    }
}
