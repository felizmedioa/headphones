package o1;

import K.a;
import S.M0;
import S.t1;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import com.bumptech.glide.d;

/* renamed from: o1.i  reason: case insensitive filesystem */
public abstract class C0621i {
    public static void applyEdgeToEdge(Window window, boolean z2) {
        applyEdgeToEdge(window, z2, (Integer) null, (Integer) null);
    }

    public static void setLightNavigationBar(Window window, boolean z2) {
        new t1(window, window.getDecorView()).setAppearanceLightNavigationBars(z2);
    }

    public static void setLightStatusBar(Window window, boolean z2) {
        new t1(window, window.getDecorView()).setAppearanceLightStatusBars(z2);
    }

    public static void applyEdgeToEdge(Window window, boolean z2, Integer num, Integer num2) {
        int i2 = Build.VERSION.SDK_INT;
        boolean z3 = false;
        boolean z4 = num == null || num.intValue() == 0;
        boolean z5 = num2 == null || num2.intValue() == 0;
        if (z4 || z5) {
            int q2 = d.q(window.getContext(), 16842801, -16777216);
            if (z4) {
                num = Integer.valueOf(q2);
            }
            if (z5) {
                num2 = Integer.valueOf(q2);
            }
        }
        M0.setDecorFitsSystemWindows(window, !z2);
        Context context = window.getContext();
        int q3 = (!z2 || i2 >= 23) ? z2 ? 0 : d.q(context, 16843857, -16777216) : a.e(d.q(context, 16843857, -16777216), 128);
        Context context2 = window.getContext();
        int q4 = (!z2 || i2 >= 27) ? z2 ? 0 : d.q(context2, 16843858, -16777216) : a.e(d.q(context2, 16843858, -16777216), 128);
        window.setStatusBarColor(q3);
        window.setNavigationBarColor(q4);
        setLightStatusBar(window, d.G(q3) || (q3 == 0 && d.G(num.intValue())));
        boolean G2 = d.G(num2.intValue());
        if (d.G(q4) || (q4 == 0 && G2)) {
            z3 = true;
        }
        setLightNavigationBar(window, z3);
    }
}
