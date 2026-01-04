package x0;

import T0.d;
import java.security.MessageDigest;

public final class k implements C0789g {

    /* renamed from: b  reason: collision with root package name */
    public final d f7596b = new d();

    public final Object b(C0792j jVar) {
        d dVar = this.f7596b;
        if (dVar.containsKey(jVar)) {
            return dVar.getOrDefault(jVar, (Object) null);
        }
        return jVar.f7592a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f7596b.equals(((k) obj).f7596b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7596b.hashCode();
    }

    public void putAll(k kVar) {
        this.f7596b.putAll(kVar.f7596b);
    }

    public final String toString() {
        return "Options{values=" + this.f7596b + '}';
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        int i2 = 0;
        while (true) {
            d dVar = this.f7596b;
            if (i2 < dVar.f6861c) {
                ((C0792j) dVar.g(i2)).update(dVar.j(i2), messageDigest);
                i2++;
            } else {
                return;
            }
        }
    }
}
