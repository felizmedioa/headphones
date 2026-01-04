package m;

import S.C0127d;
import S.C0129e;
import android.content.Context;
import android.view.ActionProvider;
import android.view.SubMenu;
import android.view.View;

public final class q extends C0129e implements ActionProvider.VisibilityListener {

    /* renamed from: c  reason: collision with root package name */
    public C0127d f5859c;

    /* renamed from: d  reason: collision with root package name */
    public final ActionProvider f5860d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ u f5861e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(u uVar, Context context, ActionProvider actionProvider) {
        super(context);
        this.f5861e = uVar;
        this.f5860d = actionProvider;
    }

    public final boolean a() {
        return this.f5860d.hasSubMenu();
    }

    public final boolean b() {
        return this.f5860d.isVisible();
    }

    public final View c() {
        return this.f5860d.onCreateActionView();
    }

    public final View d(p pVar) {
        return this.f5860d.onCreateActionView(pVar);
    }

    public final boolean e() {
        return this.f5860d.onPerformDefaultAction();
    }

    public final boolean f() {
        return this.f5860d.overridesItemVisibility();
    }

    public void onActionProviderVisibilityChanged(boolean z2) {
        C0127d dVar = this.f5859c;
        if (dVar != null) {
            ((o) dVar).onActionProviderVisibilityChanged(z2);
        }
    }

    public void onPrepareSubMenu(SubMenu subMenu) {
        this.f5861e.getClass();
        this.f5860d.onPrepareSubMenu(subMenu);
    }

    public void refreshVisibility() {
        this.f5860d.refreshVisibility();
    }

    public void setVisibilityListener(C0127d dVar) {
        q qVar;
        this.f5859c = dVar;
        if (dVar != null) {
            qVar = this;
        } else {
            qVar = null;
        }
        this.f5860d.setVisibilityListener(qVar);
    }
}
