package S;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: S.m0  reason: case insensitive filesystem */
public abstract class C0146m0 {
    public static Y0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        Y0 g2 = Y0.g((View) null, rootWindowInsets);
        j1 j1Var = g2.f1589a;
        j1Var.q(g2);
        j1Var.d(view.getRootView());
        return g2;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i2) {
        view.setScrollIndicators(i2);
    }

    public static void d(View view, int i2, int i3) {
        view.setScrollIndicators(i2, i3);
    }
}
