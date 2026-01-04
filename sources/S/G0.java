package S;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class G0 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ I0 f1539a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1540b;

    public G0(I0 i02, View view) {
        this.f1539a = i02;
        this.f1540b = view;
    }

    public void onAnimationCancel(Animator animator) {
        this.f1539a.onAnimationCancel(this.f1540b);
    }

    public void onAnimationEnd(Animator animator) {
        this.f1539a.onAnimationEnd(this.f1540b);
    }

    public void onAnimationStart(Animator animator) {
        this.f1539a.onAnimationStart(this.f1540b);
    }
}
