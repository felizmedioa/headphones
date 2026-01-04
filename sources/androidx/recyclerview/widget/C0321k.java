package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.k  reason: case insensitive filesystem */
public final class C0321k extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0322l f3813a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3814b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3815c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0324n f3816d;

    public C0321k(C0324n nVar, C0322l lVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f3816d = nVar;
        this.f3813a = lVar;
        this.f3814b = viewPropertyAnimator;
        this.f3815c = view;
    }

    public void onAnimationEnd(Animator animator) {
        this.f3814b.setListener((Animator.AnimatorListener) null);
        View view = this.f3815c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C0322l lVar = this.f3813a;
        RecyclerView.o oVar = lVar.f3818b;
        C0324n nVar = this.f3816d;
        nVar.dispatchChangeFinished(oVar, false);
        nVar.f3838r.remove(lVar.f3818b);
        nVar.n();
    }

    public void onAnimationStart(Animator animator) {
        this.f3816d.dispatchChangeStarting(this.f3813a.f3818b, false);
    }
}
