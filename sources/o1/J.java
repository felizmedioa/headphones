package o1;

import S.C0167x0;
import android.view.View;

public final class J implements View.OnAttachStateChangeListener {
    public void onViewAttachedToWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        C0167x0.requestApplyInsets(view);
    }

    public void onViewDetachedFromWindow(View view) {
    }
}
