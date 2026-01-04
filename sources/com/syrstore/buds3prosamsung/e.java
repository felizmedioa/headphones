package com.syrstore.buds3prosamsung;

import android.view.View;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4956a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f4957b;

    public /* synthetic */ e(MainActivity mainActivity, int i2) {
        this.f4956a = i2;
        this.f4957b = mainActivity;
    }

    public final void onClick(View view) {
        switch (this.f4956a) {
            case 0:
                this.f4957b.lambda$showPopupIfConnected$8(view);
                return;
            default:
                this.f4957b.lambda$showPopupIfConnected$9(view);
                return;
        }
    }
}
