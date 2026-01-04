package Y1;

import I1.k;
import W1.e;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

public abstract /* synthetic */ class k0 {
    public static final void cancel(f0 f0Var, String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        f0Var.cancel(cancellationException);
    }

    public static /* synthetic */ void cancel$default(k kVar, CancellationException cancellationException, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cancellationException = null;
        }
        i0.cancel(kVar, cancellationException);
    }

    public static final void cancelChildren(f0 f0Var, CancellationException cancellationException) {
        Iterator it = ((m0) f0Var).s().iterator();
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                ((f0) eVar.next()).cancel(cancellationException);
            } else {
                return;
            }
        }
    }

    public static /* synthetic */ void cancelChildren$default(f0 f0Var, CancellationException cancellationException, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cancellationException = null;
        }
        i0.cancelChildren(f0Var, cancellationException);
    }

    public static final void ensureActive(f0 f0Var) {
        if (!f0Var.a()) {
            throw ((m0) f0Var).r();
        }
    }

    public static /* synthetic */ void cancel$default(f0 f0Var, String str, Throwable th, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        i0.cancel(f0Var, str, th);
    }

    public static /* synthetic */ void cancelChildren$default(f0 f0Var, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        cancelChildren(f0Var, th);
    }

    public static final void ensureActive(k kVar) {
        f0 f0Var = (f0) kVar.b(C0208z.f2024b);
        if (f0Var != null) {
            i0.ensureActive(f0Var);
        }
    }

    public static final void cancel(k kVar, CancellationException cancellationException) {
        f0 f0Var = (f0) kVar.b(C0208z.f2024b);
        if (f0Var != null) {
            f0Var.cancel(cancellationException);
        }
    }

    public static /* synthetic */ void cancelChildren$default(k kVar, CancellationException cancellationException, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cancellationException = null;
        }
        i0.cancelChildren(kVar, cancellationException);
    }

    public static /* synthetic */ void cancelChildren$default(k kVar, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = null;
        }
        cancelChildren(kVar, th);
    }

    public static final void cancelChildren(f0 f0Var, Throwable th) {
        m0 m0Var = (m0) f0Var;
        Iterator it = m0Var.s().iterator();
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                f0 f0Var2 = (f0) eVar.next();
                m0 m0Var2 = f0Var2 instanceof m0 ? (m0) f0Var2 : null;
                if (m0Var2 != null) {
                    m0Var2.cancelInternal(th == null ? new g0("Job was cancelled", (Throwable) null, m0Var) : th);
                }
            } else {
                return;
            }
        }
    }

    public static final void cancelChildren(k kVar, CancellationException cancellationException) {
        f0 f0Var = (f0) kVar.b(C0208z.f2024b);
        if (f0Var != null) {
            Iterator it = ((m0) f0Var).s().iterator();
            while (true) {
                e eVar = (e) it;
                if (eVar.hasNext()) {
                    ((f0) eVar.next()).cancel(cancellationException);
                } else {
                    return;
                }
            }
        }
    }

    public static final void cancelChildren(k kVar, Throwable th) {
        f0 f0Var = (f0) kVar.b(C0208z.f2024b);
        if (f0Var != null) {
            Iterator it = ((m0) f0Var).s().iterator();
            while (true) {
                e eVar = (e) it;
                if (eVar.hasNext()) {
                    f0 f0Var2 = (f0) eVar.next();
                    m0 m0Var = f0Var2 instanceof m0 ? (m0) f0Var2 : null;
                    if (m0Var != null) {
                        m0Var.cancelInternal(th == null ? new g0("Job was cancelled", (Throwable) null, f0Var) : th);
                    }
                } else {
                    return;
                }
            }
        }
    }
}
