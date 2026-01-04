package S;

import android.os.Build;
import android.view.View;
import android.view.Window;

public abstract class M0 {
    public static void setDecorFitsSystemWindows(Window window, boolean z2) {
        int i2;
        if (Build.VERSION.SDK_INT >= 30) {
            L0.a(window, z2);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z2) {
            i2 = systemUiVisibility & -1793;
        } else {
            i2 = systemUiVisibility | 1792;
        }
        decorView.setSystemUiVisibility(i2);
    }
}
