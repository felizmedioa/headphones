package g1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: g1.a  reason: case insensitive filesystem */
public final class C0457a extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0465i f5463a;

    public C0457a(C0465i iVar) {
        this.f5463a = iVar;
    }

    public void onAnimationEnd(Animator animator) {
        this.f5463a.destroyCircularRevealCache();
    }

    public void onAnimationStart(Animator animator) {
        this.f5463a.buildCircularRevealCache();
    }
}
