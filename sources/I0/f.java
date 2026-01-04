package i0;

import Q1.g;
import Q1.l;

public final class f extends c {
    public f() {
        this((c) null, 1, (g) null);
    }

    public final Object a(C0483b bVar) {
        l.checkNotNullParameter(bVar, "key");
        return this.f5561a.get(bVar);
    }

    public final <T> void set(C0483b bVar, T t2) {
        l.checkNotNullParameter(bVar, "key");
        this.f5561a.put(bVar, t2);
    }

    public f(c cVar) {
        l.checkNotNullParameter(cVar, "initialExtras");
        this.f5561a.putAll(cVar.f5561a);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(c cVar, int i2, g gVar) {
        this((i2 & 1) != 0 ? C0482a.f5560b : cVar);
    }
}
