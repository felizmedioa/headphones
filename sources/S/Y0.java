package S;

import K.c;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

public class Y0 {

    /* renamed from: b  reason: collision with root package name */
    public static final Y0 f1588b;

    /* renamed from: a  reason: collision with root package name */
    public final j1 f1589a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f1588b = i1.f1637q;
        } else {
            f1588b = j1.f1643b;
        }
    }

    public Y0(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.f1589a = new i1(this, windowInsets);
        } else if (i2 >= 29) {
            this.f1589a = new h1(this, windowInsets);
        } else if (i2 >= 28) {
            this.f1589a = new g1(this, windowInsets);
        } else {
            this.f1589a = new e1(this, windowInsets);
        }
    }

    public static c e(c cVar, int i2, int i3, int i4, int i5) {
        int max = Math.max(0, cVar.f1196a - i2);
        int max2 = Math.max(0, cVar.f1197b - i3);
        int max3 = Math.max(0, cVar.f1198c - i4);
        int max4 = Math.max(0, cVar.f1199d - i5);
        if (max == i2 && max2 == i3 && max3 == i4 && max4 == i5) {
            return cVar;
        }
        return c.b(max, max2, max3, max4);
    }

    public static Y0 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        Y0 y02 = new Y0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Y0 i2 = C0167x0.i(view);
            j1 j1Var = y02.f1589a;
            j1Var.q(i2);
            j1Var.d(view.getRootView());
        }
        return y02;
    }

    public final int a() {
        return this.f1589a.k().f1199d;
    }

    public final int b() {
        return this.f1589a.k().f1196a;
    }

    public final int c() {
        return this.f1589a.k().f1198c;
    }

    public final int d() {
        return this.f1589a.k().f1197b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y0)) {
            return false;
        }
        return Objects.equals(this.f1589a, ((Y0) obj).f1589a);
    }

    public final WindowInsets f() {
        j1 j1Var = this.f1589a;
        if (j1Var instanceof d1) {
            return ((d1) j1Var).f1612c;
        }
        return null;
    }

    public final int hashCode() {
        j1 j1Var = this.f1589a;
        if (j1Var == null) {
            return 0;
        }
        return j1Var.hashCode();
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final c1 f1590a;

        public a() {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                this.f1590a = new b1();
            } else if (i2 >= 29) {
                this.f1590a = new a1();
            } else {
                this.f1590a = new Z0();
            }
        }

        public a(Y0 y02) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                this.f1590a = new b1(y02);
            } else if (i2 >= 29) {
                this.f1590a = new a1(y02);
            } else {
                this.f1590a = new Z0(y02);
            }
        }
    }

    public Y0(Y0 y02) {
        if (y02 != null) {
            j1 j1Var = y02.f1589a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && (j1Var instanceof i1)) {
                this.f1589a = new i1(this, (i1) j1Var);
            } else if (i2 >= 29 && (j1Var instanceof h1)) {
                this.f1589a = new h1(this, (h1) j1Var);
            } else if (i2 >= 28 && (j1Var instanceof g1)) {
                this.f1589a = new g1(this, (g1) j1Var);
            } else if (j1Var instanceof e1) {
                this.f1589a = new e1(this, (e1) j1Var);
            } else if (j1Var instanceof d1) {
                this.f1589a = new d1(this, (d1) j1Var);
            } else {
                this.f1589a = new j1(this);
            }
            j1Var.e(this);
            return;
        }
        this.f1589a = new j1(this);
    }
}
