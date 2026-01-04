package a2;

import F1.a;
import I1.k;
import Y1.A;

/* renamed from: a2.f  reason: case insensitive filesystem */
public abstract class C0229f {
    public static final void handleUncaughtCoroutineException(k kVar, Throwable th) {
        Throwable th2;
        for (A handleException : C0228e.f2116a) {
            try {
                handleException.handleException(kVar, th);
            } catch (Throwable th3) {
                if (th == th3) {
                    th2 = th;
                } else {
                    th2 = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    a.addSuppressed(th2, th);
                }
                C0228e.propagateExceptionFinalResort(th2);
            }
        }
        try {
            a.addSuppressed(th, new g(kVar));
        } catch (Throwable unused) {
        }
        C0228e.propagateExceptionFinalResort(th);
    }
}
