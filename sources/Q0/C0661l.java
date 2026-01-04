package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Paint;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

/* renamed from: q0.l  reason: case insensitive filesystem */
public final class C0661l extends AnimatorListenerAdapter implements C0642F {

    /* renamed from: a  reason: collision with root package name */
    public final View f6665a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6666b = false;

    public C0661l(View view) {
        this.f6665a = view;
    }

    public void onAnimationCancel(Animator animator) {
        W.f6604a.setTransitionAlpha(this.f6665a, 1.0f);
    }

    public void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    public void onAnimationStart(Animator animator) {
        View view = this.f6665a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f6666b = true;
            view.setLayerType(2, (Paint) null);
        }
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public void onTransitionPause(C0640D d3) {
        float f2;
        View view = this.f6665a;
        if (view.getVisibility() == 0) {
            f2 = W.f6604a.a(view);
        } else {
            f2 = 0.0f;
        }
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(f2));
    }

    public void onTransitionResume(C0640D d3) {
        this.f6665a.setTag(R.id.transition_pause_alpha, (Object) null);
    }

    public void onTransitionStart(C0640D d3) {
    }

    public void onAnimationEnd(Animator animator, boolean z2) {
        boolean z3 = this.f6666b;
        View view = this.f6665a;
        if (z3) {
            view.setLayerType(0, (Paint) null);
        }
        if (!z2) {
            a0 a0Var = W.f6604a;
            a0Var.setTransitionAlpha(view, 1.0f);
            a0Var.clearNonTransitionAlpha(view);
        }
    }

    public void onTransitionEnd(C0640D d3) {
    }

    public void onTransitionStart(C0640D d3, boolean z2) {
    }

    public void onTransitionCancel(C0640D d3) {
    }
}
