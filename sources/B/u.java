package B;

import C.H;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class u extends q {

    /* renamed from: f  reason: collision with root package name */
    public boolean f257f;

    public void setProperty(View view, float f2) {
        Method method;
        if (view instanceof H) {
            ((H) view).setProgress(a(f2));
        } else if (!this.f257f) {
            try {
                method = view.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
            } catch (NoSuchMethodException unused) {
                this.f257f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, new Object[]{Float.valueOf(a(f2))});
                } catch (IllegalAccessException e2) {
                    Log.e("ViewSpline", "unable to setProgress", e2);
                } catch (InvocationTargetException e3) {
                    Log.e("ViewSpline", "unable to setProgress", e3);
                }
            }
        }
    }
}
