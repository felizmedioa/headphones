package Y1;

import F1.j;
import I1.e;
import I1.k;
import P1.a;
import Q1.l;
import a2.C;
import a2.h;

public abstract class N {
    public static final <T> void dispatch(M m2, int i2) {
        boolean z2;
        boolean z3;
        e a3 = m2.a();
        boolean z4 = false;
        if (i2 == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && (a3 instanceof h)) {
            if (i2 == 1 || i2 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i3 = m2.f1945c;
            if (i3 == 1 || i3 == 2) {
                z4 = true;
            }
            if (z3 == z4) {
                C0207y yVar = ((h) a3).f2118d;
                k e2 = ((h) a3).f2119e.e();
                if (yVar.c()) {
                    yVar.dispatch(e2, m2);
                    return;
                }
                x0 x0Var = x0.f2020a;
                T a4 = x0.a();
                if (a4.f1950c >= 4294967296L) {
                    a4.dispatchUnconfined(m2);
                    return;
                }
                a4.incrementUseCount(true);
                try {
                    resume(m2, m2.a(), true);
                    do {
                    } while (a4.d());
                } catch (Throwable th) {
                    a4.decrementUseCount(true);
                    throw th;
                }
                a4.decrementUseCount(true);
                return;
            }
        }
        resume(m2, a3, z2);
    }

    public static final <T> void resume(M m2, e eVar, boolean z2) {
        Object obj;
        A0 a02;
        Object f2 = m2.f();
        Throwable b3 = m2.b(f2);
        if (b3 != null) {
            int i2 = j.f937a;
            obj = F1.k.a(b3);
        } else {
            int i3 = j.f937a;
            obj = m2.c(f2);
        }
        if (z2) {
            l.checkNotNull(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            h hVar = (h) eVar;
            e eVar2 = hVar.f2119e;
            k e2 = eVar2.e();
            Object a3 = C.a(e2, hVar.f2121g);
            if (a3 != C.f2101a) {
                a02 = C0205w.a(eVar2, e2, a3);
            } else {
                a02 = null;
            }
            try {
                hVar.f2119e.resumeWith(obj);
                if (a02 == null || a02.H()) {
                    C.restoreThreadContext(e2, a3);
                }
            } catch (Throwable th) {
                if (a02 == null || a02.H()) {
                    C.restoreThreadContext(e2, a3);
                }
                throw th;
            }
        } else {
            eVar.resumeWith(obj);
        }
    }

    public static final void resumeWithStackTrace(e eVar, Throwable th) {
        int i2 = j.f937a;
        eVar.resumeWith(F1.k.a(th));
    }

    public static final void runUnconfinedEventLoop(M m2, T t2, a aVar) {
        t2.incrementUseCount(true);
        try {
            aVar.b();
            do {
            } while (t2.d());
        } catch (Throwable th) {
            m2.handleFatalException$kotlinx_coroutines_core(th, (Throwable) null);
        } finally {
            Q1.k.finallyStart(1);
            t2.decrementUseCount(true);
            Q1.k.finallyEnd(1);
        }
    }

    public static /* synthetic */ void getMODE_CANCELLABLE$annotations() {
    }
}
