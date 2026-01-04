package A1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: A1.e  reason: case insensitive filesystem */
public final class C0020e extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0022g f139a;

    public C0020e(C0022g gVar) {
        this.f139a = gVar;
    }

    public void onAnimationStart(Animator animator) {
        this.f139a.f203b.h(true);
    }
}
