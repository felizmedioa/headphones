package com.bumptech.glide.manager;

public final class A implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f4232a;

    public A(D d3) {
        this.f4232a = d3;
    }

    public void run() {
        if (this.f4232a.f4241e) {
            this.f4232a.f4241e = false;
            D d3 = this.f4232a;
            d3.f4237a.unregisterReceiver(d3.f4242f);
        }
    }
}
