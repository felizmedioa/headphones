package g;

import S.C0167x0;
import S.J0;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import l.C0496a;

public final class b0 extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f5374a;

    public b0(e0 e0Var) {
        this.f5374a = e0Var;
    }

    public void onAnimationEnd(View view) {
        View view2;
        e0 e0Var = this.f5374a;
        if (e0Var.f5405u && (view2 = e0Var.h) != null) {
            view2.setTranslationY(0.0f);
            e0Var.f5390e.setTranslationY(0.0f);
        }
        e0Var.f5390e.setVisibility(8);
        e0Var.f5390e.setTransitioning(false);
        e0Var.f5410z = null;
        C0496a aVar = e0Var.f5400p;
        if (aVar != null) {
            aVar.onDestroyActionMode(e0Var.f5399o);
            e0Var.f5399o = null;
            e0Var.f5400p = null;
        }
        ActionBarOverlayLayout actionBarOverlayLayout = e0Var.f5389d;
        if (actionBarOverlayLayout != null) {
            C0167x0.requestApplyInsets(actionBarOverlayLayout);
        }
    }
}
