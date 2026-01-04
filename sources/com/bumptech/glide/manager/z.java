package com.bumptech.glide.manager;

import android.content.IntentFilter;
import android.util.Log;

public final class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f4278a;

    public z(D d3) {
        this.f4278a = d3;
    }

    public void run() {
        D d3 = this.f4278a;
        d3.f4240d = d3.b();
        try {
            D d4 = this.f4278a;
            d4.f4237a.registerReceiver(d4.f4242f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f4278a.f4241e = true;
        } catch (SecurityException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e2);
            }
            this.f4278a.f4241e = false;
        }
    }
}
