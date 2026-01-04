package q1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* renamed from: q1.j  reason: case insensitive filesystem */
public final class C0684j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6704a;

    public C0684j(View view) {
        this.f6704a = view;
    }

    public void onAnimationEnd(Animator animator) {
        View view = this.f6704a;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
