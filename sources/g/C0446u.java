package g;

import S.H0;
import m.l;
import n.C0585u0;
import n.C0587v0;

/* renamed from: g.u  reason: case insensitive filesystem */
public final class C0446u implements C0585u0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f5444a;

    public C0446u(M m2) {
        this.f5444a = m2;
    }

    public void onDetachedFromWindow() {
        M m2 = this.f5444a;
        C0587v0 v0Var = m2.f5331r;
        if (v0Var != null) {
            v0Var.dismissPopups();
        }
        if (m2.f5336w != null) {
            m2.f5325l.getDecorView().removeCallbacks(m2.f5337x);
            if (m2.f5336w.isShowing()) {
                try {
                    m2.f5336w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            m2.f5336w = null;
        }
        H0 h02 = m2.f5338y;
        if (h02 != null) {
            h02.cancel();
        }
        l lVar = m2.v(0).h;
        if (lVar != null) {
            lVar.close();
        }
    }

    public void onAttachedFromWindow() {
    }
}
