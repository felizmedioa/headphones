package Y1;

import F1.m;
import java.util.concurrent.Future;

/* renamed from: Y1.f  reason: case insensitive filesystem */
public final class C0189f extends C0190g {

    /* renamed from: a  reason: collision with root package name */
    public final Future f1972a;

    public C0189f(Future<?> future) {
        this.f1972a = future;
    }

    public final /* bridge */ /* synthetic */ Object g(Object obj) {
        invoke((Throwable) obj);
        return m.f942c;
    }

    public void invoke(Throwable th) {
        if (th != null) {
            this.f1972a.cancel(false);
        }
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f1972a + ']';
    }
}
