package S;

import K.c;
import android.view.View;
import android.view.WindowInsets;

public class e1 extends d1 {

    /* renamed from: m  reason: collision with root package name */
    public c f1620m = null;

    public e1(Y0 y02, WindowInsets windowInsets) {
        super(y02, windowInsets);
    }

    public Y0 b() {
        return Y0.g((View) null, this.f1612c.consumeStableInsets());
    }

    public Y0 c() {
        return Y0.g((View) null, this.f1612c.consumeSystemWindowInsets());
    }

    public final c i() {
        if (this.f1620m == null) {
            WindowInsets windowInsets = this.f1612c;
            this.f1620m = c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f1620m;
    }

    public boolean n() {
        return this.f1612c.isConsumed();
    }

    public void setStableInsets(c cVar) {
        this.f1620m = cVar;
    }

    public e1(Y0 y02, e1 e1Var) {
        super(y02, (d1) e1Var);
        this.f1620m = e1Var.f1620m;
    }
}
