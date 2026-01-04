package q0;

import android.os.Build;

public abstract class Q {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f6600a;

    static {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        f6600a = z2;
    }
}
