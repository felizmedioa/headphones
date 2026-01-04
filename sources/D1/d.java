package D1;

import android.animation.ValueAnimator;
import android.view.View;

public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f799a;

    public d(View view) {
        this.f799a = view;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f799a.invalidate();
    }
}
