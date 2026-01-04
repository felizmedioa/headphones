package Q1;

import I.c;
import V1.a;
import V1.d;

public abstract class q extends c implements d {

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1508g;

    public q() {
        this.f1508g = false;
    }

    public final a e() {
        if (this.f1508g) {
            return this;
        }
        a aVar = this.f1496a;
        if (aVar != null) {
            return aVar;
        }
        a a3 = a();
        this.f1496a = a3;
        return a3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (!d().equals(qVar.d()) || !this.f1499d.equals(qVar.f1499d) || !this.f1500e.equals(qVar.f1500e) || !l.a(this.f1497b, qVar.f1497b)) {
                return false;
            }
            return true;
        } else if (obj instanceof d) {
            return obj.equals(e());
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int hashCode = this.f1499d.hashCode();
        return this.f1500e.hashCode() + ((hashCode + (d().hashCode() * 31)) * 31);
    }

    public final String toString() {
        a e2 = e();
        if (e2 != this) {
            return e2.toString();
        }
        return c.m(new StringBuilder("property "), this.f1499d, " (Kotlin reflection is not available)");
    }

    public q(Object obj) {
        super(obj);
        this.f1508g = false;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        boolean z2 = false;
        this.f1508g = (i2 & 2) == 2 ? true : z2;
    }
}
