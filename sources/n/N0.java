package n;

import android.view.View;

public final class N0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ W0 f6015a;

    public N0(W0 w02) {
        this.f6015a = w02;
    }

    public void run() {
        W0 w02 = this.f6015a;
        View view = w02.f6085s;
        if (view != null && view.getWindowToken() != null) {
            w02.show();
        }
    }
}
