package com.google.android.material.datepicker;

import android.view.View;

public final class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f4586a;

    public p(s sVar) {
        this.f4586a = sVar;
    }

    public void onClick(View view) {
        s sVar = this.f4586a;
        int i2 = sVar.f4593f0;
        if (i2 == 2) {
            sVar.u(1);
        } else if (i2 == 1) {
            sVar.u(2);
        }
    }
}
