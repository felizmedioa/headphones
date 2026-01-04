package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f4919a;

    public b(ClockFaceView clockFaceView) {
        this.f4919a = clockFaceView;
    }

    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f4919a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        clockFaceView.setRadius(((clockFaceView.getHeight() / 2) - clockFaceView.f4891v.f4903g) - clockFaceView.f4884D);
        return true;
    }
}
