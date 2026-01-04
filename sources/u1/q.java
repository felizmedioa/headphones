package u1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class q extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f7076a;

    public q(s sVar) {
        this.f7076a = sVar;
    }

    public void onAnimationEnd(Animator animator) {
        s sVar = this.f7076a;
        sVar.f7081c.setVisibility(8);
        if (!sVar.f7079a.b()) {
            sVar.f7079a.clearFocusAndHideKeyboard();
        }
        sVar.f7079a.setTransitionState(k.f7063b);
    }

    public void onAnimationStart(Animator animator) {
        this.f7076a.f7079a.setTransitionState(k.f7062a);
    }
}
