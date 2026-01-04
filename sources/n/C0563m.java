package n;

import androidx.appcompat.widget.a;
import m.H;
import m.l;
import m.y;

/* renamed from: n.m  reason: case insensitive filesystem */
public final class C0563m implements y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f6167a;

    public C0563m(a aVar) {
        this.f6167a = aVar;
    }

    public final boolean a(l lVar) {
        a aVar = this.f6167a;
        if (lVar == aVar.f5741c) {
            return false;
        }
        aVar.f2540C = ((H) lVar).f5720C.f5834a;
        y yVar = aVar.f5743e;
        if (yVar != null) {
            return yVar.a(lVar);
        }
        return false;
    }

    public void onCloseMenu(l lVar, boolean z2) {
        if (lVar instanceof H) {
            ((H) lVar).f5719B.h().close(false);
        }
        y yVar = this.f6167a.f5743e;
        if (yVar != null) {
            yVar.onCloseMenu(lVar, z2);
        }
    }
}
