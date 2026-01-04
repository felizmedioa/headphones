package o1;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

public class t implements TimeInterpolator {

    /* renamed from: a  reason: collision with root package name */
    public final TimeInterpolator f6498a;

    public t(TimeInterpolator timeInterpolator) {
        this.f6498a = timeInterpolator;
    }

    public static TimeInterpolator a(boolean z2, Interpolator interpolator) {
        if (z2) {
            return interpolator;
        }
        return new t(interpolator);
    }

    public final float getInterpolation(float f2) {
        return 1.0f - this.f6498a.getInterpolation(f2);
    }
}
