package com.bumptech.glide.manager;

import T0.s;

public final class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f4270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f4271b;

    public v(w wVar, boolean z2) {
        this.f4271b = wVar;
        this.f4270a = z2;
    }

    public void run() {
        w wVar = this.f4271b;
        wVar.getClass();
        s.assertMainThread();
        x xVar = wVar.f4272a;
        boolean z2 = xVar.f4273a;
        boolean z3 = this.f4270a;
        xVar.f4273a = z3;
        if (z2 != z3) {
            xVar.f4274b.onConnectivityChanged(z3);
        }
    }
}
