package S;

import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.animation.Interpolator;

public class l1 extends r1 {

    /* renamed from: a  reason: collision with root package name */
    public final Window f1653a;

    /* renamed from: b  reason: collision with root package name */
    public final C0124b0 f1654b;

    public l1(Window window, C0124b0 b0Var) {
        this.f1653a = window;
        this.f1654b = b0Var;
    }

    public final void c(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                if (i3 == 1) {
                    h(4);
                } else if (i3 == 2) {
                    h(2);
                } else if (i3 == 8) {
                    this.f1654b.hide();
                }
            }
        }
    }

    public final void f(int i2) {
        if (i2 == 0) {
            i(6144);
        } else if (i2 == 1) {
            i(4096);
            h(2048);
        } else if (i2 == 2) {
            i(2048);
            h(4096);
        }
    }

    public final void g(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                if (i3 == 1) {
                    i(4);
                    this.f1653a.clearFlags(1024);
                } else if (i3 == 2) {
                    i(2);
                } else if (i3 == 8) {
                    this.f1654b.show();
                }
            }
        }
    }

    public final void h(int i2) {
        View decorView = this.f1653a.getDecorView();
        decorView.setSystemUiVisibility(i2 | decorView.getSystemUiVisibility());
    }

    public final void i(int i2) {
        View decorView = this.f1653a.getDecorView();
        decorView.setSystemUiVisibility((~i2) & decorView.getSystemUiVisibility());
    }

    public final void a() {
    }

    public final void e() {
    }

    public final void b(int i2, long j2, Interpolator interpolator, CancellationSignal cancellationSignal) {
    }
}
