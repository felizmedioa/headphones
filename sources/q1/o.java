package Q1;

import O1.b;
import P1.a;
import V1.d;

public abstract class o extends q implements d, a {
    public o() {
    }

    public final V1.a a() {
        s.f1510a.getClass();
        return this;
    }

    public final Object b() {
        return h();
    }

    public abstract Object h();

    public final void i() {
        if (!this.f1508g) {
            V1.a e2 = e();
            if (e2 != this) {
                ((o) ((d) e2)).i();
                return;
            }
            throw new b();
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
    }

    public o(Object obj) {
        super(obj);
    }

    public o(Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, i2);
    }
}
