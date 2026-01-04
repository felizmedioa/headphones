package D1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import g1.C0465i;

public final class e extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0465i f800a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Drawable f801b;

    public e(C0465i iVar, Drawable drawable) {
        this.f800a = iVar;
        this.f801b = drawable;
    }

    public void onAnimationEnd(Animator animator) {
        this.f800a.setCircularRevealOverlayDrawable((Drawable) null);
    }

    public void onAnimationStart(Animator animator) {
        this.f800a.setCircularRevealOverlayDrawable(this.f801b);
    }
}
