package W1;

import P1.a;
import P1.l;
import java.util.Iterator;

public final class c implements d {

    /* renamed from: a  reason: collision with root package name */
    public final a f1829a;

    /* renamed from: b  reason: collision with root package name */
    public final l f1830b;

    public c(a aVar, l lVar) {
        Q1.l.checkNotNullParameter(aVar, "getInitialValue");
        Q1.l.checkNotNullParameter(lVar, "getNextValue");
        this.f1829a = aVar;
        this.f1830b = lVar;
    }

    public final Iterator iterator() {
        return new b(this);
    }
}
