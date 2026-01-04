package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.i  reason: case insensitive filesystem */
public final class C0319i extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.o f3803a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3804b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3805c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3806d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3807e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0324n f3808f;

    public C0319i(C0324n nVar, RecyclerView.o oVar, int i2, View view, int i3, ViewPropertyAnimator viewPropertyAnimator) {
        this.f3808f = nVar;
        this.f3803a = oVar;
        this.f3804b = i2;
        this.f3805c = view;
        this.f3806d = i3;
        this.f3807e = viewPropertyAnimator;
    }

    public void onAnimationCancel(Animator animator) {
        int i2 = this.f3804b;
        View view = this.f3805c;
        if (i2 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f3806d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    public void onAnimationEnd(Animator animator) {
        this.f3807e.setListener((Animator.AnimatorListener) null);
        C0324n nVar = this.f3808f;
        RecyclerView.o oVar = this.f3803a;
        nVar.dispatchMoveFinished(oVar);
        nVar.f3836p.remove(oVar);
        nVar.n();
    }

    public void onAnimationStart(Animator animator) {
        this.f3808f.dispatchMoveStarting(this.f3803a);
    }
}
