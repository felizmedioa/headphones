package S;

import K.c;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import java.util.List;

public final class N0 {

    /* renamed from: a  reason: collision with root package name */
    public V0 f1547a;

    public N0(int i2, Interpolator interpolator, long j2) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f1547a = new U0(Y.i(i2, interpolator, j2));
        } else {
            this.f1547a = new V0(i2, interpolator, j2);
        }
    }

    public void setAlpha(float f2) {
        this.f1547a.setAlpha(f2);
    }

    public void setFraction(float f2) {
        this.f1547a.setFraction(f2);
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final c f1548a;

        /* renamed from: b  reason: collision with root package name */
        public final c f1549b;

        public a(c cVar, c cVar2) {
            this.f1548a = cVar;
            this.f1549b = cVar2;
        }

        public final String toString() {
            return "Bounds{lower=" + this.f1548a + " upper=" + this.f1549b + "}";
        }

        public a(WindowInsetsAnimation.Bounds bounds) {
            this.f1548a = c.c(bounds.getLowerBound());
            this.f1549b = c.c(bounds.getUpperBound());
        }
    }

    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public WindowInsets f1550a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1551b;

        public b(int i2) {
            this.f1551b = i2;
        }

        public abstract Y0 a(Y0 y02, List list);

        public a b(a aVar) {
            return aVar;
        }

        public void onEnd(N0 n02) {
        }

        public void onPrepare(N0 n02) {
        }
    }
}
