package Y;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* renamed from: Y.h  reason: case insensitive filesystem */
public abstract class C0179h {

    /* renamed from: a  reason: collision with root package name */
    public static Field f1904a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f1905b;

    public static Drawable a(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C0178g.a(compoundButton);
        }
        if (!f1905b) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f1904a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e2);
            }
            f1905b = true;
        }
        Field field = f1904a;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e3) {
                Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e3);
                f1904a = null;
            }
        }
        return null;
    }

    public static void setButtonTintList(CompoundButton compoundButton, ColorStateList colorStateList) {
        C0177f.c(compoundButton, colorStateList);
    }

    public static void setButtonTintMode(CompoundButton compoundButton, PorterDuff.Mode mode) {
        C0177f.d(compoundButton, mode);
    }
}
