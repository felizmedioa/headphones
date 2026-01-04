package m;

import android.view.MenuItem;

public final class s implements MenuItem.OnActionExpandListener {

    /* renamed from: a  reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f5863a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f5864b;

    public s(u uVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f5864b = uVar;
        this.f5863a = onActionExpandListener;
    }

    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f5863a.onMenuItemActionCollapse(this.f5864b.g(menuItem));
    }

    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f5863a.onMenuItemActionExpand(this.f5864b.g(menuItem));
    }
}
