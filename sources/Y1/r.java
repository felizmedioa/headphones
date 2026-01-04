package Y1;

import Q1.g;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class r {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2011b = AtomicIntegerFieldUpdater.newUpdater(r.class, "_handled");
    private volatile int _handled;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f2012a;

    public r(Throwable th, boolean z2) {
        this.f2012a = th;
        this._handled = z2 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f2012a + ']';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Throwable th, boolean z2, int i2, g gVar) {
        this(th, (i2 & 2) != 0 ? false : z2);
    }
}
