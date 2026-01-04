package o1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class u extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f6499a;

    public u(w wVar) {
        this.f6499a = wVar;
    }

    public void onAnimationEnd(Animator animator) {
        w wVar = this.f6499a;
        if (wVar.f6504c == animator) {
            wVar.f6504c = null;
        }
    }
}
