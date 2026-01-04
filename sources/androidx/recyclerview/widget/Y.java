package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

public abstract class Y extends RecyclerView.h {

    /* renamed from: a  reason: collision with root package name */
    public RecyclerView f3766a;

    /* renamed from: b  reason: collision with root package name */
    public final W f3767b = new W(this);

    public final boolean a(int i2, int i3) {
        C0332w c3;
        int e2;
        RecyclerView.f layoutManager = this.f3766a.getLayoutManager();
        if (layoutManager == null || this.f3766a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3766a.getMinFlingVelocity();
        if ((Math.abs(i3) <= minFlingVelocity && Math.abs(i2) <= minFlingVelocity) || !(layoutManager instanceof Q) || (c3 = c(layoutManager)) == null || (e2 = e(layoutManager, i2, i3)) == -1) {
            return false;
        }
        c3.setTargetPosition(e2);
        layoutManager.startSmoothScroll(c3);
        return true;
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3766a;
        if (recyclerView2 != recyclerView) {
            W w2 = this.f3767b;
            if (recyclerView2 != null) {
                recyclerView2.removeOnScrollListener(w2);
                this.f3766a.setOnFlingListener((RecyclerView.h) null);
            }
            this.f3766a = recyclerView;
            if (recyclerView == null) {
                return;
            }
            if (recyclerView.getOnFlingListener() == null) {
                this.f3766a.addOnScrollListener(w2);
                this.f3766a.setOnFlingListener(this);
                new Scroller(this.f3766a.getContext(), new DecelerateInterpolator());
                f();
                return;
            }
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
    }

    public abstract int[] b(RecyclerView.f fVar, View view);

    public C0332w c(RecyclerView.f fVar) {
        if (!(fVar instanceof Q)) {
            return null;
        }
        return new X(this, this.f3766a.getContext());
    }

    public abstract View d(RecyclerView.f fVar);

    public abstract int e(RecyclerView.f fVar, int i2, int i3);

    public final void f() {
        RecyclerView.f layoutManager;
        View d3;
        RecyclerView recyclerView = this.f3766a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (d3 = d(layoutManager)) != null) {
            int[] b3 = b(layoutManager, d3);
            int i2 = b3[0];
            if (i2 != 0 || b3[1] != 0) {
                this.f3766a.smoothScrollBy(i2, b3[1]);
            }
        }
    }
}
