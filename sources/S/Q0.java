package S;

import S.N0;
import android.animation.ValueAnimator;
import android.view.View;

public final class Q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f1561a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ N0 f1562b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ N0.a f1563c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f1564d;

    public Q0(View view, N0 n02, N0.a aVar, ValueAnimator valueAnimator) {
        this.f1561a = view;
        this.f1562b = n02;
        this.f1563c = aVar;
        this.f1564d = valueAnimator;
    }

    public void run() {
        S0.g(this.f1561a, this.f1562b, this.f1563c);
        this.f1564d.start();
    }
}
