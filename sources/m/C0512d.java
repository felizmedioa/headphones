package m;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: m.d  reason: case insensitive filesystem */
public final class C0512d implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0515g f5748a;

    public C0512d(C0515g gVar) {
        this.f5748a = gVar;
    }

    public void onViewDetachedFromWindow(View view) {
        C0515g gVar = this.f5748a;
        ViewTreeObserver viewTreeObserver = gVar.f5777y;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                gVar.f5777y = view.getViewTreeObserver();
            }
            gVar.f5777y.removeGlobalOnLayoutListener(gVar.f5762j);
        }
        view.removeOnAttachStateChangeListener(this);
    }

    public void onViewAttachedToWindow(View view) {
    }
}
