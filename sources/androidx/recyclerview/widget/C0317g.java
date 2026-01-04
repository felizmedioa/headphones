package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.g  reason: case insensitive filesystem */
public final class C0317g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.o f3795a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3796b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3797c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0324n f3798d;

    public C0317g(View view, ViewPropertyAnimator viewPropertyAnimator, C0324n nVar, RecyclerView.o oVar) {
        this.f3798d = nVar;
        this.f3795a = oVar;
        this.f3796b = viewPropertyAnimator;
        this.f3797c = view;
    }

    public void onAnimationEnd(Animator animator) {
        this.f3796b.setListener((Animator.AnimatorListener) null);
        this.f3797c.setAlpha(1.0f);
        C0324n nVar = this.f3798d;
        RecyclerView.o oVar = this.f3795a;
        nVar.dispatchRemoveFinished(oVar);
        nVar.f3837q.remove(oVar);
        nVar.n();
    }

    public void onAnimationStart(Animator animator) {
        this.f3798d.dispatchRemoveStarting(this.f3795a);
    }
}
