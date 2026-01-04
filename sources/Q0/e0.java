package q0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

public class e0 extends c0 {

    /* renamed from: k  reason: collision with root package name */
    public static boolean f6615k = true;

    @SuppressLint({"NewApi"})
    public void setTransitionVisibility(View view, int i2) {
        if (Build.VERSION.SDK_INT == 28) {
            super.setTransitionVisibility(view, i2);
        } else if (f6615k) {
            try {
                d0.a(view, i2);
            } catch (NoSuchMethodError unused) {
                f6615k = false;
            }
        }
    }
}
