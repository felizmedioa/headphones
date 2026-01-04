package com.google.android.material.datepicker;

import S.C0123b;
import T.h;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

public final class n extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ s f4582d;

    public n(s sVar) {
        this.f4582d = sVar;
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        String str;
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        s sVar = this.f4582d;
        if (sVar.f4600m0.getVisibility() == 0) {
            str = sVar.q().getResources().getString(R.string.mtrl_picker_toggle_to_year_selection);
        } else {
            str = sVar.q().getResources().getString(R.string.mtrl_picker_toggle_to_day_selection);
        }
        hVar.setHintText(str);
    }
}
