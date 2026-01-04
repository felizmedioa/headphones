package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import m0.C0518b;

public final class I implements H {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3526a;

    public I(RecyclerView recyclerView) {
        this.f3526a = recyclerView;
    }

    public void onAnimationFinished(RecyclerView.o oVar) {
        boolean z2 = true;
        oVar.setIsRecyclable(true);
        if (oVar.h != null && oVar.f3707i == null) {
            oVar.h = null;
        }
        oVar.f3707i = null;
        if ((oVar.f3708j & 16) == 0) {
            RecyclerView recyclerView = this.f3526a;
            recyclerView.b0();
            C0314d dVar = recyclerView.f3590e;
            E e2 = dVar.f3786a;
            RecyclerView recyclerView2 = e2.f3510a;
            View view = oVar.f3700a;
            int indexOfChild = recyclerView2.indexOfChild(view);
            if (indexOfChild == -1) {
                dVar.j(view);
            } else {
                C0518b bVar = dVar.f3787b;
                if (bVar.d(indexOfChild)) {
                    bVar.f(indexOfChild);
                    dVar.j(view);
                    e2.removeViewAt(indexOfChild);
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                RecyclerView.o G2 = RecyclerView.G(view);
                RecyclerView.k kVar = recyclerView.f3584b;
                kVar.j(G2);
                kVar.f(G2);
            }
            recyclerView.c0(!z2);
            if (!z2 && oVar.j()) {
                recyclerView.removeDetachedView(view, false);
            }
        }
    }
}
