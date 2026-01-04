package com.syrstore.buds3prosamsung;

import android.content.SharedPreferences;
import android.widget.RadioGroup;

public final /* synthetic */ class h implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f4963a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4964b;

    public /* synthetic */ h(SettingsActivity settingsActivity, SharedPreferences sharedPreferences) {
        this.f4963a = settingsActivity;
        this.f4964b = sharedPreferences;
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
        this.f4963a.lambda$onCreate$1(this.f4964b, radioGroup, i2);
    }
}
