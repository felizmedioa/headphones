package com.bumptech.glide.manager;

import T0.s;
import android.util.Log;

public final class B implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f4233a;

    public B(D d3) {
        this.f4233a = d3;
    }

    public void run() {
        boolean z2 = this.f4233a.f4240d;
        D d3 = this.f4233a;
        d3.f4240d = d3.b();
        if (z2 != this.f4233a.f4240d) {
            if (Log.isLoggable("ConnectivityMonitor", 3)) {
                Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + this.f4233a.f4240d);
            }
            D d4 = this.f4233a;
            s.postOnUiThread(new C(d4, d4.f4240d));
        }
    }
}
