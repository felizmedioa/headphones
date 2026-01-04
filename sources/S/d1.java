package S;

import K.c;
import S.Y0;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.bumptech.glide.d;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

public class d1 extends j1 {
    public static boolean h = false;

    /* renamed from: i  reason: collision with root package name */
    public static Method f1608i;

    /* renamed from: j  reason: collision with root package name */
    public static Class f1609j;

    /* renamed from: k  reason: collision with root package name */
    public static Field f1610k;

    /* renamed from: l  reason: collision with root package name */
    public static Field f1611l;

    /* renamed from: c  reason: collision with root package name */
    public final WindowInsets f1612c;

    /* renamed from: d  reason: collision with root package name */
    public c[] f1613d;

    /* renamed from: e  reason: collision with root package name */
    public c f1614e;

    /* renamed from: f  reason: collision with root package name */
    public Y0 f1615f;

    /* renamed from: g  reason: collision with root package name */
    public c f1616g;

    public d1(Y0 y02, WindowInsets windowInsets) {
        super(y02);
        this.f1614e = null;
        this.f1612c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private c r(int i2, boolean z2) {
        c cVar = c.f1195e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                cVar = c.a(cVar, s(i3, z2));
            }
        }
        return cVar;
    }

    private c t() {
        Y0 y02 = this.f1615f;
        if (y02 != null) {
            return y02.f1589a.i();
        }
        return c.f1195e;
    }

    private c u(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!h) {
                v();
            }
            Method method = f1608i;
            if (!(method == null || f1609j == null || f1610k == null)) {
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f1610k.get(f1611l.get(invoke));
                    if (rect != null) {
                        return c.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e2) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    @SuppressLint({"PrivateApi"})
    private static void v() {
        try {
            f1608i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f1609j = cls;
            f1610k = cls.getDeclaredField("mVisibleInsets");
            f1611l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f1610k.setAccessible(true);
            f1611l.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        h = true;
    }

    public void d(View view) {
        c u2 = u(view);
        if (u2 == null) {
            u2 = c.f1195e;
        }
        p(u2);
    }

    public void e(Y0 y02) {
        y02.f1589a.q(this.f1615f);
        y02.f1589a.p(this.f1616g);
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        return Objects.equals(this.f1616g, ((d1) obj).f1616g);
    }

    public c g(int i2) {
        return r(i2, false);
    }

    public final c k() {
        if (this.f1614e == null) {
            WindowInsets windowInsets = this.f1612c;
            this.f1614e = c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f1614e;
    }

    public Y0 m(int i2, int i3, int i4, int i5) {
        Y0.a aVar = new Y0.a(Y0.g((View) null, this.f1612c));
        c e2 = Y0.e(k(), i2, i3, i4, i5);
        c1 c1Var = aVar.f1590a;
        c1Var.g(e2);
        c1Var.e(Y0.e(i(), i2, i3, i4, i5));
        return c1Var.b();
    }

    public boolean o() {
        return this.f1612c.isRound();
    }

    public void p(c cVar) {
        this.f1616g = cVar;
    }

    public void q(Y0 y02) {
        this.f1615f = y02;
    }

    public c s(int i2, boolean z2) {
        int i3;
        C0158t tVar;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if (i2 != 1) {
            c cVar = null;
            if (i2 != 2) {
                c cVar2 = c.f1195e;
                if (i2 == 8) {
                    c[] cVarArr = this.f1613d;
                    if (cVarArr != null) {
                        cVar = cVarArr[d.E(8)];
                    }
                    if (cVar != null) {
                        return cVar;
                    }
                    c k2 = k();
                    c t2 = t();
                    int i8 = k2.f1199d;
                    if (i8 > t2.f1199d) {
                        return c.b(0, 0, 0, i8);
                    }
                    c cVar3 = this.f1616g;
                    if (cVar3 == null || cVar3.equals(cVar2) || (i3 = this.f1616g.f1199d) <= t2.f1199d) {
                        return cVar2;
                    }
                    return c.b(0, 0, 0, i3);
                } else if (i2 == 16) {
                    return j();
                } else {
                    if (i2 == 32) {
                        return h();
                    }
                    if (i2 == 64) {
                        return l();
                    }
                    if (i2 != 128) {
                        return cVar2;
                    }
                    Y0 y02 = this.f1615f;
                    if (y02 != null) {
                        tVar = y02.f1589a.f();
                    } else {
                        tVar = f();
                    }
                    if (tVar == null) {
                        return cVar2;
                    }
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 28) {
                        i4 = C0153q.d(tVar.f1668a);
                    } else {
                        i4 = 0;
                    }
                    if (i9 >= 28) {
                        i5 = C0153q.f(tVar.f1668a);
                    } else {
                        i5 = 0;
                    }
                    if (i9 >= 28) {
                        i6 = C0153q.e(tVar.f1668a);
                    } else {
                        i6 = 0;
                    }
                    if (i9 >= 28) {
                        i7 = C0153q.c(tVar.f1668a);
                    }
                    return c.b(i4, i5, i6, i7);
                }
            } else if (z2) {
                c t3 = t();
                c i10 = i();
                return c.b(Math.max(t3.f1196a, i10.f1196a), 0, Math.max(t3.f1198c, i10.f1198c), Math.max(t3.f1199d, i10.f1199d));
            } else {
                c k3 = k();
                Y0 y03 = this.f1615f;
                if (y03 != null) {
                    cVar = y03.f1589a.i();
                }
                int i11 = k3.f1199d;
                if (cVar != null) {
                    i11 = Math.min(i11, cVar.f1199d);
                }
                return c.b(k3.f1196a, 0, k3.f1198c, i11);
            }
        } else if (z2) {
            return c.b(0, Math.max(t().f1197b, k().f1197b), 0, 0);
        } else {
            return c.b(0, k().f1197b, 0, 0);
        }
    }

    public void setOverriddenInsets(c[] cVarArr) {
        this.f1613d = cVarArr;
    }

    public d1(Y0 y02, d1 d1Var) {
        this(y02, new WindowInsets(d1Var.f1612c));
    }
}
