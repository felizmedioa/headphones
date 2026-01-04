package m;

import android.widget.PopupWindow;

public final class w implements PopupWindow.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f5870a;

    public w(x xVar) {
        this.f5870a = xVar;
    }

    public void onDismiss() {
        this.f5870a.c();
    }
}
