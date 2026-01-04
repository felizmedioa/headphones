package com.google.android.material.timepicker;

import S.C0123b;
import T.h;
import T.m;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

public final class c extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f4920d;

    public c(ClockFaceView clockFaceView) {
        this.f4920d = clockFaceView;
    }

    public final boolean d(View view, int i2, Bundle bundle) {
        if (i2 != 16) {
            return super.d(view, i2, bundle);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f4920d;
        view.getHitRect(clockFaceView.f4892w);
        float centerX = (float) clockFaceView.f4892w.centerX();
        float centerY = (float) clockFaceView.f4892w.centerY();
        clockFaceView.f4891v.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
        clockFaceView.f4891v.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
        return true;
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            hVar.setTraversalAfter((View) this.f4920d.f4895z.get(intValue - 1));
        }
        hVar.setCollectionItemInfo(m.a(view.isSelected(), 0, 1, intValue, 1));
        hVar.setClickable(true);
        hVar.addAction(h.a.f1701e);
    }
}
