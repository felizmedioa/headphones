package com.syrstore.buds3prosamsung;

import android.content.SharedPreferences;
import android.widget.CompoundButton;

public final /* synthetic */ class j implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4968a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WearableActivity f4969b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4970c;

    public /* synthetic */ j(WearableActivity wearableActivity, SharedPreferences sharedPreferences, int i2) {
        this.f4968a = i2;
        this.f4969b = wearableActivity;
        this.f4970c = sharedPreferences;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        switch (this.f4968a) {
            case 0:
                this.f4969b.lambda$setupSwitches$4(this.f4970c, compoundButton, z2);
                return;
            default:
                this.f4969b.lambda$setupSwitches$5(this.f4970c, compoundButton, z2);
                return;
        }
    }
}
