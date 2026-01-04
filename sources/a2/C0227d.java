package a2;

import Q1.l;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: a2.d  reason: case insensitive filesystem */
public abstract class C0227d {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2114a;

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2115b;
    private volatile Object _next;
    private volatile Object _prev;

    static {
        Class<C0227d> cls = C0227d.class;
        Class<Object> cls2 = Object.class;
        f2114a = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next");
        f2115b = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev");
    }

    public C0227d(C0227d dVar) {
        this._prev = dVar;
    }

    public abstract boolean a();

    public final void cleanPrev() {
        f2115b.lazySet(this, (Object) null);
    }

    public final void remove() {
        C0227d dVar;
        C0227d dVar2;
        C0227d dVar3;
        C0227d dVar4;
        C0227d dVar5;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2114a;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == C0226c.f2113a) {
            dVar = null;
        } else {
            dVar = (C0227d) obj;
        }
        if (dVar != null) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2115b;
                C0227d dVar6 = (C0227d) atomicReferenceFieldUpdater2.get(this);
                while (dVar6 != null && dVar6.a()) {
                    dVar6 = (C0227d) atomicReferenceFieldUpdater2.get(dVar6);
                }
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 == C0226c.f2113a) {
                    dVar2 = null;
                } else {
                    dVar2 = (C0227d) obj2;
                }
                l.checkNotNull(dVar2);
                while (dVar2.a()) {
                    Object obj3 = atomicReferenceFieldUpdater.get(dVar2);
                    if (obj3 == C0226c.f2113a) {
                        dVar5 = null;
                    } else {
                        dVar5 = (C0227d) obj3;
                    }
                    if (dVar5 == null) {
                        break;
                    }
                    dVar2 = dVar5;
                }
                while (true) {
                    Object obj4 = atomicReferenceFieldUpdater2.get(dVar2);
                    if (((C0227d) obj4) == null) {
                        dVar3 = null;
                    } else {
                        dVar3 = dVar6;
                    }
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(dVar2, obj4, dVar3)) {
                            break;
                        } else if (atomicReferenceFieldUpdater2.get(dVar2) != obj4) {
                        }
                    }
                }
                if (dVar6 != null) {
                    atomicReferenceFieldUpdater.set(dVar6, dVar2);
                }
                if (dVar2.a()) {
                    Object obj5 = atomicReferenceFieldUpdater.get(dVar2);
                    if (obj5 == C0226c.f2113a) {
                        dVar4 = null;
                    } else {
                        dVar4 = (C0227d) obj5;
                    }
                    if (dVar4 != null) {
                        continue;
                    }
                }
                if (dVar6 == null || !dVar6.a()) {
                    return;
                }
            }
        }
    }
}
