package g;

import S.C0167x0;
import S.H0;
import android.view.MenuItem;
import l.C0496a;
import l.C0497b;
import m.l;

public class B implements C0496a {

    /* renamed from: a  reason: collision with root package name */
    public final C0496a f5258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M f5259b;

    public B(M m2, C0496a aVar) {
        this.f5259b = m2;
        this.f5258a = aVar;
    }

    public final boolean a(C0497b bVar, l lVar) {
        return this.f5258a.a(bVar, lVar);
    }

    public final boolean b(C0497b bVar, l lVar) {
        C0167x0.requestApplyInsets(this.f5259b.f5291B);
        return this.f5258a.b(bVar, lVar);
    }

    public final boolean c(C0497b bVar, MenuItem menuItem) {
        return this.f5258a.c(bVar, menuItem);
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [g.m, java.lang.Object] */
    public void onDestroyActionMode(C0497b bVar) {
        this.f5258a.onDestroyActionMode(bVar);
        M m2 = this.f5259b;
        if (m2.f5336w != null) {
            m2.f5325l.getDecorView().removeCallbacks(m2.f5337x);
        }
        if (m2.f5335v != null) {
            H0 h02 = m2.f5338y;
            if (h02 != null) {
                h02.cancel();
            }
            H0 a3 = C0167x0.a(m2.f5335v);
            a3.a(0.0f);
            m2.f5338y = a3;
            a3.c(new C0426A(this));
        }
        m2.f5327n.onSupportActionModeFinished(m2.f5334u);
        m2.f5334u = null;
        C0167x0.requestApplyInsets(m2.f5291B);
        m2.D();
    }
}
