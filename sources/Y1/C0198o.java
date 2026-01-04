package Y1;

import F1.m;
import java.util.concurrent.CancellationException;

/* renamed from: Y1.o  reason: case insensitive filesystem */
public final class C0198o extends h0 implements C0197n {

    /* renamed from: e  reason: collision with root package name */
    public final C0199p f1993e;

    public C0198o(C0199p pVar) {
        this.f1993e = pVar;
    }

    public final boolean d(Throwable th) {
        m0 n2 = n();
        n2.getClass();
        if (!(th instanceof CancellationException) && !n2.l(th)) {
            return false;
        }
        return true;
    }

    public final /* bridge */ /* synthetic */ Object g(Object obj) {
        invoke((Throwable) obj);
        return m.f942c;
    }

    public void invoke(Throwable th) {
        this.f1993e.parentCancelled(n());
    }
}
