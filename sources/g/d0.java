package g;

import S.K0;
import android.view.View;

public final class d0 implements K0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f5376a;

    public d0(e0 e0Var) {
        this.f5376a = e0Var;
    }

    public void onAnimationUpdate(View view) {
        ((View) this.f5376a.f5390e.getParent()).invalidate();
    }
}
