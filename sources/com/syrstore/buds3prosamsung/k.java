package com.syrstore.buds3prosamsung;

import android.view.View;

public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WearableActivity f4972b;

    public /* synthetic */ k(WearableActivity wearableActivity, int i2) {
        this.f4971a = i2;
        this.f4972b = wearableActivity;
    }

    public final void onClick(View view) {
        switch (this.f4971a) {
            case 0:
                this.f4972b.lambda$setupNavigation$6(view);
                return;
            case 1:
                this.f4972b.lambda$setupNavigation$7(view);
                return;
            default:
                this.f4972b.lambda$setupNavigation$8(view);
                return;
        }
    }
}
