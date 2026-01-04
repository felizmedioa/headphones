package S;

import S.N0;
import android.view.View;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

public final class U0 extends V0 {

    /* renamed from: e  reason: collision with root package name */
    public final WindowInsetsAnimation f1574e;

    public U0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, (Interpolator) null, 0);
        this.f1574e = windowInsetsAnimation;
    }

    public static void setCallback(View view, N0.b bVar) {
        T0 t02;
        if (bVar != null) {
            t02 = new T0(bVar);
        } else {
            t02 = null;
        }
        view.setWindowInsetsAnimationCallback(t02);
    }

    public final long a() {
        return this.f1574e.getDurationMillis();
    }

    public final float b() {
        return this.f1574e.getInterpolatedFraction();
    }

    public final int c() {
        return this.f1574e.getTypeMask();
    }

    public void setFraction(float f2) {
        this.f1574e.setFraction(f2);
    }
}
