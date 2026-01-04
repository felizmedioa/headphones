package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.recyclerview.widget.f  reason: case insensitive filesystem */
public final class C0316f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3793a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0324n f3794b;

    public C0316f(C0324n nVar, ArrayList arrayList) {
        this.f3794b = nVar;
        this.f3793a = arrayList;
    }

    public void run() {
        ArrayList arrayList = this.f3793a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C0324n nVar = this.f3794b;
            if (hasNext) {
                RecyclerView.o oVar = (RecyclerView.o) it.next();
                View view = oVar.f3700a;
                ViewPropertyAnimator animate = view.animate();
                nVar.f3835o.add(oVar);
                animate.alpha(1.0f).setDuration(nVar.f3632c).setListener(new C0318h(view, animate, nVar, oVar)).start();
            } else {
                arrayList.clear();
                nVar.f3832l.remove(arrayList);
                return;
            }
        }
    }
}
