package Y;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class v {

    /* renamed from: a  reason: collision with root package name */
    public static Method f1911a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f1912b;

    /* renamed from: c  reason: collision with root package name */
    public static Field f1913c;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f1914d;

    public static void setOverlapAnchor(PopupWindow popupWindow, boolean z2) {
        if (Build.VERSION.SDK_INT >= 23) {
            u.c(popupWindow, z2);
            return;
        }
        if (!f1914d) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f1913c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e2);
            }
            f1914d = true;
        }
        Field field = f1913c;
        if (field != null) {
            try {
                field.set(popupWindow, Boolean.valueOf(z2));
            } catch (IllegalAccessException e3) {
                Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e3);
            }
        }
    }

    public static void setWindowLayoutType(PopupWindow popupWindow, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            u.d(popupWindow, i2);
            return;
        }
        if (!f1912b) {
            Class<PopupWindow> cls = PopupWindow.class;
            try {
                Method declaredMethod = cls.getDeclaredMethod("setWindowLayoutType", new Class[]{Integer.TYPE});
                f1911a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f1912b = true;
        }
        Method method = f1911a;
        if (method != null) {
            try {
                method.invoke(popupWindow, new Object[]{Integer.valueOf(i2)});
            } catch (Exception unused2) {
            }
        }
    }

    public static void showAsDropDown(PopupWindow popupWindow, View view, int i2, int i3, int i4) {
        popupWindow.showAsDropDown(view, i2, i3, i4);
    }
}
