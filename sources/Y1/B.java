package Y1;

import F1.a;
import I1.k;
import a2.C0229f;

public abstract class B {
    public static final void handleCoroutineException(k kVar, Throwable th) {
        try {
            A a3 = (A) kVar.b(C0208z.f2023a);
            if (a3 != null) {
                a3.handleException(kVar, th);
            } else {
                C0229f.handleUncaughtCoroutineException(kVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                a.addSuppressed(runtimeException, th);
                th = runtimeException;
            }
            C0229f.handleUncaughtCoroutineException(kVar, th);
        }
    }
}
