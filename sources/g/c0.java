package g;

import S.J0;
import android.view.View;

public final class c0 extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f5375a;

    public c0(e0 e0Var) {
        this.f5375a = e0Var;
    }

    public void onAnimationEnd(View view) {
        e0 e0Var = this.f5375a;
        e0Var.f5410z = null;
        e0Var.f5390e.requestLayout();
    }
}
