package Y1;

import I1.j;
import Q1.g;
import Q1.l;

public final class D extends I1.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f1925c = new a((g) null);

    /* renamed from: b  reason: collision with root package name */
    public final String f1926b;

    public static final class a implements j {
        public a(g gVar) {
        }
    }

    public D(String str) {
        super(f1925c);
        this.f1926b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof D) && l.a(this.f1926b, ((D) obj).f1926b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1926b.hashCode();
    }

    public final String toString() {
        return "CoroutineName(" + this.f1926b + ')';
    }
}
