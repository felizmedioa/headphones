package A1;

import android.animation.ValueAnimator;
import com.google.android.material.textfield.TextInputLayout;

public final class J implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f127a;

    public J(TextInputLayout textInputLayout) {
        this.f127a = textInputLayout;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f127a.f4866v0.setExpansionFraction(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
