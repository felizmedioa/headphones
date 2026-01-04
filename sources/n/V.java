package n;

import android.view.ViewTreeObserver;
import n.T;

public final class V implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ T.b f6055a;

    public V(T.b bVar) {
        this.f6055a = bVar;
    }

    public void onGlobalLayout() {
        T.b bVar = this.f6055a;
        T t2 = T.this;
        if (!t2.isAttachedToWindow() || !t2.getGlobalVisibleRect(bVar.f6050L)) {
            bVar.dismiss();
            return;
        }
        bVar.i();
        V.super.show();
    }
}
