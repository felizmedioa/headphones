package q1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: q1.l  reason: case insensitive filesystem */
public final class C0686l extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f6710a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f6711b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0687m f6712c;

    public C0686l(C0687m mVar, boolean z2, int i2) {
        this.f6712c = mVar;
        this.f6710a = z2;
        this.f6711b = i2;
    }

    public void onAnimationEnd(Animator animator) {
        C0687m mVar = this.f6712c;
        mVar.f6691b.setTranslationX(0.0f);
        mVar.updateBackProgress(0.0f, this.f6710a, this.f6711b);
    }
}
