package S0;

import T0.q;
import java.security.MessageDigest;
import x0.C0789g;

public final class d implements C0789g {

    /* renamed from: b  reason: collision with root package name */
    public final Object f1689b;

    public d(Object obj) {
        q.b(obj, "Argument must not be null");
        this.f1689b = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f1689b.equals(((d) obj).f1689b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1689b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f1689b + '}';
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f1689b.toString().getBytes(C0789g.f7590a));
    }
}
