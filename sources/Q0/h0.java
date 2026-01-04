package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;

public final class h0 extends AnimatorListenerAdapter implements C0642F {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f6635a;

    /* renamed from: b  reason: collision with root package name */
    public final View f6636b;

    /* renamed from: c  reason: collision with root package name */
    public final View f6637c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6638d = true;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ j0 f6639e;

    public h0(j0 j0Var, ViewGroup viewGroup, View view, View view2) {
        this.f6639e = j0Var;
        this.f6635a = viewGroup;
        this.f6636b = view;
        this.f6637c = view2;
    }

    public final void a() {
        this.f6637c.setTag(R.id.save_overlay_view, (Object) null);
        this.f6635a.getOverlay().remove(this.f6636b);
        this.f6638d = false;
    }

    public void onAnimationEnd(Animator animator) {
        a();
    }

    public void onAnimationPause(Animator animator) {
        this.f6635a.getOverlay().remove(this.f6636b);
    }

    public void onAnimationResume(Animator animator) {
        View view = this.f6636b;
        if (view.getParent() == null) {
            this.f6635a.getOverlay().add(view);
        } else {
            this.f6639e.d();
        }
    }

    public void onAnimationStart(Animator animator, boolean z2) {
        if (z2) {
            View view = this.f6637c;
            View view2 = this.f6636b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f6635a.getOverlay().add(view2);
            this.f6638d = true;
        }
    }

    public void onTransitionCancel(C0640D d3) {
        if (this.f6638d) {
            a();
        }
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onAnimationEnd(Animator animator, boolean z2) {
        if (!z2) {
            a();
        }
    }

    public void onTransitionEnd(C0640D d3) {
        d3.v(this);
    }

    public void onTransitionStart(C0640D d3) {
    }

    public void onTransitionPause(C0640D d3) {
    }

    public void onTransitionResume(C0640D d3) {
    }
}
