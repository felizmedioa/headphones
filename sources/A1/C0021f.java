package A1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: A1.f  reason: case insensitive filesystem */
public final class C0021f extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0022g f140a;

    public C0021f(C0022g gVar) {
        this.f140a = gVar;
    }

    public void onAnimationEnd(Animator animator) {
        this.f140a.f203b.h(false);
    }
}
