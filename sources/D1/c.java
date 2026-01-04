package D1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f796a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f797b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f798c;

    public c(boolean z2, View view, View view2) {
        this.f796a = z2;
        this.f797b = view;
        this.f798c = view2;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.f796a) {
            this.f797b.setVisibility(4);
            View view = this.f798c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
    }

    public void onAnimationStart(Animator animator) {
        if (this.f796a) {
            this.f797b.setVisibility(0);
            View view = this.f798c;
            view.setAlpha(0.0f);
            view.setVisibility(4);
        }
    }
}
