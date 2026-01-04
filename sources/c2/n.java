package c2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class n {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4141b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4142c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4143d;

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4144e;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReferenceArray f4145a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    static {
        Class<n> cls = n.class;
        f4141b = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "lastScheduledTask");
        f4142c = AtomicIntegerFieldUpdater.newUpdater(cls, "producerIndex");
        f4143d = AtomicIntegerFieldUpdater.newUpdater(cls, "consumerIndex");
        f4144e = AtomicIntegerFieldUpdater.newUpdater(cls, "blockingTasksInBuffer");
    }

    public final h a(h hVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4142c;
        if (atomicIntegerFieldUpdater.get(this) - f4143d.get(this) == 127) {
            return hVar;
        }
        if (((j) hVar.f4130b).f4131a == 1) {
            f4144e.incrementAndGet(this);
        }
        int i2 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f4145a;
            if (atomicReferenceArray.get(i2) != null) {
                Thread.yield();
            } else {
                atomicReferenceArray.lazySet(i2, hVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
        }
    }

    public final h b() {
        h hVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4143d;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 - f4142c.get(this) == 0) {
                return null;
            }
            int i3 = i2 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 + 1) && (hVar = (h) this.f4145a.getAndSet(i3, (Object) null)) != null) {
                if (((j) hVar.f4130b).f4131a == 1) {
                    f4144e.decrementAndGet(this);
                }
                return hVar;
            }
        }
    }

    public final h c(int i2, boolean z2) {
        int i3 = i2 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f4145a;
        h hVar = (h) atomicReferenceArray.get(i3);
        if (hVar != null) {
            boolean z3 = true;
            if (((j) hVar.f4130b).f4131a != 1) {
                z3 = false;
            }
            if (z3 == z2) {
                while (!atomicReferenceArray.compareAndSet(i3, hVar, (Object) null)) {
                    if (atomicReferenceArray.get(i3) != hVar) {
                    }
                }
                if (z2) {
                    f4144e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }

    public final void offloadAllWorkTo(d dVar) {
        h hVar = (h) f4141b.getAndSet(this, (Object) null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (true) {
            h b3 = b();
            if (b3 != null) {
                dVar.a(b3);
            } else {
                return;
            }
        }
    }
}
