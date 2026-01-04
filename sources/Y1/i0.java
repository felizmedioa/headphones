package Y1;

import I1.k;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

public abstract class i0 {
    public static final void cancelFutureOnCancellation(C0192i iVar, Future<?> future) {
        j0.cancelFutureOnCancellation(iVar, future);
    }

    public static final void ensureActive(k kVar) {
        k0.ensureActive(kVar);
    }

    public static final void cancel(k kVar, CancellationException cancellationException) {
        k0.cancel(kVar, cancellationException);
    }

    public static final void ensureActive(f0 f0Var) {
        k0.ensureActive(f0Var);
    }

    public static final void cancel(f0 f0Var, String str, Throwable th) {
        k0.cancel(f0Var, str, th);
    }

    public static final void cancelChildren(k kVar, CancellationException cancellationException) {
        k0.cancelChildren(kVar, cancellationException);
    }

    public static final void cancelChildren(f0 f0Var, CancellationException cancellationException) {
        k0.cancelChildren(f0Var, cancellationException);
    }
}
