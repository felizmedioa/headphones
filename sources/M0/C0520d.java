package m0;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.C0326p;

/* renamed from: m0.d  reason: case insensitive filesystem */
public final class C0520d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0326p f5890a;

    public C0520d(C0326p pVar) {
        this.f5890a = pVar;
    }

    public void run() {
        C0326p pVar = this.f5890a;
        int i2 = pVar.f3842A;
        ValueAnimator valueAnimator = pVar.f3869z;
        if (i2 == 1) {
            valueAnimator.cancel();
        } else if (i2 != 2) {
            return;
        }
        pVar.f3842A = 3;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f});
        valueAnimator.setDuration((long) 500);
        valueAnimator.start();
    }
}
