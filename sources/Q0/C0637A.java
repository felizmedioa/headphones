package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import s.C0699b;

/* renamed from: q0.A  reason: case insensitive filesystem */
public final class C0637A extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0699b f6542a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0640D f6543b;

    public C0637A(C0640D d3, C0699b bVar) {
        this.f6543b = d3;
        this.f6542a = bVar;
    }

    public void onAnimationEnd(Animator animator) {
        this.f6542a.remove(animator);
        this.f6543b.f6568o.remove(animator);
    }

    public void onAnimationStart(Animator animator) {
        this.f6543b.f6568o.add(animator);
    }
}
