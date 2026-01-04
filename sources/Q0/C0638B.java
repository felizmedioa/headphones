package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: q0.B  reason: case insensitive filesystem */
public final class C0638B extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0640D f6544a;

    public C0638B(C0640D d3) {
        this.f6544a = d3;
    }

    public void onAnimationEnd(Animator animator) {
        this.f6544a.l();
        animator.removeListener(this);
    }
}
