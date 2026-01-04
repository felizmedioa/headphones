package K1;

import I1.e;
import Q1.h;
import Q1.l;
import Q1.s;
import Q1.t;

public abstract class j extends i implements h {

    /* renamed from: b  reason: collision with root package name */
    public final int f1231b;

    public j(int i2, e eVar) {
        super(eVar);
        this.f1231b = i2;
    }

    public final int c() {
        return this.f1231b;
    }

    public final String toString() {
        if (this.f1222a != null) {
            return super.toString();
        }
        s.f1510a.getClass();
        String a3 = t.a(this);
        l.checkNotNullExpressionValue(a3, "renderLambdaToString(this)");
        return a3;
    }

    public j(int i2) {
        this(i2, (e) null);
    }
}
