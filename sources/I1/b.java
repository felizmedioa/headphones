package I1;

import P1.l;

public abstract class b implements j {

    /* renamed from: a  reason: collision with root package name */
    public final l f1118a;

    /* renamed from: b  reason: collision with root package name */
    public final j f1119b;

    public b(j jVar, l lVar) {
        Q1.l.checkNotNullParameter(jVar, "baseKey");
        Q1.l.checkNotNullParameter(lVar, "safeCast");
        this.f1118a = lVar;
        this.f1119b = jVar instanceof b ? ((b) jVar).f1119b : jVar;
    }
}
