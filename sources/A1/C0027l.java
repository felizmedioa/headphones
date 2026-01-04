package A1;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import c1.d;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import i.n;
import o1.C0622j;

/* renamed from: A1.l  reason: case insensitive filesystem */
public final /* synthetic */ class C0027l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f153a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f154b;

    public /* synthetic */ C0027l(int i2, Object obj) {
        this.f153a = i2;
        this.f154b = obj;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f154b;
        switch (this.f153a) {
            case 0:
                q qVar = (q) obj;
                qVar.getClass();
                qVar.f205d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ColorDrawable colorDrawable = d.f4079z;
                d dVar = (d) obj;
                dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dVar.f4088j.setAlpha((int) (255.0f * floatValue));
                dVar.f4102x = floatValue;
                return;
            case 2:
                ((ClippableRoundedCornerLayout) obj).updateCornerRadius(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                ((n) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ((C0622j) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
