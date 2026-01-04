package com.bumptech.glide;

import com.bumptech.glide.manager.C0368b;
import com.bumptech.glide.manager.r;

public final class q implements C0368b {

    /* renamed from: a  reason: collision with root package name */
    public final r f4292a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f4293b;

    public q(r rVar, r rVar2) {
        this.f4293b = rVar;
        this.f4292a = rVar2;
    }

    public void onConnectivityChanged(boolean z2) {
        if (z2) {
            synchronized (this.f4293b) {
                this.f4292a.restartRequests();
            }
        }
    }
}
