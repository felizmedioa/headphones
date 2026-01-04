package Y1;

import I1.i;
import I1.j;
import I1.k;
import P1.p;
import Q1.l;

public final class B0 implements i, j {

    /* renamed from: a  reason: collision with root package name */
    public static final B0 f1922a = new Object();

    public final i b(j jVar) {
        return H.p(this, jVar);
    }

    public final k f(j jVar) {
        return H.D(this, jVar);
    }

    public final k g(k kVar) {
        return H.F(kVar, this);
    }

    public final Object h(Object obj, p pVar) {
        l.checkNotNullParameter(pVar, "operation");
        return pVar.f(obj, this);
    }

    public final j getKey() {
        return this;
    }
}
