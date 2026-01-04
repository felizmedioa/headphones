package S;

import K.c;
import S.N0;
import S.Y0;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.util.Objects;

public final class R0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final N0.b f1565a;

    /* renamed from: b  reason: collision with root package name */
    public Y0 f1566b;

    public R0(View view, N0.b bVar) {
        Y0 y02;
        this.f1565a = bVar;
        Y0 i2 = C0167x0.i(view);
        if (i2 != null) {
            y02 = new Y0.a(i2).f1590a.b();
        } else {
            y02 = null;
        }
        this.f1566b = y02;
    }

    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        j1 j1Var;
        Interpolator interpolator;
        View view2 = view;
        WindowInsets windowInsets2 = windowInsets;
        if (!view2.isLaidOut()) {
            this.f1566b = Y0.g(view, windowInsets);
            return S0.h(view, windowInsets);
        }
        Y0 g2 = Y0.g(view, windowInsets);
        if (this.f1566b == null) {
            this.f1566b = C0167x0.i(view2);
        }
        if (this.f1566b == null) {
            this.f1566b = g2;
            return S0.h(view, windowInsets);
        }
        N0.b i2 = S0.i(view2);
        if (i2 != null && Objects.equals(i2.f1550a, windowInsets2)) {
            return S0.h(view, windowInsets);
        }
        Y0 y02 = this.f1566b;
        int i3 = 1;
        int i4 = 0;
        while (true) {
            j1Var = g2.f1589a;
            if (i3 > 256) {
                break;
            }
            if (!j1Var.g(i3).equals(y02.f1589a.g(i3))) {
                i4 |= i3;
            }
            i3 <<= 1;
        }
        if (i4 == 0) {
            return S0.h(view, windowInsets);
        }
        Y0 y03 = this.f1566b;
        if ((i4 & 8) == 0) {
            interpolator = S0.f1569g;
        } else if (j1Var.g(8).f1199d > y03.f1589a.g(8).f1199d) {
            interpolator = S0.f1567e;
        } else {
            interpolator = S0.f1568f;
        }
        N0 n02 = new N0(i4, interpolator, 160);
        n02.setFraction(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(n02.f1547a.a());
        c g3 = j1Var.g(i4);
        c g4 = y03.f1589a.g(i4);
        int min = Math.min(g3.f1196a, g4.f1196a);
        int i5 = g3.f1197b;
        int i6 = g4.f1197b;
        int min2 = Math.min(i5, i6);
        int i7 = g3.f1198c;
        int i8 = g4.f1198c;
        Y0 y04 = g2;
        int min3 = Math.min(i7, i8);
        Y0 y05 = y03;
        int i9 = g3.f1199d;
        int i10 = i4;
        int i11 = g4.f1199d;
        N0.a aVar = new N0.a(c.b(min, min2, min3, Math.min(i9, i11)), c.b(Math.max(g3.f1196a, g4.f1196a), Math.max(i5, i6), Math.max(i7, i8), Math.max(i9, i11)));
        S0.e(view2, n02, windowInsets2, false);
        Y0 y06 = y04;
        duration.addUpdateListener(new O0(n02, y06, y05, i10, view2));
        duration.addListener(new P0(n02, view2));
        V.a(view2, new Q0(view2, n02, aVar, duration));
        this.f1566b = y06;
        return S0.h(view, windowInsets);
    }
}
