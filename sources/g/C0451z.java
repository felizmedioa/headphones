package g;

import android.view.Window;
import m.l;
import m.y;

/* renamed from: g.z  reason: case insensitive filesystem */
public final class C0451z implements y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f5449a;

    public C0451z(M m2) {
        this.f5449a = m2;
    }

    public final boolean a(l lVar) {
        Window.Callback callback = this.f5449a.f5325l.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, lVar);
        return true;
    }

    public void onCloseMenu(l lVar, boolean z2) {
        this.f5449a.m(lVar);
    }
}
