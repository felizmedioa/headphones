package F1;

import Q1.l;
import java.io.Serializable;

public final class g implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Object f934a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f935b;

    public g(Object obj, Object obj2) {
        this.f934a = obj;
        this.f935b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (l.a(this.f934a, gVar.f934a) && l.a(this.f935b, gVar.f935b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3 = 0;
        Object obj = this.f934a;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        int i4 = i2 * 31;
        Object obj2 = this.f935b;
        if (obj2 != null) {
            i3 = obj2.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "(" + this.f934a + ", " + this.f935b + ')';
    }
}
