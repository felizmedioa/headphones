package Y1;

import java.util.concurrent.Future;

public abstract /* synthetic */ class j0 {
    public static final void cancelFutureOnCancellation(C0192i iVar, Future<?> future) {
        iVar.invokeOnCancellation(new C0189f(future));
    }
}
