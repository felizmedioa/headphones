package com.syrstore.buds3prosamsung;

import android.content.SharedPreferences;
import android.view.View;
import com.google.android.material.bottomsheet.e;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4952a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f4953b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4954c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e f4955d;

    public /* synthetic */ d(MainActivity mainActivity, SharedPreferences sharedPreferences, e eVar, int i2) {
        this.f4952a = i2;
        this.f4953b = mainActivity;
        this.f4954c = sharedPreferences;
        this.f4955d = eVar;
    }

    public final void onClick(View view) {
        switch (this.f4952a) {
            case 0:
                this.f4953b.lambda$showAuthorizationDialog$7(this.f4954c, this.f4955d, view);
                return;
            default:
                this.f4953b.lambda$showAuthorizationDialog$5(this.f4954c, this.f4955d, view);
                return;
        }
    }
}
