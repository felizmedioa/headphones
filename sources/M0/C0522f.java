package m0;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.C0326p;

/* renamed from: m0.f  reason: case insensitive filesystem */
public final class C0522f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0326p f5893a;

    public C0522f(C0326p pVar) {
        this.f5893a = pVar;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0326p pVar = this.f5893a;
        pVar.f3847c.setAlpha(floatValue);
        pVar.f3848d.setAlpha(floatValue);
        pVar.f3862s.invalidate();
    }
}
