package W1;

import Q1.l;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

public final class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f1825a;

    public a(d dVar) {
        l.checkNotNullParameter(dVar, "sequence");
        this.f1825a = new AtomicReference(dVar);
    }

    public final Iterator iterator() {
        d dVar = (d) this.f1825a.getAndSet((Object) null);
        if (dVar != null) {
            return dVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
