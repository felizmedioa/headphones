package w1;

import S.C0144l0;
import S.C0167x0;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import java.lang.reflect.Method;
import l1.C0506a;

/* renamed from: w1.i  reason: case insensitive filesystem */
public abstract class C0762i {
    public static C0757d a(int i2) {
        if (i2 == 0) {
            return new C0764k();
        }
        if (i2 != 1) {
            return new C0764k();
        }
        return new C0758e();
    }

    public static void setElevation(View view, float f2) {
        Drawable background = view.getBackground();
        if (background instanceof C0761h) {
            ((C0761h) background).setElevation(f2);
        }
    }

    public static void setParentAbsoluteElevation(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C0761h) {
            setParentAbsoluteElevation(view, (C0761h) background);
        }
    }

    public static void setParentAbsoluteElevation(View view, C0761h hVar) {
        C0506a aVar = hVar.f7319a.f7342b;
        if (aVar != null && aVar.f5692a) {
            float f2 = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                Method method = C0167x0.f1675a;
                f2 += C0144l0.i((View) parent);
            }
            hVar.setParentAbsoluteElevation(f2);
        }
    }
}
