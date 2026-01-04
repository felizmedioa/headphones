package com.google.android.material.bottomsheet;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

public final class c extends BottomSheetBehavior.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f4471a;

    public c(e eVar) {
        this.f4471a = eVar;
    }

    public void onSlide(View view, float f2) {
    }

    public void onStateChanged(View view, int i2) {
        if (i2 == 5) {
            this.f4471a.cancel();
        }
    }
}
