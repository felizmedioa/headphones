package m;

import android.view.View;
import android.view.ViewTreeObserver;

public final class F implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ G f5699a;

    public F(G g2) {
        this.f5699a = g2;
    }

    public void onViewDetachedFromWindow(View view) {
        G g2 = this.f5699a;
        ViewTreeObserver viewTreeObserver = g2.f5713p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                g2.f5713p = view.getViewTreeObserver();
            }
            g2.f5713p.removeGlobalOnLayoutListener(g2.f5707j);
        }
        view.removeOnAttachStateChangeListener(this);
    }

    public void onViewAttachedToWindow(View view) {
    }
}
