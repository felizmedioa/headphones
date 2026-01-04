package n;

import B0.q;
import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import g.V;
import m.j;
import m.l;

/* renamed from: n.q  reason: case insensitive filesystem */
public final class C0575q implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f6180a;

    public C0575q(ActionMenuView actionMenuView) {
        this.f6180a = actionMenuView;
    }

    public final boolean a(l lVar, MenuItem menuItem) {
        boolean z2;
        r rVar = this.f6180a.f2362A;
        if (rVar != null) {
            Toolbar toolbar = (Toolbar) ((q) rVar).f279b;
            if (toolbar.f2493G.a()) {
                z2 = true;
            } else {
                G1 g12 = toolbar.f2495I;
                if (g12 != null) {
                    z2 = ((V) g12).f5356a.f5361b.onMenuItemSelected(0, menuItem);
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public void onMenuModeChange(l lVar) {
        j jVar = this.f6180a.f2369v;
        if (jVar != null) {
            jVar.onMenuModeChange(lVar);
        }
    }
}
