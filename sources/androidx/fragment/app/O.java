package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

public final class O implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t0 f3216a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ P f3217b;

    public O(P p2, t0 t0Var) {
        this.f3217b = p2;
        this.f3216a = t0Var;
    }

    public void onViewAttachedToWindow(View view) {
        t0 t0Var = this.f3216a;
        t0Var.k();
        C0277q.h((ViewGroup) t0Var.f3337c.f3082I.getParent(), this.f3217b.f3218a.D()).g();
    }

    public void onViewDetachedFromWindow(View view) {
    }
}
