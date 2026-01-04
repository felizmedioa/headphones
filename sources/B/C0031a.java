package B;

import C.C0039b;
import D.b;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: B.a  reason: case insensitive filesystem */
public class C0031a {
    public static int a(int i2) {
        int i3 = (i2 & (~(i2 >> 31))) - 255;
        return (i3 & (i3 >> 31)) + 255;
    }

    public static void setInterpolatedValue(b bVar, View view, float[] fArr) {
        boolean z2;
        b bVar2 = bVar;
        View view2 = view;
        Class<?> cls = view2.getClass();
        String str = "set" + bVar2.f705b;
        try {
            int ordinal = bVar2.f706c.ordinal();
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            switch (ordinal) {
                case 0:
                    cls.getMethod(str, new Class[]{cls2}).invoke(view2, new Object[]{Integer.valueOf((int) fArr[0])});
                    return;
                case 1:
                    cls.getMethod(str, new Class[]{cls3}).invoke(view2, new Object[]{Float.valueOf(fArr[0])});
                    return;
                case 2:
                    cls.getMethod(str, new Class[]{cls2}).invoke(view2, new Object[]{Integer.valueOf((a((int) (((float) Math.pow((double) fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a((int) (((float) Math.pow((double) fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | a((int) (((float) Math.pow((double) fArr[2], 0.45454545454545453d)) * 255.0f)))});
                    return;
                case 3:
                    Method method = cls.getMethod(str, new Class[]{Drawable.class});
                    int a3 = a((int) (((float) Math.pow((double) fArr[0], 0.45454545454545453d)) * 255.0f));
                    int a4 = a((int) (((float) Math.pow((double) fArr[1], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor((a3 << 16) | (a((int) (fArr[3] * 255.0f)) << 24) | (a4 << 8) | a((int) (((float) Math.pow((double) fArr[2], 0.45454545454545453d)) * 255.0f)));
                    method.invoke(view2, new Object[]{colorDrawable});
                    return;
                case 4:
                    throw new RuntimeException("unable to interpolate strings " + bVar2.f705b);
                case 5:
                    Method method2 = cls.getMethod(str, new Class[]{Boolean.TYPE});
                    if (fArr[0] > 0.5f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    method2.invoke(view2, new Object[]{Boolean.valueOf(z2)});
                    return;
                case 6:
                    cls.getMethod(str, new Class[]{cls3}).invoke(view2, new Object[]{Float.valueOf(fArr[0])});
                    return;
                default:
                    return;
            }
        } catch (NoSuchMethodException e2) {
            Log.e("CustomSupport", "No method " + str + " on View \"" + C0039b.d(view2) + "\"", e2);
        } catch (IllegalAccessException e3) {
            Log.e("CustomSupport", "Cannot access method " + str + " on View \"" + C0039b.d(view2) + "\"", e3);
        } catch (InvocationTargetException e4) {
            Log.e("CustomSupport", "Cannot invoke method " + str + " on View \"" + C0039b.d(view2) + "\"", e4);
        }
    }
}
