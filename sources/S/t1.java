package S;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;

public final class t1 {

    /* renamed from: a  reason: collision with root package name */
    public final r1 f1669a;

    public t1(WindowInsetsController windowInsetsController) {
        this.f1669a = new q1(windowInsetsController, this, new C0124b0(windowInsetsController));
    }

    public void addOnControllableInsetsChangedListener(s1 s1Var) {
        this.f1669a.a();
    }

    public void controlWindowInsetsAnimation(int i2, long j2, Interpolator interpolator, CancellationSignal cancellationSignal, W0 w02) {
        long j3 = j2;
        int i3 = i2;
        r1 r1Var = this.f1669a;
        r1Var.b(i3, j3, interpolator, cancellationSignal);
    }

    public void hide(int i2) {
        this.f1669a.c(i2);
    }

    public void removeOnControllableInsetsChangedListener(s1 s1Var) {
        this.f1669a.e();
    }

    public void setAppearanceLightNavigationBars(boolean z2) {
        this.f1669a.setAppearanceLightNavigationBars(z2);
    }

    public void setAppearanceLightStatusBars(boolean z2) {
        this.f1669a.setAppearanceLightStatusBars(z2);
    }

    public void setSystemBarsBehavior(int i2) {
        this.f1669a.f(i2);
    }

    public void show(int i2) {
        this.f1669a.g(i2);
    }

    public t1(Window window, View view) {
        C0124b0 b0Var = new C0124b0(view);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            q1 q1Var = new q1(window.getInsetsController(), this, b0Var);
            q1Var.f1667d = window;
            this.f1669a = q1Var;
        } else if (i2 >= 26) {
            this.f1669a = new l1(window, b0Var);
        } else if (i2 >= 23) {
            this.f1669a = new l1(window, b0Var);
        } else {
            this.f1669a = new l1(window, b0Var);
        }
    }
}
