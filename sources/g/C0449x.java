package g;

import S.C0167x0;
import S.I0;
import S.J0;
import android.view.View;

/* renamed from: g.x  reason: case insensitive filesystem */
public final class C0449x extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f5447a;

    public C0449x(M m2) {
        this.f5447a = m2;
    }

    public void onAnimationEnd(View view) {
        M m2 = this.f5447a;
        m2.f5335v.setAlpha(1.0f);
        m2.f5338y.c((I0) null);
        m2.f5338y = null;
    }

    public void onAnimationStart(View view) {
        M m2 = this.f5447a;
        m2.f5335v.setVisibility(0);
        if (m2.f5335v.getParent() instanceof View) {
            C0167x0.requestApplyInsets((View) m2.f5335v.getParent());
        }
    }
}
