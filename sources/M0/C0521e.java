package m0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.recyclerview.widget.C0326p;

/* renamed from: m0.e  reason: case insensitive filesystem */
public final class C0521e extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5891a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0326p f5892b;

    public C0521e(C0326p pVar) {
        this.f5892b = pVar;
    }

    public void onAnimationCancel(Animator animator) {
        this.f5891a = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (this.f5891a) {
            this.f5891a = false;
            return;
        }
        C0326p pVar = this.f5892b;
        if (((Float) pVar.f3869z.getAnimatedValue()).floatValue() == 0.0f) {
            pVar.f3842A = 0;
            pVar.d(0);
            return;
        }
        pVar.f3842A = 2;
        pVar.f3862s.invalidate();
    }
}
