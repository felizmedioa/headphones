package n;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a;
import m.j;
import m.l;

public final class D1 implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Toolbar f5950a;

    public D1(Toolbar toolbar) {
        this.f5950a = toolbar;
    }

    public final boolean a(l lVar, MenuItem menuItem) {
        j jVar = this.f5950a.f2500O;
        if (jVar == null || !jVar.a(lVar, menuItem)) {
            return false;
        }
        return true;
    }

    public void onMenuModeChange(l lVar) {
        Toolbar toolbar = this.f5950a;
        a aVar = toolbar.f2506a.f2367t;
        if (aVar == null || !aVar.j()) {
            toolbar.f2493G.onPrepareMenu(lVar);
        }
        j jVar = toolbar.f2500O;
        if (jVar != null) {
            jVar.onMenuModeChange(lVar);
        }
    }
}
