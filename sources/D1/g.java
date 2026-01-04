package D1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f803a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f804b;

    public g(View view, boolean z2) {
        this.f803a = z2;
        this.f804b = view;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.f803a) {
            this.f804b.setVisibility(4);
        }
    }

    public void onAnimationStart(Animator animator) {
        if (this.f803a) {
            this.f804b.setVisibility(0);
        }
    }
}
