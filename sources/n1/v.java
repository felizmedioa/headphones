package n1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import w1.C0761h;

public abstract class v extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6325a;

    /* renamed from: b  reason: collision with root package name */
    public float f6326b;

    /* renamed from: c  reason: collision with root package name */
    public float f6327c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ y f6328d;

    public v(y yVar) {
        this.f6328d = yVar;
    }

    public abstract float a();

    public void onAnimationEnd(Animator animator) {
        float f2 = (float) ((int) this.f6327c);
        C0761h hVar = this.f6328d.f6343b;
        if (hVar != null) {
            hVar.setElevation(f2);
        }
        this.f6325a = false;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f2;
        boolean z2 = this.f6325a;
        y yVar = this.f6328d;
        if (!z2) {
            C0761h hVar = yVar.f6343b;
            if (hVar == null) {
                f2 = 0.0f;
            } else {
                f2 = hVar.f7319a.f7353n;
            }
            this.f6326b = f2;
            this.f6327c = a();
            this.f6325a = true;
        }
        float f3 = this.f6326b;
        float animatedFraction = (float) ((int) ((valueAnimator.getAnimatedFraction() * (this.f6327c - f3)) + f3));
        C0761h hVar2 = yVar.f6343b;
        if (hVar2 != null) {
            hVar2.setElevation(animatedFraction);
        }
    }
}
