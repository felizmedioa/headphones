package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

public final class g0 extends AnimatorListenerAdapter implements C0642F {

    /* renamed from: a  reason: collision with root package name */
    public final View f6616a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6617b;

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup f6618c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6619d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6620e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6621f = false;

    public g0(View view, int i2) {
        this.f6616a = view;
        this.f6617b = i2;
        this.f6618c = (ViewGroup) view.getParent();
        this.f6619d = true;
        a(true);
    }

    public final void a(boolean z2) {
        ViewGroup viewGroup;
        if (this.f6619d && this.f6620e != z2 && (viewGroup = this.f6618c) != null) {
            this.f6620e = z2;
            C0673y.a(viewGroup, z2);
        }
    }

    public void onAnimationCancel(Animator animator) {
        this.f6621f = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.f6621f) {
            W.b(this.f6616a, this.f6617b);
            ViewGroup viewGroup = this.f6618c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        a(false);
    }

    public void onAnimationStart(Animator animator) {
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public void onTransitionPause(C0640D d3) {
        a(false);
        if (!this.f6621f) {
            W.b(this.f6616a, this.f6617b);
        }
    }

    public void onTransitionResume(C0640D d3) {
        a(true);
        if (!this.f6621f) {
            W.b(this.f6616a, 0);
        }
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onAnimationStart(Animator animator, boolean z2) {
        if (z2) {
            W.b(this.f6616a, 0);
            ViewGroup viewGroup = this.f6618c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    public void onTransitionEnd(C0640D d3) {
        d3.v(this);
    }

    public void onTransitionStart(C0640D d3) {
    }

    public void onAnimationEnd(Animator animator, boolean z2) {
        if (!z2) {
            if (!this.f6621f) {
                W.b(this.f6616a, this.f6617b);
                ViewGroup viewGroup = this.f6618c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            a(false);
        }
    }

    public void onAnimationRepeat(Animator animator) {
    }

    public void onTransitionCancel(C0640D d3) {
    }
}
