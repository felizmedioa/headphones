package n;

import android.database.DataSetObserver;

public final class S0 extends DataSetObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ W0 f6037a;

    public S0(W0 w02) {
        this.f6037a = w02;
    }

    public void onChanged() {
        W0 w02 = this.f6037a;
        if (w02.f6067F.isShowing()) {
            w02.show();
        }
    }

    public void onInvalidated() {
        this.f6037a.dismiss();
    }
}
