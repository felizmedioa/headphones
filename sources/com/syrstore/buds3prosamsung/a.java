package com.syrstore.buds3prosamsung;

import android.bluetooth.BluetoothDevice;
import android.content.SharedPreferences;
import com.google.android.material.bottomsheet.e;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4940a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f4941b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f4942c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4943d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f4944e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f4945f;

    public /* synthetic */ a(MainActivity mainActivity, String str, SharedPreferences sharedPreferences, BluetoothDevice bluetoothDevice, e eVar, int i2) {
        this.f4940a = i2;
        this.f4941b = mainActivity;
        this.f4942c = str;
        this.f4943d = sharedPreferences;
        this.f4944e = bluetoothDevice;
        this.f4945f = eVar;
    }

    public final void run() {
        switch (this.f4940a) {
            case 0:
                this.f4941b.lambda$showAuthorizationDialog$1(this.f4942c, this.f4943d, this.f4944e, this.f4945f);
                return;
            default:
                this.f4941b.lambda$showAuthorizationDialog$3(this.f4942c, this.f4943d, this.f4944e, this.f4945f);
                return;
        }
    }
}
