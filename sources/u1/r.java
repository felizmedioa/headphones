package u1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class r extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f7077a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f7078b;

    public r(s sVar, boolean z2) {
        this.f7078b = sVar;
        this.f7077a = z2;
    }

    public void onAnimationEnd(Animator animator) {
        float f2;
        if (this.f7077a) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        s sVar = this.f7078b;
        s.a(sVar, f2);
        sVar.f7081c.resetClipBoundsAndCornerRadius();
    }

    public void onAnimationStart(Animator animator) {
        float f2;
        if (this.f7077a) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        s.a(this.f7078b, f2);
    }
}
