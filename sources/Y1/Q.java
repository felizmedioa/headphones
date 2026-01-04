package Y1;

import F1.m;

public final class Q extends C0190g {

    /* renamed from: a  reason: collision with root package name */
    public final P f1948a;

    public Q(P p2) {
        this.f1948a = p2;
    }

    public final /* bridge */ /* synthetic */ Object g(Object obj) {
        invoke((Throwable) obj);
        return m.f942c;
    }

    public void invoke(Throwable th) {
        this.f1948a.dispose();
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f1948a + ']';
    }
}
