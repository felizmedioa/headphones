package u1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;

/* renamed from: u1.c  reason: case insensitive filesystem */
public final class C0742c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f7051a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f7052b;

    public C0742c(View view, AnimatorSet animatorSet) {
        this.f7051a = view;
        this.f7052b = animatorSet;
    }

    public void onAnimationEnd(Animator animator) {
        this.f7051a.setVisibility(8);
        this.f7052b.start();
    }
}
