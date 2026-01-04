package com.bumptech.glide.manager;

import T0.j;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;
import java.util.concurrent.Executor;

public final class D implements u {

    /* renamed from: g  reason: collision with root package name */
    public static final Executor f4236g = AsyncTask.SERIAL_EXECUTOR;

    /* renamed from: a  reason: collision with root package name */
    public final Context f4237a;

    /* renamed from: b  reason: collision with root package name */
    public final t f4238b;

    /* renamed from: c  reason: collision with root package name */
    public final j f4239c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f4240d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f4241e;

    /* renamed from: f  reason: collision with root package name */
    public final y f4242f = new y(this);

    public D(Context context, j jVar, t tVar) {
        this.f4237a = context.getApplicationContext();
        this.f4239c = jVar;
        this.f4238b = tVar;
    }

    public final boolean a() {
        f4236g.execute(new z(this));
        return true;
    }

    public final boolean b() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f4239c.get()).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (RuntimeException e2) {
            if (!Log.isLoggable("ConnectivityMonitor", 5)) {
                return true;
            }
            Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e2);
            return true;
        }
    }

    public void unregister() {
        f4236g.execute(new A(this));
    }
}
