package m0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.C0320j;
import androidx.recyclerview.widget.C0321k;
import androidx.recyclerview.widget.C0322l;
import androidx.recyclerview.widget.C0324n;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: m0.c  reason: case insensitive filesystem */
public final class C0519c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f5888a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0324n f5889b;

    public C0519c(C0324n nVar, ArrayList arrayList) {
        this.f5889b = nVar;
        this.f5888a = arrayList;
    }

    public void run() {
        View view;
        ArrayList arrayList = this.f5888a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C0324n nVar = this.f5889b;
            if (hasNext) {
                C0322l lVar = (C0322l) it.next();
                RecyclerView.o oVar = lVar.f3817a;
                View view2 = null;
                if (oVar == null) {
                    view = null;
                } else {
                    view = oVar.f3700a;
                }
                RecyclerView.o oVar2 = lVar.f3818b;
                if (oVar2 != null) {
                    view2 = oVar2.f3700a;
                }
                ArrayList arrayList2 = nVar.f3838r;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(nVar.f3635f);
                    arrayList2.add(lVar.f3817a);
                    duration.translationX((float) (lVar.f3821e - lVar.f3819c));
                    duration.translationY((float) (lVar.f3822f - lVar.f3820d));
                    duration.alpha(0.0f).setListener(new C0320j(nVar, lVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator animate = view2.animate();
                    arrayList2.add(lVar.f3818b);
                    animate.translationX(0.0f).translationY(0.0f).setDuration(nVar.f3635f).alpha(1.0f).setListener(new C0321k(nVar, lVar, animate, view2)).start();
                }
            } else {
                arrayList.clear();
                nVar.f3834n.remove(arrayList);
                return;
            }
        }
    }
}
