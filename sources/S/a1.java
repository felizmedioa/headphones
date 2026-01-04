package S;

import A1.F;
import K.c;
import android.view.View;
import android.view.WindowInsets;

public class a1 extends c1 {

    /* renamed from: c  reason: collision with root package name */
    public final WindowInsets.Builder f1601c;

    public a1() {
        this.f1601c = F.g();
    }

    public Y0 b() {
        a();
        Y0 g2 = Y0.g((View) null, this.f1601c.build());
        g2.f1589a.setOverriddenInsets(this.f1607b);
        return g2;
    }

    public void d(c cVar) {
        this.f1601c.setMandatorySystemGestureInsets(cVar.d());
    }

    public void e(c cVar) {
        this.f1601c.setStableInsets(cVar.d());
    }

    public void f(c cVar) {
        this.f1601c.setSystemGestureInsets(cVar.d());
    }

    public void g(c cVar) {
        this.f1601c.setSystemWindowInsets(cVar.d());
    }

    public void h(c cVar) {
        this.f1601c.setTappableElementInsets(cVar.d());
    }

    public a1(Y0 y02) {
        super(y02);
        WindowInsets.Builder builder;
        WindowInsets f2 = y02.f();
        if (f2 != null) {
            builder = F.h(f2);
        } else {
            builder = F.g();
        }
        this.f1601c = builder;
    }
}
