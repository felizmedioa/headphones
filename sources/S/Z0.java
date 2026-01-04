package S;

import K.c;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public final class Z0 extends c1 {

    /* renamed from: e  reason: collision with root package name */
    public static Field f1593e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f1594f = false;

    /* renamed from: g  reason: collision with root package name */
    public static Constructor f1595g = null;
    public static boolean h = false;

    /* renamed from: c  reason: collision with root package name */
    public WindowInsets f1596c;

    /* renamed from: d  reason: collision with root package name */
    public c f1597d;

    public Z0() {
        this.f1596c = i();
    }

    private static WindowInsets i() {
        Class<WindowInsets> cls = WindowInsets.class;
        if (!f1594f) {
            try {
                f1593e = cls.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f1594f = true;
        }
        Field field = f1593e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get((Object) null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!h) {
            try {
                f1595g = cls.getConstructor(new Class[]{Rect.class});
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            h = true;
        }
        Constructor constructor = f1595g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Object[]{new Rect()});
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    public Y0 b() {
        a();
        Y0 g2 = Y0.g((View) null, this.f1596c);
        c[] cVarArr = this.f1607b;
        j1 j1Var = g2.f1589a;
        j1Var.setOverriddenInsets(cVarArr);
        j1Var.setStableInsets(this.f1597d);
        return g2;
    }

    public void e(c cVar) {
        this.f1597d = cVar;
    }

    public void g(c cVar) {
        WindowInsets windowInsets = this.f1596c;
        if (windowInsets != null) {
            this.f1596c = windowInsets.replaceSystemWindowInsets(cVar.f1196a, cVar.f1197b, cVar.f1198c, cVar.f1199d);
        }
    }

    public Z0(Y0 y02) {
        super(y02);
        this.f1596c = y02.f();
    }
}
