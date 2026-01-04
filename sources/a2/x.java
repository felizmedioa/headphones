package a2;

import I1.e;
import I1.k;
import J1.f;
import K1.d;
import P1.l;
import Y1.C0180a;
import Y1.H;

public class x extends C0180a implements d {

    /* renamed from: d  reason: collision with root package name */
    public final e f2150d;

    public x(k kVar, e eVar) {
        super(kVar, true, true);
        this.f2150d = eVar;
    }

    public final d d() {
        e eVar = this.f2150d;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    public void j(Object obj) {
        i.resumeCancellableWith$default(f.c(this.f2150d), H.G(obj), (l) null, 2, (Object) null);
    }

    public void k(Object obj) {
        this.f2150d.resumeWith(H.G(obj));
    }

    public final boolean y() {
        return true;
    }
}
