package Y1;

import F1.m;
import P1.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Y1.d0  reason: case insensitive filesystem */
public final class C0187d0 extends h0 {

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1969f = AtomicIntegerFieldUpdater.newUpdater(C0187d0.class, "_invoked");
    private volatile int _invoked;

    /* renamed from: e  reason: collision with root package name */
    public final l f1970e;

    public C0187d0(l lVar) {
        this.f1970e = lVar;
    }

    public final /* bridge */ /* synthetic */ Object g(Object obj) {
        invoke((Throwable) obj);
        return m.f942c;
    }

    public void invoke(Throwable th) {
        if (f1969f.compareAndSet(this, 0, 1)) {
            this.f1970e.g(th);
        }
    }
}
