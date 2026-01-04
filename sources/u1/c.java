package U1;

import Q1.g;

public final class c extends a {

    public static final class a {
        public a(g gVar) {
        }
    }

    static {
        new a((g) null);
        new c(1, 0);
    }

    public c(int i2, int i3) {
        super(i2, i3, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        if (this.f1757a == cVar.f1757a && this.f1758b == cVar.f1758b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f1757a * 31) + this.f1758b;
    }

    public final boolean isEmpty() {
        if (this.f1757a > this.f1758b) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.f1757a + ".." + this.f1758b;
    }

    public static /* synthetic */ void getEndExclusive$annotations() {
    }
}
