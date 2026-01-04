package u1;

import W0.a;
import android.animation.ValueAnimator;
import android.graphics.Rect;

public final /* synthetic */ class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f7067a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f7068b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f7069c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Rect f7070d;

    public /* synthetic */ l(s sVar, float f2, float f3, Rect rect) {
        this.f7067a = sVar;
        this.f7068b = f2;
        this.f7069c = f3;
        this.f7070d = rect;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        s sVar = this.f7067a;
        sVar.getClass();
        sVar.f7081c.updateClipBoundsAndCornerRadius(this.f7070d, a.a(this.f7068b, this.f7069c, valueAnimator.getAnimatedFraction()));
    }
}
