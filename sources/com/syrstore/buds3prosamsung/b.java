package com.syrstore.buds3prosamsung;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4946a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity f4947b;

    public /* synthetic */ b(MainActivity mainActivity, int i2) {
        this.f4946a = i2;
        this.f4947b = mainActivity;
    }

    public final void run() {
        switch (this.f4946a) {
            case 0:
                this.f4947b.lambda$showAuthorizationDialog$2();
                return;
            default:
                this.f4947b.lambda$startConnectionMonitor$10();
                return;
        }
    }
}
