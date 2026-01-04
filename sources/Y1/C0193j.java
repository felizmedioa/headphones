package Y1;

import F1.j;
import I1.e;
import I1.k;
import K1.d;
import P1.l;
import Q1.g;
import a2.h;
import a2.i;
import a2.y;
import a2.z;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: Y1.j  reason: case insensitive filesystem */
public class C0193j extends M implements C0192i, d, C0 {

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1974f;

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1975g;
    public static final AtomicReferenceFieldUpdater h;
    private volatile int _decisionAndIndex = 536870911;
    private volatile Object _parentHandle;
    private volatile Object _state = C0186d.f1968a;

    /* renamed from: d  reason: collision with root package name */
    public final e f1976d;

    /* renamed from: e  reason: collision with root package name */
    public final k f1977e;

    static {
        Class<C0193j> cls = C0193j.class;
        f1974f = AtomicIntegerFieldUpdater.newUpdater(cls, "_decisionAndIndex");
        Class<Object> cls2 = Object.class;
        f1975g = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state");
        h = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle");
    }

    public C0193j(e eVar, int i2) {
        super(i2);
        this.f1976d = eVar;
        this.f1977e = eVar.e();
    }

    public static void k(t0 t0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + t0Var + ", already has " + obj).toString());
    }

    public final e a() {
        return this.f1976d;
    }

    public final Throwable b(Object obj) {
        Throwable b3 = super.b(obj);
        if (b3 != null) {
            return b3;
        }
        return null;
    }

    public final Object c(Object obj) {
        if (obj instanceof C0200q) {
            return ((C0200q) obj).f2006a;
        }
        return obj;
    }

    public final void callCancelHandler(C0190g gVar, Throwable th) {
        try {
            gVar.invoke(th);
        } catch (Throwable th2) {
            B.handleCoroutineException(this.f1977e, new C0203u("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void callOnCancellation(l lVar, Throwable th) {
        try {
            lVar.g(th);
        } catch (Throwable th2) {
            B.handleCoroutineException(this.f1977e, new C0203u("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th) {
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1975g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof t0) {
                throw new IllegalStateException("Not completed");
            } else if (!(obj2 instanceof r)) {
                if (obj2 instanceof C0200q) {
                    C0200q qVar = (C0200q) obj2;
                    if (qVar.f2010e == null) {
                        C0200q a3 = C0200q.a(qVar, (C0190g) null, th, 15);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a3)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                th2 = th;
                            }
                        }
                        qVar.invokeHandlers(this, th);
                        return;
                    }
                    throw new IllegalStateException("Must be called at most once");
                }
                th2 = th;
                C0200q qVar2 = new C0200q(obj2, (C0190g) null, (l) null, (Object) null, th2, 14, (g) null);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, qVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
                th = th2;
            } else {
                return;
            }
        }
    }

    public void completeResume(Object obj) {
        i(this.f1945c);
    }

    public final d d() {
        e eVar = this.f1976d;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    public final void detachChild$kotlinx_coroutines_core() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        P p2 = (P) atomicReferenceFieldUpdater.get(this);
        if (p2 != null) {
            p2.dispose();
            atomicReferenceFieldUpdater.set(this, s0.f2015a);
        }
    }

    public final k e() {
        return this.f1977e;
    }

    public final Object f() {
        return f1975g.get(this);
    }

    public final void g(y yVar, Throwable th) {
        k kVar = this.f1977e;
        int i2 = f1974f.get(this) & 536870911;
        if (i2 != 536870911) {
            try {
                yVar.onCancellation(i2, th, kVar);
            } catch (Throwable th2) {
                B.handleCoroutineException(kVar, new C0203u("Exception in invokeOnCancellation handler for " + this, th2));
            }
        } else {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        if (a2.h.h.get(r0) != null) goto L_0x0055;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(java.lang.Throwable r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1975g
            java.lang.Object r1 = r0.get(r4)
            boolean r2 = r1 instanceof Y1.t0
            if (r2 != 0) goto L_0x000b
            return
        L_0x000b:
            Y1.l r2 = new Y1.l
            boolean r3 = r1 instanceof Y1.C0190g
            if (r3 != 0) goto L_0x0018
            boolean r3 = r1 instanceof a2.y
            if (r3 == 0) goto L_0x0016
            goto L_0x0018
        L_0x0016:
            r3 = 0
            goto L_0x0019
        L_0x0018:
            r3 = 1
        L_0x0019:
            r2.<init>(r4, r5, r3)
        L_0x001c:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L_0x005b
            r0 = r1
            Y1.t0 r0 = (Y1.t0) r0
            boolean r2 = r0 instanceof Y1.C0190g
            if (r2 == 0) goto L_0x002f
            Y1.g r1 = (Y1.C0190g) r1
            r4.callCancelHandler(r1, r5)
            goto L_0x0038
        L_0x002f:
            boolean r0 = r0 instanceof a2.y
            if (r0 == 0) goto L_0x0038
            a2.y r1 = (a2.y) r1
            r4.g(r1, r5)
        L_0x0038:
            int r5 = r4.f1945c
            r0 = 2
            if (r5 != r0) goto L_0x0052
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"
            I1.e r0 = r4.f1976d
            Q1.l.checkNotNull(r0, r5)
            a2.h r0 = (a2.h) r0
            r0.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = a2.h.h
            java.lang.Object r5 = r5.get(r0)
            if (r5 == 0) goto L_0x0052
            goto L_0x0055
        L_0x0052:
            r4.detachChild$kotlinx_coroutines_core()
        L_0x0055:
            int r5 = r4.f1945c
            r4.i(r5)
            return
        L_0x005b:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L_0x001c
            goto L_0x0000
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.C0193j.h(java.lang.Throwable):void");
    }

    public final void i(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1974f;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 == 1) {
                    N.dispatch(this, i2);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x001a A[LOOP:0: B:3:0x001a->B:7:0x0026, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initCancellability() {
        /*
            r5 = this;
            Y1.z r0 = Y1.C0208z.f2024b
            I1.k r1 = r5.f1977e
            I1.i r0 = r1.b(r0)
            Y1.f0 r0 = (Y1.f0) r0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = h
            r2 = 0
            if (r0 != 0) goto L_0x0010
            goto L_0x0029
        L_0x0010:
            Y1.m r3 = new Y1.m
            r3.<init>(r5)
            r4 = 2
            Y1.P r0 = Y1.e0.a(r0, r3, r4)
        L_0x001a:
            boolean r3 = r1.compareAndSet(r5, r2, r0)
            if (r3 == 0) goto L_0x0022
        L_0x0020:
            r2 = r0
            goto L_0x0029
        L_0x0022:
            java.lang.Object r3 = r1.get(r5)
            if (r3 == 0) goto L_0x001a
            goto L_0x0020
        L_0x0029:
            if (r2 != 0) goto L_0x002c
            goto L_0x003e
        L_0x002c:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1975g
            java.lang.Object r0 = r0.get(r5)
            boolean r0 = r0 instanceof Y1.t0
            if (r0 != 0) goto L_0x003e
            r2.dispose()
            Y1.s0 r0 = Y1.s0.f2015a
            r1.set(r5, r0)
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.C0193j.initCancellability():void");
    }

    public void invokeOnCancellation(y yVar, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1974f;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        j(yVar);
    }

    public final void j(t0 t0Var) {
        boolean z2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1975g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0186d) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, t0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if (obj instanceof C0190g) {
                z2 = true;
            } else {
                z2 = obj instanceof y;
            }
            Throwable th = null;
            if (z2) {
                k(t0Var, obj);
                throw null;
            } else if (obj instanceof r) {
                r rVar = (r) obj;
                rVar.getClass();
                if (!r.f2011b.compareAndSet(rVar, 0, 1)) {
                    k(t0Var, obj);
                    throw null;
                } else if (obj instanceof C0195l) {
                    if (!(obj instanceof r)) {
                        rVar = null;
                    }
                    if (rVar != null) {
                        th = rVar.f2012a;
                    }
                    if (t0Var instanceof C0190g) {
                        callCancelHandler((C0190g) t0Var, th);
                        return;
                    }
                    Q1.l.checkNotNull(t0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                    g((y) t0Var, th);
                    return;
                } else {
                    return;
                }
            } else if (obj instanceof C0200q) {
                C0200q qVar = (C0200q) obj;
                if (qVar.f2007b != null) {
                    k(t0Var, obj);
                    throw null;
                } else if (!(t0Var instanceof y)) {
                    Q1.l.checkNotNull(t0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    C0190g gVar = (C0190g) t0Var;
                    Throwable th2 = qVar.f2010e;
                    if (th2 != null) {
                        callCancelHandler(gVar, th2);
                        return;
                    }
                    C0200q a3 = C0200q.a(qVar, gVar, (Throwable) null, 29);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a3)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    return;
                } else {
                    return;
                }
            } else if (!(t0Var instanceof y)) {
                Q1.l.checkNotNull(t0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C0200q qVar2 = new C0200q(obj, (C0190g) t0Var, (l) null, (Object) null, (Throwable) null, 28, (g) null);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, qVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0054, code lost:
        if (a2.h.h.get(r1) != null) goto L_0x005a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(java.lang.Object r12, int r13, P1.l r14) {
        /*
            r11 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = f1975g
            java.lang.Object r9 = r8.get(r11)
            boolean r0 = r9 instanceof Y1.t0
            r2 = 1
            if (r0 == 0) goto L_0x0065
            r0 = r9
            Y1.t0 r0 = (Y1.t0) r0
            boolean r3 = r12 instanceof Y1.r
            r10 = 2
            if (r3 == 0) goto L_0x0016
        L_0x0013:
            r0 = r12
            r3 = r14
            goto L_0x0038
        L_0x0016:
            if (r13 == r2) goto L_0x001a
            if (r13 != r10) goto L_0x0013
        L_0x001a:
            if (r14 != 0) goto L_0x0021
            boolean r2 = r0 instanceof Y1.C0190g
            if (r2 != 0) goto L_0x0021
            goto L_0x0013
        L_0x0021:
            Y1.q r2 = new Y1.q
            boolean r3 = r0 instanceof Y1.C0190g
            if (r3 == 0) goto L_0x002a
            Y1.g r0 = (Y1.C0190g) r0
            goto L_0x002b
        L_0x002a:
            r0 = 0
        L_0x002b:
            r4 = 0
            r6 = 16
            r5 = 0
            r7 = 0
            r1 = r2
            r2 = r0
            r0 = r1
            r1 = r12
            r3 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
        L_0x0038:
            boolean r2 = r8.compareAndSet(r11, r9, r0)
            if (r2 == 0) goto L_0x005e
            int r0 = r11.f1945c
            if (r0 != r10) goto L_0x0057
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"
            I1.e r1 = r11.f1976d
            Q1.l.checkNotNull(r1, r0)
            a2.h r1 = (a2.h) r1
            r1.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = a2.h.h
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L_0x0057
            goto L_0x005a
        L_0x0057:
            r11.detachChild$kotlinx_coroutines_core()
        L_0x005a:
            r11.i(r13)
            return
        L_0x005e:
            java.lang.Object r2 = r8.get(r11)
            if (r2 == r9) goto L_0x0038
            goto L_0x0000
        L_0x0065:
            r3 = r14
            boolean r0 = r9 instanceof Y1.C0195l
            if (r0 == 0) goto L_0x0080
            Y1.l r9 = (Y1.C0195l) r9
            r9.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Y1.C0195l.f1978c
            r4 = 0
            boolean r0 = r0.compareAndSet(r9, r4, r2)
            if (r0 == 0) goto L_0x0080
            if (r3 == 0) goto L_0x007f
            java.lang.Throwable r0 = r9.f2012a
            r11.callOnCancellation(r14, r0)
        L_0x007f:
            return
        L_0x0080:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Already resumed, but proposed with update "
            r2.<init>(r3)
            r2.append(r12)
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.C0193j.l(java.lang.Object, int, P1.l):void");
    }

    public final void parentCancelled$kotlinx_coroutines_core(Throwable th) {
        int i2 = this.f1945c;
        e eVar = this.f1976d;
        if (i2 == 2) {
            Q1.l.checkNotNull(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            h hVar = (h) eVar;
            hVar.getClass();
            if (h.h.get(hVar) != null) {
                Q1.l.checkNotNull(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
                h hVar2 = (h) eVar;
                hVar2.getClass();
                loop0:
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.h;
                    Object obj = atomicReferenceFieldUpdater.get(hVar2);
                    z zVar = i.f2123b;
                    if (!Q1.l.a(obj, zVar)) {
                        if (!(obj instanceof Throwable)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(hVar2, obj, (Object) null)) {
                                if (atomicReferenceFieldUpdater.get(hVar2) != obj) {
                                }
                            }
                            break loop0;
                        }
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar2, zVar, th)) {
                        if (atomicReferenceFieldUpdater.get(hVar2) != zVar) {
                        }
                    }
                    return;
                }
            }
        }
        h(th);
        if (this.f1945c == 2) {
            Q1.l.checkNotNull(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            h hVar3 = (h) eVar;
            hVar3.getClass();
            if (h.h.get(hVar3) != null) {
                return;
            }
        }
        detachChild$kotlinx_coroutines_core();
    }

    public final void releaseClaimedReusableContinuation$kotlinx_coroutines_core() {
        h hVar;
        e eVar = this.f1976d;
        Throwable th = null;
        if (eVar instanceof h) {
            hVar = (h) eVar;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            loop0:
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.h;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                z zVar = i.f2123b;
                if (obj == zVar) {
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar, zVar, this)) {
                            break loop0;
                        } else if (atomicReferenceFieldUpdater.get(hVar) != zVar) {
                        }
                    }
                } else if (obj instanceof Throwable) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, (Object) null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = obj;
                } else {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
            }
            if (th != null) {
                detachChild$kotlinx_coroutines_core();
                h(th);
            }
        }
    }

    public void resume(Object obj, l lVar) {
        l(obj, this.f1945c, lVar);
    }

    public void resumeUndispatched(C0207y yVar, Object obj) {
        h hVar;
        C0207y yVar2;
        int i2;
        e eVar = this.f1976d;
        if (eVar instanceof h) {
            hVar = (h) eVar;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            yVar2 = hVar.f2118d;
        } else {
            yVar2 = null;
        }
        if (yVar2 == yVar) {
            i2 = 4;
        } else {
            i2 = this.f1945c;
        }
        l(obj, i2, (l) null);
    }

    public void resumeUndispatchedWithException(C0207y yVar, Throwable th) {
        h hVar;
        C0207y yVar2;
        int i2;
        e eVar = this.f1976d;
        if (eVar instanceof h) {
            hVar = (h) eVar;
        } else {
            hVar = null;
        }
        r rVar = new r(th, false, 2, (g) null);
        if (hVar != null) {
            yVar2 = hVar.f2118d;
        } else {
            yVar2 = null;
        }
        if (yVar2 == yVar) {
            i2 = 4;
        } else {
            i2 = this.f1945c;
        }
        l(rVar, i2, (l) null);
    }

    public void resumeWith(Object obj) {
        Throwable a3 = j.a(obj);
        if (a3 != null) {
            obj = new r(a3, false, 2, (g) null);
        }
        l(obj, this.f1945c, (l) null);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(H.M(this.f1976d));
        sb.append("){");
        Object obj = f1975g.get(this);
        if (obj instanceof t0) {
            str = "Active";
        } else if (obj instanceof C0195l) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(H.t(this));
        return sb.toString();
    }

    public void invokeOnCancellation(l lVar) {
        j(lVar instanceof C0190g ? (C0190g) lVar : new C0185c0(lVar));
    }
}
