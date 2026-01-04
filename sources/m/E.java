package m;

import android.view.View;
import android.view.ViewTreeObserver;

public final class E implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ G f5698a;

    public E(G g2) {
        this.f5698a = g2;
    }

    public void onGlobalLayout() {
        G g2 = this.f5698a;
        if (g2.a() && !g2.f5706i.f6066E) {
            View view = g2.f5711n;
            if (view == null || !view.isShown()) {
                g2.dismiss();
            } else {
                g2.f5706i.show();
            }
        }
    }
}
