package Q1;

import F1.b;
import I.c;
import V1.a;

public class i extends c implements h, a, b {

    /* renamed from: g  reason: collision with root package name */
    public final int f1505g;
    public final int h;

    public i(int i2) {
        this(i2, b.f1495a, (Class) null, (String) null, (String) null, 0);
    }

    public final a a() {
        s.f1510a.getClass();
        return this;
    }

    public final int c() {
        return this.f1505g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (!this.f1499d.equals(iVar.f1499d) || !this.f1500e.equals(iVar.f1500e) || this.h != iVar.h || this.f1505g != iVar.f1505g || !l.a(this.f1497b, iVar.f1497b) || !l.a(d(), iVar.d())) {
                return false;
            }
            return true;
        } else if (!(obj instanceof i)) {
            return false;
        } else {
            a aVar = this.f1496a;
            if (aVar == null) {
                a();
                this.f1496a = this;
                aVar = this;
            }
            return obj.equals(aVar);
        }
    }

    public final int hashCode() {
        int i2;
        if (d() == null) {
            i2 = 0;
        } else {
            i2 = d().hashCode() * 31;
        }
        return this.f1500e.hashCode() + ((this.f1499d.hashCode() + i2) * 31);
    }

    public final String toString() {
        a aVar = this.f1496a;
        if (aVar == null) {
            a();
            this.f1496a = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f1499d;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return c.l("function ", str, " (Kotlin reflection is not available)");
    }

    public i(int i2, Object obj) {
        this(i2, obj, (Class) null, (String) null, (String) null, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f1505g = i2;
        this.h = i3 >> 1;
    }
}
