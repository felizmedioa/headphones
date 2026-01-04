package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.h  reason: case insensitive filesystem */
public final class C0318h extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.o f3799a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f3800b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3801c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0324n f3802d;

    public C0318h(View view, ViewPropertyAnimator viewPropertyAnimator, C0324n nVar, RecyclerView.o oVar) {
        this.f3802d = nVar;
        this.f3799a = oVar;
        this.f3800b = view;
        this.f3801c = viewPropertyAnimator;
    }

    public void onAnimationCancel(Animator animator) {
        this.f3800b.setAlpha(1.0f);
    }

    public void onAnimationEnd(Animator animator) {
        this.f3801c.setListener((Animator.AnimatorListener) null);
        C0324n nVar = this.f3802d;
        RecyclerView.o oVar = this.f3799a;
        nVar.dispatchAddFinished(oVar);
        nVar.f3835o.remove(oVar);
        nVar.n();
    }

    public void onAnimationStart(Animator animator) {
        this.f3802d.dispatchAddStarting(this.f3799a);
    }
}
