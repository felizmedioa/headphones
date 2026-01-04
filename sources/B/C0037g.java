package B;

import C.H;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: B.g  reason: case insensitive filesystem */
public final class C0037g extends C0036f {

    /* renamed from: g  reason: collision with root package name */
    public boolean f254g;

    public void setProperty(View view, float f2) {
        Method method;
        if (view instanceof H) {
            ((H) view).setProgress(a(f2));
        } else if (!this.f254g) {
            try {
                method = view.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
            } catch (NoSuchMethodException unused) {
                this.f254g = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, new Object[]{Float.valueOf(a(f2))});
                } catch (IllegalAccessException e2) {
                    Log.e("ViewOscillator", "unable to setProgress", e2);
                } catch (InvocationTargetException e3) {
                    Log.e("ViewOscillator", "unable to setProgress", e3);
                }
            }
        }
    }
}
