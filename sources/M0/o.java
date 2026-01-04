package m0;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;

public final class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f5904a;

    public o(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f5904a = staggeredGridLayoutManager;
    }

    public void run() {
        this.f5904a.Y();
    }
}
