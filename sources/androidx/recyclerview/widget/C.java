package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

public final class C implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3508a;

    public C(RecyclerView recyclerView) {
        this.f3508a = recyclerView;
    }

    public void run() {
        RecyclerView recyclerView = this.f3508a;
        RecyclerView.d dVar = recyclerView.f3570K;
        if (dVar != null) {
            dVar.runPendingAnimations();
        }
        recyclerView.f3604l0 = false;
    }
}
