package o1;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: o1.k  reason: case insensitive filesystem */
public class C0623k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f6481a;

    /* renamed from: b  reason: collision with root package name */
    public final View f6482b;

    /* renamed from: c  reason: collision with root package name */
    public final float[] f6483c = new float[2];

    public C0623k(View view, View view2) {
        this.f6481a = view;
        this.f6482b = view2;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float[] fArr = this.f6483c;
        G.a(floatValue, fArr);
        View view = this.f6481a;
        if (view != null) {
            view.setAlpha(fArr[0]);
        }
        View view2 = this.f6482b;
        if (view2 != null) {
            view2.setAlpha(fArr[1]);
        }
    }
}
