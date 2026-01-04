package H;

import android.app.Application;

/* renamed from: H.l  reason: case insensitive filesystem */
public final class C0093l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f1005a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0095n f1006b;

    public C0093l(Application application, C0095n nVar) {
        this.f1005a = application;
        this.f1006b = nVar;
    }

    public void run() {
        this.f1005a.unregisterActivityLifecycleCallbacks(this.f1006b);
    }
}
