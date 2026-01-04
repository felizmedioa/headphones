package n1;

import android.animation.Animator;

/* renamed from: n1.a  reason: case insensitive filesystem */
public final class C0601a {

    /* renamed from: a  reason: collision with root package name */
    public Animator f6277a;

    public void cancelCurrent() {
        Animator animator = this.f6277a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void clear() {
        this.f6277a = null;
    }

    public void onNextAnimationStart(Animator animator) {
        cancelCurrent();
        this.f6277a = animator;
    }
}
