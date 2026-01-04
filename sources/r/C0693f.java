package r;

import android.graphics.drawable.Drawable;

/* renamed from: r.f  reason: case insensitive filesystem */
public abstract class C0693f extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public static final double f6727a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f2, float f3, boolean z2) {
        if (!z2) {
            return f2;
        }
        return (float) (((1.0d - f6727a) * ((double) f3)) + ((double) f2));
    }

    public static float b(float f2, float f3, boolean z2) {
        if (!z2) {
            return f2 * 1.5f;
        }
        return (float) (((1.0d - f6727a) * ((double) f3)) + ((double) (f2 * 1.5f)));
    }
}
