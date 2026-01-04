package com.syrstore.buds3prosamsung;

import android.content.SharedPreferences;
import android.view.View;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4965a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WearableActivity f4966b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4967c;

    public /* synthetic */ i(WearableActivity wearableActivity, SharedPreferences sharedPreferences, int i2) {
        this.f4965a = i2;
        this.f4966b = wearableActivity;
        this.f4967c = sharedPreferences;
    }

    public final void onClick(View view) {
        switch (this.f4965a) {
            case 0:
                this.f4966b.lambda$setupNoiseControls$0(this.f4967c, view);
                return;
            case 1:
                this.f4966b.lambda$setupNoiseControls$1(this.f4967c, view);
                return;
            case 2:
                this.f4966b.lambda$setupNoiseControls$2(this.f4967c, view);
                return;
            default:
                this.f4966b.lambda$setupNoiseControls$3(this.f4967c, view);
                return;
        }
    }
}
