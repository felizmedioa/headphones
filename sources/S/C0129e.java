package S;

import android.content.Context;
import android.util.Log;
import android.view.SubMenu;
import android.view.View;
import m.o;
import m.p;

/* renamed from: S.e  reason: case insensitive filesystem */
public abstract class C0129e {

    /* renamed from: a  reason: collision with root package name */
    public C0125c f1617a;

    /* renamed from: b  reason: collision with root package name */
    public C0127d f1618b;

    public C0129e(Context context) {
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(p pVar) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public void refreshVisibility() {
        if (this.f1618b != null && f()) {
            ((o) this.f1618b).onActionProviderVisibilityChanged(b());
        }
    }

    public void reset() {
        this.f1618b = null;
        this.f1617a = null;
    }

    public void setSubUiVisibilityListener(C0125c cVar) {
        this.f1617a = cVar;
    }

    public void setVisibilityListener(C0127d dVar) {
        if (!(this.f1618b == null || dVar == null)) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f1618b = dVar;
    }

    public void subUiVisibilityChanged(boolean z2) {
        C0125c cVar = this.f1617a;
        if (cVar != null) {
            cVar.onSubUiVisibilityChanged(z2);
        }
    }

    public void onPrepareSubMenu(SubMenu subMenu) {
    }
}
