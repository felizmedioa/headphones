package g;

import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import m.j;
import m.l;

public final class X implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Y f5359a;

    public X(Y y2) {
        this.f5359a = y2;
    }

    public final boolean a(l lVar, MenuItem menuItem) {
        return false;
    }

    public void onMenuModeChange(l lVar) {
        Y y2 = this.f5359a;
        boolean n2 = y2.f5360a.f2602a.n();
        Window.Callback callback = y2.f5361b;
        if (n2) {
            callback.onPanelClosed(108, lVar);
        } else if (callback.onPreparePanel(0, (View) null, lVar)) {
            callback.onMenuOpened(108, lVar);
        }
    }
}
