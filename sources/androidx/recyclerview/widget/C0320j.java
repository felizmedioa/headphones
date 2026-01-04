package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.j  reason: case insensitive filesystem */
public final class C0320j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0322l f3809a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3810b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3811c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0324n f3812d;

    public C0320j(C0324n nVar, C0322l lVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f3812d = nVar;
        this.f3809a = lVar;
        this.f3810b = viewPropertyAnimator;
        this.f3811c = view;
    }

    public void onAnimationEnd(Animator animator) {
        this.f3810b.setListener((Animator.AnimatorListener) null);
        View view = this.f3811c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C0322l lVar = this.f3809a;
        RecyclerView.o oVar = lVar.f3817a;
        C0324n nVar = this.f3812d;
        nVar.dispatchChangeFinished(oVar, true);
        nVar.f3838r.remove(lVar.f3817a);
        nVar.n();
    }

    public void onAnimationStart(Animator animator) {
        this.f3812d.dispatchChangeStarting(this.f3809a.f3817a, true);
    }
}
