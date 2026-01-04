package S;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: S.j0  reason: case insensitive filesystem */
public abstract class C0140j0 {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}
