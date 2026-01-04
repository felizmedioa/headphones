package S;

import B0.q;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: S.a0  reason: case insensitive filesystem */
public final class C0122a0 extends q {

    /* renamed from: c  reason: collision with root package name */
    public View f1599c;

    /* renamed from: d  reason: collision with root package name */
    public WindowInsetsController f1600d;

    public final void m() {
        WindowInsetsController windowInsetsController = this.f1600d;
        View view = this.f1599c;
        if (windowInsetsController == null) {
            if (view != null) {
                windowInsetsController = view.getWindowInsetsController();
            } else {
                windowInsetsController = null;
            }
        }
        if (windowInsetsController != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            Z z2 = new Z(0, atomicBoolean);
            windowInsetsController.addOnControllableInsetsChangedListener(z2);
            if (!atomicBoolean.get() && view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(z2);
            windowInsetsController.hide(WindowInsets.Type.ime());
            return;
        }
        super.m();
    }

    public final void n() {
        View view = this.f1599c;
        if (view != null && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
        }
        WindowInsetsController windowInsetsController = this.f1600d;
        if (windowInsetsController == null) {
            if (view != null) {
                windowInsetsController = view.getWindowInsetsController();
            } else {
                windowInsetsController = null;
            }
        }
        if (windowInsetsController != null) {
            windowInsetsController.show(WindowInsets.Type.ime());
        } else {
            super.n();
        }
    }
}
