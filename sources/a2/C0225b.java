package a2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: a2.b  reason: case insensitive filesystem */
public abstract class C0225b extends u {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2112a = AtomicReferenceFieldUpdater.newUpdater(C0225b.class, Object.class, "_consensus");
    private volatile Object _consensus = C0224a.f2111a;

    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2112a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        z zVar = C0224a.f2111a;
        if (obj2 == zVar) {
            z b3 = b(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == zVar) {
                while (true) {
                    if (!atomicReferenceFieldUpdater.compareAndSet(this, zVar, b3)) {
                        if (atomicReferenceFieldUpdater.get(this) != zVar) {
                            obj2 = atomicReferenceFieldUpdater.get(this);
                            break;
                        }
                    } else {
                        obj2 = b3;
                        break;
                    }
                }
            }
        }
        complete(obj, obj2);
        return obj2;
    }

    public abstract z b(Object obj);

    public abstract void complete(Object obj, Object obj2);
}
