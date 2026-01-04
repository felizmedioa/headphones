package androidx.lifecycle;

import Q1.l;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: androidx.lifecycle.q  reason: case insensitive filesystem */
public abstract class C0302q {
    public C0302q() {
        new AtomicReference();
    }

    public abstract C0301p a();

    public abstract void addObserver(C0307w wVar);

    public abstract void removeObserver(C0307w wVar);

    public final void setInternalScopeRef(AtomicReference<Object> atomicReference) {
        l.checkNotNullParameter(atomicReference, "<set-?>");
    }
}
