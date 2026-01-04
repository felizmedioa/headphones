package s1;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: s1.c  reason: case insensitive filesystem */
public class C0716c {
    public static TypedValue a(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean b(Context context, int i2, boolean z2) {
        TypedValue a3 = a(context, i2);
        if (a3 == null || a3.type != 18) {
            return z2;
        }
        if (a3.data != 0) {
            return true;
        }
        return false;
    }

    public static TypedValue c(Context context, int i2, String str) {
        TypedValue a3 = a(context, i2);
        if (a3 != null) {
            return a3;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i2)}));
    }
}
