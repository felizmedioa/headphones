package A1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class p extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f160a;

    public p(q qVar) {
        this.f160a = qVar;
    }

    public void onAnimationEnd(Animator animator) {
        q qVar = this.f160a;
        qVar.m();
        qVar.f173r.start();
    }
}
