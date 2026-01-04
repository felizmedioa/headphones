package com.syrstore.buds3prosamsung;

import android.bluetooth.BluetoothDevice;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.bottomsheet.e;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f4958a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f4959b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4960c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f4961d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ e f4962e;

    public /* synthetic */ f(MainActivity mainActivity, EditText editText, SharedPreferences sharedPreferences, BluetoothDevice bluetoothDevice, e eVar) {
        this.f4958a = mainActivity;
        this.f4959b = editText;
        this.f4960c = sharedPreferences;
        this.f4961d = bluetoothDevice;
        this.f4962e = eVar;
    }

    public final void onClick(View view) {
        this.f4958a.lambda$showAuthorizationDialog$4(this.f4959b, this.f4960c, this.f4961d, this.f4962e, view);
    }
}
