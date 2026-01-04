package S;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class P0 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ N0 f1557a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1558b;

    public P0(N0 n02, View view) {
        this.f1557a = n02;
        this.f1558b = view;
    }

    public void onAnimationEnd(Animator animator) {
        N0 n02 = this.f1557a;
        n02.setFraction(1.0f);
        S0.d(n02, this.f1558b);
    }
}
