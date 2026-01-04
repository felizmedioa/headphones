package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class y extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f4277a;

    public y(D d3) {
        this.f4277a = d3;
    }

    public void onReceive(Context context, Intent intent) {
        D d3 = this.f4277a;
        d3.getClass();
        D.f4236g.execute(new B(d3));
    }
}
