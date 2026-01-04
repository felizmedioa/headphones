package n;

import L.c;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: n.z0  reason: case insensitive filesystem */
public abstract class C0595z0 {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f6269a = {16842912};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f6270b = new int[0];

    /* renamed from: c  reason: collision with root package name */
    public static final Rect f6271c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i2 = Build.VERSION.SDK_INT;
        int[] iArr = f6269a;
        int[] iArr2 = f6270b;
        if (i2 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state == null || state.length == 0) {
                drawable.setState(iArr);
            } else {
                drawable.setState(iArr2);
            }
            drawable.setState(state);
        } else if (i2 >= 29 && i2 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state2 = drawable.getState();
            if (state2 == null || state2.length == 0) {
                drawable.setState(iArr);
            } else {
                drawable.setState(iArr2);
            }
            drawable.setState(state2);
        }
    }

    public static Rect b(Drawable drawable) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Insets a3 = C0593y0.a(drawable);
            return new Rect(a3.left, a3.top, a3.right, a3.bottom);
        }
        Drawable c3 = c.c(drawable);
        if (i2 >= 29) {
            boolean z2 = C0591x0.f6254a;
        } else if (C0591x0.f6254a) {
            try {
                Object invoke = C0591x0.f6255b.invoke(c3, new Object[0]);
                if (invoke != null) {
                    return new Rect(C0591x0.f6256c.getInt(invoke), C0591x0.f6257d.getInt(invoke), C0591x0.f6258e.getInt(invoke), C0591x0.f6259f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f6271c;
    }

    public static PorterDuff.Mode c(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
