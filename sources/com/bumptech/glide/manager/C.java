package com.bumptech.glide.manager;

public final class C implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f4234a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ D f4235b;

    public C(D d3, boolean z2) {
        this.f4235b = d3;
        this.f4234a = z2;
    }

    public void run() {
        this.f4235b.f4238b.onConnectivityChanged(this.f4234a);
    }
}
