package R;

import java.util.Objects;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1516a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1517b;

    public c(Object obj, Object obj2) {
        this.f1516a = obj;
        this.f1517b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!Objects.equals(cVar.f1516a, this.f1516a) || !Objects.equals(cVar.f1517b, this.f1517b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i2;
        int i3 = 0;
        Object obj = this.f1516a;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        Object obj2 = this.f1517b;
        if (obj2 != null) {
            i3 = obj2.hashCode();
        }
        return i3 ^ i2;
    }

    public final String toString() {
        return "Pair{" + this.f1516a + " " + this.f1517b + "}";
    }
}
