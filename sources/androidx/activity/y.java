package androidx.activity;

import android.window.OnBackInvokedCallback;
import g.M;
import q1.C0676b;

public final /* synthetic */ class y implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2220a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2221b;

    public /* synthetic */ y(int i2, Object obj) {
        this.f2220a = i2;
        this.f2221b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f2220a) {
            case 0:
                ((x) this.f2221b).b();
                return;
            case 1:
                ((M) this.f2221b).y();
                return;
            case 2:
                ((Runnable) this.f2221b).run();
                return;
            default:
                ((C0676b) this.f2221b).handleBackInvoked();
                return;
        }
    }
}
