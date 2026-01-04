package a2;

import I1.k;
import Y1.t0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public abstract class y extends C0227d implements t0 {

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2151c = AtomicIntegerFieldUpdater.newUpdater(y.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    public y(long j2, y yVar, int i2) {
        super(yVar);
        this.cleanedAndPointers = i2 << 16;
    }

    public final boolean a() {
        C0227d dVar;
        if (f2151c.get(this) != b()) {
            return false;
        }
        Object obj = C0227d.f2114a.get(this);
        if (obj == C0226c.f2113a) {
            dVar = null;
        } else {
            dVar = (C0227d) obj;
        }
        if (dVar == null) {
            return false;
        }
        return true;
    }

    public abstract int b();

    public abstract void onCancellation(int i2, Throwable th, k kVar);

    public final void onSlotCleaned() {
        if (f2151c.incrementAndGet(this) == b()) {
            remove();
        }
    }
}
