package n;

import android.view.ViewTreeObserver;

public final class P implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ T f6028a;

    public P(T t2) {
        this.f6028a = t2;
    }

    public void onGlobalLayout() {
        T t2 = this.f6028a;
        if (!t2.getInternalPopup().a()) {
            t2.f6044f.show(t2.getTextDirection(), t2.getTextAlignment());
        }
        ViewTreeObserver viewTreeObserver = t2.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
    }
}
