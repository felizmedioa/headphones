package com.bumptech.glide.manager;

import T0.s;
import android.net.ConnectivityManager;
import android.net.Network;

public final class w extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f4272a;

    public w(x xVar) {
        this.f4272a = xVar;
    }

    public void onAvailable(Network network) {
        s.postOnUiThread(new v(this, true));
    }

    public void onLost(Network network) {
        s.postOnUiThread(new v(this, false));
    }
}
