package m0;

import androidx.recyclerview.widget.RecyclerView;

public final class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f5903a;

    public k(RecyclerView recyclerView) {
        this.f5903a = recyclerView;
    }

    public void run() {
        RecyclerView recyclerView = this.f5903a;
        if (recyclerView.f3617s && !recyclerView.isLayoutRequested()) {
            if (!recyclerView.f3613q) {
                recyclerView.requestLayout();
            } else if (recyclerView.f3623v) {
                recyclerView.f3621u = true;
            } else {
                recyclerView.k();
            }
        }
    }
}
