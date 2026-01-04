package n;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import n.T;

public final class W implements PopupWindow.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ V f6057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ T.b f6058b;

    public W(T.b bVar, V v2) {
        this.f6058b = bVar;
        this.f6057a = v2;
    }

    public void onDismiss() {
        ViewTreeObserver viewTreeObserver = T.this.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f6057a);
        }
    }
}
