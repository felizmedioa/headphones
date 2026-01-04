package com.syrstore.buds3prosamsung;

import android.bluetooth.BluetoothDevice;
import android.content.SharedPreferences;
import android.view.View;
import com.google.android.material.bottomsheet.e;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f4948a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f4949b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4950c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f4951d;

    public /* synthetic */ c(MainActivity mainActivity, e eVar, SharedPreferences sharedPreferences, BluetoothDevice bluetoothDevice) {
        this.f4948a = mainActivity;
        this.f4949b = eVar;
        this.f4950c = sharedPreferences;
        this.f4951d = bluetoothDevice;
    }

    public final void onClick(View view) {
        this.f4948a.lambda$showAuthorizationDialog$6(this.f4949b, this.f4950c, this.f4951d, view);
    }
}
