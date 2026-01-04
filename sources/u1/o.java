package u1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class o extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f7074a;

    public o(s sVar) {
        this.f7074a = sVar;
    }

    public void onAnimationEnd(Animator animator) {
        s sVar = this.f7074a;
        sVar.f7081c.setVisibility(8);
        if (!sVar.f7079a.b()) {
            sVar.f7079a.clearFocusAndHideKeyboard();
        }
        sVar.f7079a.setTransitionState(k.f7063b);
    }

    public void onAnimationStart(Animator animator) {
        this.f7074a.f7079a.setTransitionState(k.f7062a);
    }
}
