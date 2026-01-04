package K1;

import I1.e;
import I1.f;
import I1.g;
import I1.i;
import I1.k;
import Q1.l;

public abstract class c extends a {

    /* renamed from: b  reason: collision with root package name */
    public final k f1224b;

    /* renamed from: c  reason: collision with root package name */
    public transient e f1225c;

    public c(e eVar, k kVar) {
        super(eVar);
        this.f1224b = kVar;
    }

    public final k e() {
        k kVar = this.f1224b;
        l.checkNotNull(kVar);
        return kVar;
    }

    public final void i() {
        e eVar = this.f1225c;
        if (!(eVar == null || eVar == this)) {
            k kVar = this.f1224b;
            l.checkNotNull(kVar);
            i b3 = kVar.b(f.f1125a);
            l.checkNotNull(b3);
            ((g) b3).releaseInterceptedContinuation(eVar);
        }
        this.f1225c = b.f1223a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        this(eVar, eVar != null ? eVar.e() : null);
    }
}
