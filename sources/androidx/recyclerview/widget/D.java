package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

public final class D implements d0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3509a;

    public D(RecyclerView recyclerView) {
        this.f3509a = recyclerView;
    }

    public void processAppeared(RecyclerView.o oVar, RecyclerView.d.a aVar, RecyclerView.d.a aVar2) {
        RecyclerView recyclerView = this.f3509a;
        oVar.setIsRecyclable(false);
        if (recyclerView.f3570K.a(oVar, aVar, aVar2)) {
            recyclerView.R();
        }
    }

    public void processDisappeared(RecyclerView.o oVar, RecyclerView.d.a aVar, RecyclerView.d.a aVar2) {
        RecyclerView recyclerView = this.f3509a;
        recyclerView.f3584b.j(oVar);
        recyclerView.f(oVar);
        oVar.setIsRecyclable(false);
        if (recyclerView.f3570K.c(oVar, aVar, aVar2)) {
            recyclerView.R();
        }
    }

    public void processPersistent(RecyclerView.o oVar, RecyclerView.d.a aVar, RecyclerView.d.a aVar2) {
        oVar.setIsRecyclable(false);
        RecyclerView recyclerView = this.f3509a;
        if (recyclerView.f3561B) {
            if (recyclerView.f3570K.b(oVar, oVar, aVar, aVar2)) {
                recyclerView.R();
            }
        } else if (recyclerView.f3570K.d(oVar, aVar, aVar2)) {
            recyclerView.R();
        }
    }

    public void unused(RecyclerView.o oVar) {
        RecyclerView recyclerView = this.f3509a;
        recyclerView.f3605m.removeAndRecycleView(oVar.f3700a, recyclerView.f3584b);
    }
}
