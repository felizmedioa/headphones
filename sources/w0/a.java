package W0;

import I.c;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import h0.C0466a;
import h0.C0467b;
import h0.C0468c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final LinearInterpolator f1803a = new LinearInterpolator();

    /* renamed from: b  reason: collision with root package name */
    public static final C0467b f1804b = new C0467b();

    /* renamed from: c  reason: collision with root package name */
    public static final C0466a f1805c = new C0466a();

    /* renamed from: d  reason: collision with root package name */
    public static final C0468c f1806d = new C0468c();

    /* renamed from: e  reason: collision with root package name */
    public static final DecelerateInterpolator f1807e = new DecelerateInterpolator();

    public static float a(float f2, float f3, float f4) {
        return c.g(f3, f2, f4, f2);
    }

    public static float b(float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= f4) {
            return f2;
        }
        if (f6 >= f5) {
            return f3;
        }
        return a(f2, f3, (f6 - f4) / (f5 - f4));
    }

    public static int c(int i2, int i3, float f2) {
        return Math.round(f2 * ((float) (i3 - i2))) + i2;
    }
}
