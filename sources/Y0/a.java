package Y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;

public final class a extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HideBottomViewOnScrollBehavior f1915a;

    public a(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior) {
        this.f1915a = hideBottomViewOnScrollBehavior;
    }

    public void onAnimationEnd(Animator animator) {
        this.f1915a.f4367i = null;
    }
}
