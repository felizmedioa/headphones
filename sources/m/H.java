package m;

import I.c;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

public class H extends l implements SubMenu {

    /* renamed from: B  reason: collision with root package name */
    public final l f5719B;

    /* renamed from: C  reason: collision with root package name */
    public final p f5720C;

    public H(Context context, l lVar, p pVar) {
        super(context);
        this.f5719B = lVar;
        this.f5720C = pVar;
    }

    public final boolean b(p pVar) {
        return this.f5719B.b(pVar);
    }

    public final boolean c(l lVar, MenuItem menuItem) {
        if (super.c(lVar, menuItem) || this.f5719B.c(lVar, menuItem)) {
            return true;
        }
        return false;
    }

    public final boolean d(p pVar) {
        return this.f5719B.d(pVar);
    }

    public final String g() {
        int i2;
        p pVar = this.f5720C;
        if (pVar != null) {
            i2 = pVar.f5834a;
        } else {
            i2 = 0;
        }
        if (i2 == 0) {
            return null;
        }
        return c.h(i2, "android:menu:actionviewstates:");
    }

    public final MenuItem getItem() {
        return this.f5720C;
    }

    public final l h() {
        return this.f5719B.h();
    }

    public final boolean j() {
        return this.f5719B.j();
    }

    public final boolean k() {
        return this.f5719B.k();
    }

    public final boolean l() {
        return this.f5719B.l();
    }

    public void setCallback(j jVar) {
        this.f5719B.setCallback(jVar);
    }

    public void setGroupDividerEnabled(boolean z2) {
        this.f5719B.setGroupDividerEnabled(z2);
    }

    public final SubMenu setHeaderIcon(Drawable drawable) {
        o(0, (CharSequence) null, 0, drawable, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        o(0, charSequence, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderView(View view) {
        o(0, (CharSequence) null, 0, (Drawable) null, view);
        return this;
    }

    public final SubMenu setIcon(Drawable drawable) {
        this.f5720C.setIcon(drawable);
        return this;
    }

    public void setQwertyMode(boolean z2) {
        this.f5719B.setQwertyMode(z2);
    }

    public void setShortcutsVisible(boolean z2) {
        this.f5719B.setShortcutsVisible(z2);
    }

    public final SubMenu setHeaderIcon(int i2) {
        o(0, (CharSequence) null, i2, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(int i2) {
        o(i2, (CharSequence) null, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setIcon(int i2) {
        this.f5720C.setIcon(i2);
        return this;
    }
}
