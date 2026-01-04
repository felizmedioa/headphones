package m;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import m.C0515g;

/* renamed from: m.c  reason: case insensitive filesystem */
public final class C0511c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0515g f5747a;

    public C0511c(C0515g gVar) {
        this.f5747a = gVar;
    }

    public void onGlobalLayout() {
        C0515g gVar = this.f5747a;
        if (gVar.a()) {
            ArrayList arrayList = gVar.f5761i;
            if (arrayList.size() > 0 && !((C0515g.a) arrayList.get(0)).f5779a.f6066E) {
                View view = gVar.f5768p;
                if (view == null || !view.isShown()) {
                    gVar.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C0515g.a) it.next()).f5779a.show();
                }
            }
        }
    }
}
