package S;

import K.c;
import S.Y0;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

public final class O0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ N0 f1552a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Y0 f1553b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Y0 f1554c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1555d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ View f1556e;

    public O0(N0 n02, Y0 y02, Y0 y03, int i2, View view) {
        this.f1552a = n02;
        this.f1553b = y02;
        this.f1554c = y03;
        this.f1555d = i2;
        this.f1556e = view;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        N0 n02 = this.f1552a;
        n02.setFraction(animatedFraction);
        float b3 = n02.f1547a.b();
        PathInterpolator pathInterpolator = S0.f1567e;
        Y0 y02 = this.f1553b;
        Y0.a aVar = new Y0.a(y02);
        int i2 = 1;
        while (true) {
            c1 c1Var = aVar.f1590a;
            if (i2 <= 256) {
                int i3 = this.f1555d & i2;
                j1 j1Var = y02.f1589a;
                if (i3 == 0) {
                    c1Var.c(i2, j1Var.g(i2));
                } else {
                    c g2 = j1Var.g(i2);
                    c g3 = this.f1554c.f1589a.g(i2);
                    float f2 = 1.0f - b3;
                    c1Var.c(i2, Y0.e(g2, (int) (((double) (((float) (g2.f1196a - g3.f1196a)) * f2)) + 0.5d), (int) (((double) (((float) (g2.f1197b - g3.f1197b)) * f2)) + 0.5d), (int) (((double) (((float) (g2.f1198c - g3.f1198c)) * f2)) + 0.5d), (int) (((double) (((float) (g2.f1199d - g3.f1199d)) * f2)) + 0.5d)));
                }
                i2 <<= 1;
            } else {
                S0.f(this.f1556e, c1Var.b(), Collections.singletonList(n02));
                return;
            }
        }
    }
}
