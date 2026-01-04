package m;

import android.view.MenuItem;

public final class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f5865a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f5866b;

    public t(u uVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f5866b = uVar;
        this.f5865a = onMenuItemClickListener;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f5865a.onMenuItemClick(this.f5866b.g(menuItem));
    }
}
