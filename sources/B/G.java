package B;

import C.H;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import x.C0781h;

public final class G extends F {

    /* renamed from: k  reason: collision with root package name */
    public boolean f249k;

    public final boolean c(float f2, long j2, View view, C0781h hVar) {
        G g2;
        Method method;
        if (view instanceof H) {
            float b3 = b(f2, j2, view, hVar);
            g2 = this;
            ((H) view).setProgress(b3);
        } else {
            C0781h hVar2 = hVar;
            View view2 = view;
            if (this.f249k) {
                return false;
            }
            try {
                method = view2.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
            } catch (NoSuchMethodException unused) {
                this.f249k = true;
                method = null;
            }
            if (method != null) {
                View view3 = view2;
                try {
                    float b4 = b(f2, j2, view3, hVar2);
                    g2 = this;
                    try {
                        method.invoke(view3, new Object[]{Float.valueOf(b4)});
                    } catch (IllegalAccessException e2) {
                        e = e2;
                    } catch (InvocationTargetException e3) {
                        e = e3;
                        Log.e("ViewTimeCycle", "unable to setProgress", e);
                        return g2.h;
                    }
                } catch (IllegalAccessException e4) {
                    e = e4;
                    g2 = this;
                    Log.e("ViewTimeCycle", "unable to setProgress", e);
                    return g2.h;
                } catch (InvocationTargetException e5) {
                    e = e5;
                    g2 = this;
                    Log.e("ViewTimeCycle", "unable to setProgress", e);
                    return g2.h;
                }
            } else {
                g2 = this;
            }
        }
        return g2.h;
    }
}
