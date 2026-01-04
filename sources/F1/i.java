package F1;

import Q1.l;
import java.io.Serializable;

public final class i implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f936a;

    public i(Throwable th) {
        l.checkNotNullParameter(th, "exception");
        this.f936a = th;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (l.a(this.f936a, ((i) obj).f936a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f936a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f936a + ')';
    }
}
