package Y1;

import P1.l;

/* renamed from: Y1.s  reason: case insensitive filesystem */
public final class C0201s {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2013a;

    /* renamed from: b  reason: collision with root package name */
    public final l f2014b;

    public C0201s(Object obj, l lVar) {
        this.f2013a = obj;
        this.f2014b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0201s)) {
            return false;
        }
        C0201s sVar = (C0201s) obj;
        if (Q1.l.a(this.f2013a, sVar.f2013a) && Q1.l.a(this.f2014b, sVar.f2014b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        Object obj = this.f2013a;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        return this.f2014b.hashCode() + (i2 * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f2013a + ", onCancellation=" + this.f2014b + ')';
    }
}
