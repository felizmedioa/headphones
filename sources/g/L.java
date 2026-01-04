package g;

import android.view.Window;
import m.l;
import m.y;

public final class L implements y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f5286a;

    public L(M m2) {
        this.f5286a = m2;
    }

    public final boolean a(l lVar) {
        Window.Callback callback;
        if (lVar != lVar.h()) {
            return true;
        }
        M m2 = this.f5286a;
        if (!m2.f5296G || (callback = m2.f5325l.getCallback()) == null || m2.f5306R) {
            return true;
        }
        callback.onMenuOpened(108, lVar);
        return true;
    }

    public void onCloseMenu(l lVar, boolean z2) {
        boolean z3;
        int i2;
        K k2;
        l h = lVar.h();
        int i3 = 0;
        if (h != lVar) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            lVar = h;
        }
        M m2 = this.f5286a;
        K[] kArr = m2.f5302M;
        if (kArr != null) {
            i2 = kArr.length;
        } else {
            i2 = 0;
        }
        while (true) {
            if (i3 < i2) {
                k2 = kArr[i3];
                if (k2 != null && k2.h == lVar) {
                    break;
                }
                i3++;
            } else {
                k2 = null;
                break;
            }
        }
        if (k2 == null) {
            return;
        }
        if (z3) {
            m2.l(k2.f5271a, k2, h);
            m2.n(k2, true);
            return;
        }
        m2.n(k2, z2);
    }
}
