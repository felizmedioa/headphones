package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

public final class W extends RecyclerView.i {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3763a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Y f3764b;

    public W(Y y2) {
        this.f3764b = y2;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        super.onScrollStateChanged(recyclerView, i2);
        if (i2 == 0 && this.f3763a) {
            this.f3763a = false;
            this.f3764b.f();
        }
    }

    public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        if (i2 != 0 || i3 != 0) {
            this.f3763a = true;
        }
    }
}
