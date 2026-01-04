package a2;

import Q1.l;
import Q1.p;
import Y1.H;
import Y1.r0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class n {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2132a;

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2133b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2134c;
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public static abstract class a extends C0225b {

        /* renamed from: b  reason: collision with root package name */
        public final n f2135b;

        /* renamed from: c  reason: collision with root package name */
        public r0 f2136c;

        public a(n nVar) {
            this.f2135b = nVar;
        }

        public void complete(n nVar, Object obj) {
            boolean z2 = obj == null;
            n nVar2 = this.f2135b;
            n nVar3 = z2 ? nVar2 : this.f2136c;
            if (nVar3 != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n.f2132a;
                while (!atomicReferenceFieldUpdater.compareAndSet(nVar, this, nVar3)) {
                    if (atomicReferenceFieldUpdater.get(nVar) != this) {
                        return;
                    }
                }
                if (z2) {
                    r0 r0Var = this.f2136c;
                    l.checkNotNull(r0Var);
                    nVar2.i(r0Var);
                }
            }
        }
    }

    static {
        Class<n> cls = n.class;
        Class<Object> cls2 = Object.class;
        f2132a = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next");
        f2133b = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev");
        f2134c = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_removedRef");
    }

    public final void addLast(n nVar) {
        while (true) {
            n l2 = l();
            f2133b.lazySet(nVar, l2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2132a;
            atomicReferenceFieldUpdater.lazySet(nVar, this);
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(l2, this, nVar)) {
                    nVar.i(this);
                    return;
                } else if (atomicReferenceFieldUpdater.get(l2) != this) {
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003e, code lost:
        r6 = ((a2.v) r6).f2149a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0046, code lost:
        if (r5.compareAndSet(r4, r3, r6) == false) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004e, code lost:
        if (r5.get(r4) == r3) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final a2.n h() {
        /*
            r9 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f2133b
            java.lang.Object r1 = r0.get(r9)
            a2.n r1 = (a2.n) r1
            r2 = 0
            r3 = r1
        L_0x000a:
            r4 = r2
        L_0x000b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = f2132a
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L_0x0024
            if (r1 != r3) goto L_0x0016
            goto L_0x002d
        L_0x0016:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L_0x001d
            goto L_0x002d
        L_0x001d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L_0x0016
            goto L_0x0000
        L_0x0024:
            boolean r7 = r9.m()
            if (r7 == 0) goto L_0x002b
            return r2
        L_0x002b:
            if (r6 != 0) goto L_0x002e
        L_0x002d:
            return r3
        L_0x002e:
            boolean r7 = r6 instanceof a2.u
            if (r7 == 0) goto L_0x0038
            a2.u r6 = (a2.u) r6
            r6.a(r3)
            goto L_0x0000
        L_0x0038:
            boolean r7 = r6 instanceof a2.v
            if (r7 == 0) goto L_0x0058
            if (r4 == 0) goto L_0x0051
            a2.v r6 = (a2.v) r6
            a2.n r6 = r6.f2149a
        L_0x0042:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L_0x004a
            r3 = r4
            goto L_0x000a
        L_0x004a:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L_0x0042
            goto L_0x0000
        L_0x0051:
            java.lang.Object r3 = r0.get(r3)
            a2.n r3 = (a2.n) r3
            goto L_0x000b
        L_0x0058:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            Q1.l.checkNotNull(r6, r4)
            r4 = r6
            a2.n r4 = (a2.n) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto L_0x000b
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.n.h():a2.n");
    }

    public final void i(n nVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2133b;
            n nVar2 = (n) atomicReferenceFieldUpdater.get(nVar);
            if (j() == nVar) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(nVar, nVar2, this)) {
                        if (m()) {
                            nVar.h();
                            return;
                        }
                        return;
                    } else if (atomicReferenceFieldUpdater.get(nVar) != nVar2) {
                    }
                }
            } else {
                return;
            }
        }
    }

    public final Object j() {
        while (true) {
            Object obj = f2132a.get(this);
            if (!(obj instanceof u)) {
                return obj;
            }
            ((u) obj).a(this);
        }
    }

    public final n k() {
        v vVar;
        n nVar;
        Object j2 = j();
        z zVar = m.f2131a;
        if (j2 instanceof v) {
            vVar = (v) j2;
        } else {
            vVar = null;
        }
        if (vVar != null && (nVar = vVar.f2149a) != null) {
            return nVar;
        }
        l.checkNotNull(j2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (n) j2;
    }

    public final n l() {
        n h = h();
        if (h != null) {
            return h;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2133b;
        Object obj = atomicReferenceFieldUpdater.get(this);
        while (true) {
            n nVar = (n) obj;
            if (!nVar.m()) {
                return nVar;
            }
            obj = atomicReferenceFieldUpdater.get(nVar);
        }
    }

    public boolean m() {
        return j() instanceof v;
    }

    public String toString() {
        return new p(this, H.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + H.t(this);
    }

    public final void validateNode$kotlinx_coroutines_core(n nVar, n nVar2) {
    }
}
