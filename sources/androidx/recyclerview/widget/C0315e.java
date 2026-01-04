package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.recyclerview.widget.e  reason: case insensitive filesystem */
public final class C0315e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3789a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0324n f3790b;

    public C0315e(C0324n nVar, ArrayList arrayList) {
        this.f3790b = nVar;
        this.f3789a = arrayList;
    }

    public void run() {
        ArrayList arrayList = this.f3789a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C0324n nVar = this.f3790b;
            if (hasNext) {
                C0323m mVar = (C0323m) it.next();
                RecyclerView.o oVar = mVar.f3823a;
                View view = oVar.f3700a;
                int i2 = mVar.f3826d - mVar.f3824b;
                int i3 = mVar.f3827e - mVar.f3825c;
                if (i2 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i3 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator animate = view.animate();
                nVar.f3836p.add(oVar);
                animate.setDuration(nVar.f3634e).setListener(new C0319i(nVar, oVar, i2, view, i3, animate)).start();
            } else {
                arrayList.clear();
                nVar.f3833m.remove(arrayList);
                return;
            }
        }
    }
}
