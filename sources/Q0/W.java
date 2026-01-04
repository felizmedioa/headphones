package q0;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

public abstract class W {

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f6604a;

    /* renamed from: b  reason: collision with root package name */
    public static final U f6605b = new Property(Float.class, "translationAlpha");

    /* JADX WARNING: type inference failed for: r0v1, types: [q0.U, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v3, types: [q0.a0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v4, types: [q0.a0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v5, types: [q0.a0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v6, types: [q0.a0, java.lang.Object] */
    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            f6604a = new Object();
        } else if (i2 >= 23) {
            f6604a = new Object();
        } else if (i2 >= 22) {
            f6604a = new Object();
        } else {
            f6604a = new Object();
        }
        new Property(Rect.class, "clipBounds");
    }

    public static void a(View view, int i2, int i3, int i4, int i5) {
        f6604a.setLeftTopRightBottom(view, i2, i3, i4, i5);
    }

    public static void b(View view, int i2) {
        f6604a.setTransitionVisibility(view, i2);
    }
}
