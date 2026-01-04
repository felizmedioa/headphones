package com.bumptech.glide.manager;

import T0.j;
import android.net.ConnectivityManager;
import android.util.Log;

public final class x implements u {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4273a;

    /* renamed from: b  reason: collision with root package name */
    public final t f4274b;

    /* renamed from: c  reason: collision with root package name */
    public final j f4275c;

    /* renamed from: d  reason: collision with root package name */
    public final w f4276d = new w(this);

    public x(j jVar, t tVar) {
        this.f4275c = jVar;
        this.f4274b = tVar;
    }

    public final boolean a() {
        boolean z2;
        j jVar = this.f4275c;
        if (((ConnectivityManager) jVar.get()).getActiveNetwork() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f4273a = z2;
        try {
            ((ConnectivityManager) jVar.get()).registerDefaultNetworkCallback(this.f4276d);
            return true;
        } catch (RuntimeException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e2);
            }
            return false;
        }
    }

    public void unregister() {
        ((ConnectivityManager) this.f4275c.get()).unregisterNetworkCallback(this.f4276d);
    }
}
