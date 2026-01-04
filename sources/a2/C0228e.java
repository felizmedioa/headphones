package a2;

import Q1.l;
import W1.a;
import W1.j;
import W1.n;
import Y1.A;
import Z1.b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* renamed from: a2.e  reason: case insensitive filesystem */
public abstract class C0228e {

    /* renamed from: a  reason: collision with root package name */
    public static final List f2116a;

    static {
        try {
            Iterator it = Arrays.asList(new A[]{new b()}).iterator();
            l.checkNotNullParameter(it, "<this>");
            j jVar = new j(it);
            l.checkNotNullParameter(jVar, "<this>");
            f2116a = n.a(new a(jVar));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static final void ensurePlatformExceptionHandlerLoaded(A a3) {
        if (!f2116a.contains(a3)) {
            throw new IllegalStateException("Exception handler was not found via a ServiceLoader");
        }
    }

    public static final void propagateExceptionFinalResort(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
