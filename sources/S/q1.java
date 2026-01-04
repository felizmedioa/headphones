package S;

import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import s.C0709l;

public final class q1 extends r1 {

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsetsController f1664a;

    /* renamed from: b  reason: collision with root package name */
    public final C0124b0 f1665b;

    /* renamed from: c  reason: collision with root package name */
    public final C0709l f1666c = new C0709l();

    /* renamed from: d  reason: collision with root package name */
    public Window f1667d;

    public q1(WindowInsetsController windowInsetsController, t1 t1Var, C0124b0 b0Var) {
        this.f1664a = windowInsetsController;
        this.f1665b = b0Var;
    }

    public final void a() {
        C0709l lVar = this.f1666c;
        if (!lVar.containsKey((Object) null)) {
            Z z2 = new Z(1, this);
            lVar.put((Object) null, z2);
            this.f1664a.addOnControllableInsetsChangedListener(z2);
        }
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, S.p1] */
    public final void b(int i2, long j2, Interpolator interpolator, CancellationSignal cancellationSignal) {
        this.f1664a.controlWindowInsetsAnimation(i2, j2, interpolator, cancellationSignal, new Object());
    }

    public final void c(int i2) {
        if ((i2 & 8) != 0) {
            this.f1665b.hide();
        }
        this.f1664a.hide(i2 & -9);
    }

    public final boolean d() {
        this.f1664a.setSystemBarsAppearance(0, 0);
        if ((this.f1664a.getSystemBarsAppearance() & 8) != 0) {
            return true;
        }
        return false;
    }

    public final void e() {
        WindowInsetsController.OnControllableInsetsChangedListener b3 = o1.b(this.f1666c.remove((Object) null));
        if (b3 != null) {
            this.f1664a.removeOnControllableInsetsChangedListener(b3);
        }
    }

    public final void f(int i2) {
        this.f1664a.setSystemBarsBehavior(i2);
    }

    public final void g(int i2) {
        if ((i2 & 8) != 0) {
            this.f1665b.show();
        }
        this.f1664a.show(i2 & -9);
    }

    public void setAppearanceLightNavigationBars(boolean z2) {
        Window window = this.f1667d;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f1664a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & -17);
        }
        this.f1664a.setSystemBarsAppearance(0, 16);
    }

    public void setAppearanceLightStatusBars(boolean z2) {
        Window window = this.f1667d;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f1664a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & -8193);
        }
        this.f1664a.setSystemBarsAppearance(0, 8);
    }
}
