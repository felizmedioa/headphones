package g;

import S.C0167x0;
import S.H0;
import android.view.ViewGroup;

/* renamed from: g.w  reason: case insensitive filesystem */
public final class C0448w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f5446a;

    public C0448w(M m2) {
        this.f5446a = m2;
    }

    public void run() {
        boolean z2;
        ViewGroup viewGroup;
        M m2 = this.f5446a;
        m2.f5336w.showAtLocation(m2.f5335v, 55, 0, 0);
        H0 h02 = m2.f5338y;
        if (h02 != null) {
            h02.cancel();
        }
        if (!m2.f5290A || (viewGroup = m2.f5291B) == null || !viewGroup.isLaidOut()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            m2.f5335v.setAlpha(0.0f);
            H0 a3 = C0167x0.a(m2.f5335v);
            a3.a(1.0f);
            m2.f5338y = a3;
            a3.c(new C0447v(this));
            return;
        }
        m2.f5335v.setAlpha(1.0f);
        m2.f5335v.setVisibility(0);
    }
}
