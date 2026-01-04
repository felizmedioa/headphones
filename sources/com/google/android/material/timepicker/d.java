package com.google.android.material.timepicker;

import android.animation.ValueAnimator;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClockHandView f4921a;

    public /* synthetic */ d(ClockHandView clockHandView) {
        this.f4921a = clockHandView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = ClockHandView.f4896q;
        ClockHandView clockHandView = this.f4921a;
        clockHandView.getClass();
        clockHandView.b(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }
}
