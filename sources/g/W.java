package g;

import m.l;
import m.y;

public final class W implements y {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5357a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Y f5358b;

    public W(Y y2) {
        this.f5358b = y2;
    }

    public final boolean a(l lVar) {
        this.f5358b.f5361b.onMenuOpened(108, lVar);
        return true;
    }

    public void onCloseMenu(l lVar, boolean z2) {
        if (!this.f5357a) {
            this.f5357a = true;
            Y y2 = this.f5358b;
            y2.f5360a.dismissPopupMenus();
            y2.f5361b.onPanelClosed(108, lVar);
            this.f5357a = false;
        }
    }
}
