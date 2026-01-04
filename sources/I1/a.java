package I1;

import P1.p;
import Q1.l;
import Y1.H;

public abstract class a implements i {

    /* renamed from: a  reason: collision with root package name */
    public final j f1117a;

    public a(j jVar) {
        l.checkNotNullParameter(jVar, "key");
        this.f1117a = jVar;
    }

    public i b(j jVar) {
        return H.p(this, jVar);
    }

    public k f(j jVar) {
        return H.D(this, jVar);
    }

    public final k g(k kVar) {
        return H.F(kVar, this);
    }

    public final j getKey() {
        return this.f1117a;
    }

    public final Object h(Object obj, p pVar) {
        l.checkNotNullParameter(pVar, "operation");
        return pVar.f(obj, this);
    }
}
