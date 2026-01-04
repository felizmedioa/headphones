package A1;

import android.animation.ValueAnimator;
import com.google.android.material.internal.CheckableImageButton;

/* renamed from: A1.c  reason: case insensitive filesystem */
public final /* synthetic */ class C0018c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f135a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0022g f136b;

    public /* synthetic */ C0018c(C0022g gVar, int i2) {
        this.f135a = i2;
        this.f136b = gVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f135a) {
            case 0:
                C0022g gVar = this.f136b;
                gVar.getClass();
                gVar.f205d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                C0022g gVar2 = this.f136b;
                gVar2.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = gVar2.f205d;
                checkableImageButton.setScaleX(floatValue);
                checkableImageButton.setScaleY(floatValue);
                return;
        }
    }
}
