package androidx.fragment.app;

import S.C0167x0;
import android.view.View;

public final class s0 implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f3333a;

    public s0(View view) {
        this.f3333a = view;
    }

    public void onViewAttachedToWindow(View view) {
        View view2 = this.f3333a;
        view2.removeOnAttachStateChangeListener(this);
        C0167x0.requestApplyInsets(view2);
    }

    public void onViewDetachedFromWindow(View view) {
    }
}
