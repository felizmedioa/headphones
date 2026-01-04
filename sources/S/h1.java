package S;

import K.c;
import android.view.View;
import android.view.WindowInsets;

public class h1 extends g1 {

    /* renamed from: n  reason: collision with root package name */
    public c f1633n = null;

    /* renamed from: o  reason: collision with root package name */
    public c f1634o = null;

    /* renamed from: p  reason: collision with root package name */
    public c f1635p = null;

    public h1(Y0 y02, WindowInsets windowInsets) {
        super(y02, windowInsets);
    }

    public c h() {
        if (this.f1634o == null) {
            this.f1634o = c.c(this.f1612c.getMandatorySystemGestureInsets());
        }
        return this.f1634o;
    }

    public c j() {
        if (this.f1633n == null) {
            this.f1633n = c.c(this.f1612c.getSystemGestureInsets());
        }
        return this.f1633n;
    }

    public c l() {
        if (this.f1635p == null) {
            this.f1635p = c.c(this.f1612c.getTappableElementInsets());
        }
        return this.f1635p;
    }

    public Y0 m(int i2, int i3, int i4, int i5) {
        return Y0.g((View) null, this.f1612c.inset(i2, i3, i4, i5));
    }

    public h1(Y0 y02, h1 h1Var) {
        super(y02, (g1) h1Var);
    }

    public void setStableInsets(c cVar) {
    }
}
