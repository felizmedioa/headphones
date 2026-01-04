package Y1;

import I1.e;
import I1.k;
import J1.f;
import P1.l;
import a2.i;
import a2.x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class L extends x {

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1944e = AtomicIntegerFieldUpdater.newUpdater(L.class, "_decision");
    private volatile int _decision;

    public L(k kVar, e eVar) {
        super(kVar, eVar);
    }

    public final void j(Object obj) {
        k(obj);
    }

    public final void k(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f1944e;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 != 0) {
                if (i2 == 1) {
                    i.resumeCancellableWith$default(f.c(this.f2150d), H.G(obj), (l) null, 2, (Object) null);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
