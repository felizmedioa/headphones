package g;

import S.C0167x0;
import S.I0;
import S.J0;
import android.view.View;
import android.widget.PopupWindow;

/* renamed from: g.A  reason: case insensitive filesystem */
public final class C0426A extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ B f5257a;

    public C0426A(B b3) {
        this.f5257a = b3;
    }

    public void onAnimationEnd(View view) {
        M m2 = this.f5257a.f5259b;
        m2.f5335v.setVisibility(8);
        PopupWindow popupWindow = m2.f5336w;
        if (popupWindow != null) {
            popupWindow.dismiss();
        } else if (m2.f5335v.getParent() instanceof View) {
            C0167x0.requestApplyInsets((View) m2.f5335v.getParent());
        }
        m2.f5335v.killMode();
        m2.f5338y.c((I0) null);
        m2.f5338y = null;
        C0167x0.requestApplyInsets(m2.f5291B);
    }
}
