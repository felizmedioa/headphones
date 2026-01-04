package a2;

import F1.j;
import I1.e;
import I1.k;
import K1.d;
import Q1.l;
import Y1.A0;
import Y1.C0193j;
import Y1.C0201s;
import Y1.C0205w;
import Y1.C0207y;
import Y1.C0208z;
import Y1.H;
import Y1.M;
import Y1.T;
import Y1.f0;
import Y1.m0;
import Y1.x0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class h extends M implements d, e {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* renamed from: d  reason: collision with root package name */
    public final C0207y f2118d;

    /* renamed from: e  reason: collision with root package name */
    public final e f2119e;

    /* renamed from: f  reason: collision with root package name */
    public Object f2120f = i.f2122a;

    /* renamed from: g  reason: collision with root package name */
    public final Object f2121g;

    public h(C0207y yVar, e eVar) {
        super(-1);
        this.f2118d = yVar;
        this.f2119e = eVar;
        Object h2 = eVar.e().h(0, C.f2102b);
        l.checkNotNull(h2);
        this.f2121g = h2;
    }

    public final void awaitReusability$kotlinx_coroutines_core() {
        do {
        } while (h.get(this) == i.f2123b);
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th) {
        if (obj instanceof C0201s) {
            ((C0201s) obj).f2014b.g(th);
        }
    }

    public final d d() {
        e eVar = this.f2119e;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    public final void dispatchYield$kotlinx_coroutines_core(k kVar, Object obj) {
        this.f2120f = obj;
        this.f1945c = 1;
        this.f2118d.dispatchYield(kVar, this);
    }

    public final k e() {
        return this.f2119e.e();
    }

    public final Object f() {
        Object obj = this.f2120f;
        this.f2120f = i.f2122a;
        return obj;
    }

    public final void release$kotlinx_coroutines_core() {
        C0193j jVar;
        awaitReusability$kotlinx_coroutines_core();
        Object obj = h.get(this);
        if (obj instanceof C0193j) {
            jVar = (C0193j) obj;
        } else {
            jVar = null;
        }
        if (jVar != null) {
            jVar.detachChild$kotlinx_coroutines_core();
        }
    }

    public final void resumeCancellableWith$kotlinx_coroutines_core(Object obj, P1.l lVar) {
        k e2;
        Object a3;
        A0 a02;
        Object N = H.N(obj, lVar);
        e eVar = this.f2119e;
        eVar.e();
        C0207y yVar = this.f2118d;
        if (yVar.c()) {
            this.f2120f = N;
            this.f1945c = 1;
            yVar.dispatch(eVar.e(), this);
            return;
        }
        x0 x0Var = x0.f2020a;
        T a4 = x0.a();
        if (a4.f1950c >= 4294967296L) {
            this.f2120f = N;
            this.f1945c = 1;
            a4.dispatchUnconfined(this);
            return;
        }
        a4.incrementUseCount(true);
        try {
            f0 f0Var = (f0) eVar.e().b(C0208z.f2024b);
            if (f0Var == null || f0Var.a()) {
                Object obj2 = this.f2121g;
                e2 = eVar.e();
                a3 = C.a(e2, obj2);
                if (a3 != C.f2101a) {
                    a02 = C0205w.a(eVar, e2, a3);
                } else {
                    a02 = null;
                }
                eVar.resumeWith(obj);
                Q1.k.finallyStart(1);
                if (a02 == null || a02.H()) {
                    C.restoreThreadContext(e2, a3);
                }
                Q1.k.finallyEnd(1);
            } else {
                CancellationException r2 = ((m0) f0Var).r();
                cancelCompletedResult$kotlinx_coroutines_core(N, r2);
                int i2 = j.f937a;
                resumeWith(F1.k.a(r2));
            }
            do {
            } while (a4.d());
            Q1.k.finallyStart(1);
        } catch (Throwable th) {
            Q1.k.finallyStart(1);
            a4.decrementUseCount(true);
            Q1.k.finallyEnd(1);
            throw th;
        }
        a4.decrementUseCount(true);
        Q1.k.finallyEnd(1);
    }

    public final void resumeUndispatchedWith$kotlinx_coroutines_core(Object obj) {
        A0 a02;
        e eVar = this.f2119e;
        k e2 = eVar.e();
        Object a3 = C.a(e2, this.f2121g);
        if (a3 != C.f2101a) {
            a02 = C0205w.a(eVar, e2, a3);
        } else {
            a02 = null;
        }
        try {
            eVar.resumeWith(obj);
        } finally {
            Q1.k.finallyStart(1);
            if (a02 == null || a02.H()) {
                C.restoreThreadContext(e2, a3);
            }
            Q1.k.finallyEnd(1);
        }
    }

    public void resumeWith(Object obj) {
        k e2;
        Object a3;
        e eVar = this.f2119e;
        k e3 = eVar.e();
        Object N = H.N(obj, (P1.l) null);
        C0207y yVar = this.f2118d;
        if (yVar.c()) {
            this.f2120f = N;
            this.f1945c = 0;
            yVar.dispatch(e3, this);
            return;
        }
        x0 x0Var = x0.f2020a;
        T a4 = x0.a();
        if (a4.f1950c >= 4294967296L) {
            this.f2120f = N;
            this.f1945c = 0;
            a4.dispatchUnconfined(this);
            return;
        }
        a4.incrementUseCount(true);
        try {
            e2 = eVar.e();
            a3 = C.a(e2, this.f2121g);
            eVar.resumeWith(obj);
            C.restoreThreadContext(e2, a3);
            do {
            } while (a4.d());
        } catch (Throwable th) {
            a4.decrementUseCount(true);
            throw th;
        }
        a4.decrementUseCount(true);
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f2118d + ", " + H.M(this.f2119e) + ']';
    }

    public static /* synthetic */ void get_state$kotlinx_coroutines_core$annotations() {
    }

    public final e a() {
        return this;
    }
}
