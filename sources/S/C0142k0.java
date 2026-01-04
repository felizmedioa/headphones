package S;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: S.k0  reason: case insensitive filesystem */
public final class C0142k0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public Y0 f1645a = null;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1646b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ S f1647c;

    public C0142k0(View view, S s2) {
        this.f1646b = view;
        this.f1647c = s2;
    }

    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Y0 g2 = Y0.g(view, windowInsets);
        int i2 = Build.VERSION.SDK_INT;
        S s2 = this.f1647c;
        if (i2 < 30) {
            C0144l0.a(windowInsets, this.f1646b);
            if (g2.equals(this.f1645a)) {
                return s2.i(view, g2).f();
            }
        }
        this.f1645a = g2;
        Y0 i3 = s2.i(view, g2);
        if (i2 >= 30) {
            return i3.f();
        }
        C0167x0.requestApplyInsets(view);
        return i3.f();
    }
}
