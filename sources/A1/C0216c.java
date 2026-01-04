package a1;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import w1.C0761h;

/* renamed from: a1.c  reason: case insensitive filesystem */
public final class C0216c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f2080a;

    public C0216c(BottomSheetBehavior bottomSheetBehavior) {
        this.f2080a = bottomSheetBehavior;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C0761h hVar = this.f2080a.f4448j;
        if (hVar != null) {
            hVar.setInterpolation(floatValue);
        }
    }
}
