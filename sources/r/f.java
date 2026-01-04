package R;

import Q1.l;

public class f extends e {

    /* renamed from: c  reason: collision with root package name */
    public final Object f1520c = new Object();

    public f(int i2) {
        super(i2);
    }

    public final boolean a(Object obj) {
        boolean a3;
        l.checkNotNullParameter(obj, "instance");
        synchronized (this.f1520c) {
            a3 = super.a(obj);
        }
        return a3;
    }

    public final Object e() {
        Object e2;
        synchronized (this.f1520c) {
            e2 = super.e();
        }
        return e2;
    }
}
