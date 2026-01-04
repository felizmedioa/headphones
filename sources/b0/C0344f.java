package b0;

import android.view.animation.Interpolator;

/* renamed from: b0.f  reason: case insensitive filesystem */
public final class C0344f implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3972a;

    public /* synthetic */ C0344f(int i2) {
        this.f3972a = i2;
    }

    public final float getInterpolation(float f2) {
        switch (this.f3972a) {
            case 0:
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            default:
                float f4 = f2 - 1.0f;
                return (f4 * f4 * f4 * f4 * f4) + 1.0f;
        }
    }
}
