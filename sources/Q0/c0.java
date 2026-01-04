package q0;

import android.annotation.SuppressLint;
import android.view.View;

public class c0 extends a0 {

    /* renamed from: j  reason: collision with root package name */
    public static boolean f6614j = true;

    @SuppressLint({"NewApi"})
    public void setLeftTopRightBottom(View view, int i2, int i3, int i4, int i5) {
        if (f6614j) {
            try {
                b0.a(view, i2, i3, i4, i5);
            } catch (NoSuchMethodError unused) {
                f6614j = false;
            }
        }
    }
}
