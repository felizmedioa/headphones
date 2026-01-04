package n;

import android.os.Handler;
import android.widget.AbsListView;

public final class T0 implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ W0 f6052a;

    public T0(W0 w02) {
        this.f6052a = w02;
    }

    public void onScrollStateChanged(AbsListView absListView, int i2) {
        if (i2 == 1) {
            W0 w02 = this.f6052a;
            if (w02.f6067F.getInputMethodMode() != 2 && w02.f6067F.getContentView() != null) {
                Handler handler = w02.f6063B;
                V0 v02 = w02.f6089w;
                handler.removeCallbacks(v02);
                v02.run();
            }
        }
    }

    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
    }
}
