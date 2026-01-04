package z0;

import java.security.MessageDigest;
import x0.C0789g;

/* renamed from: z0.g  reason: case insensitive filesystem */
public final class C0839g implements C0789g {

    /* renamed from: b  reason: collision with root package name */
    public final C0789g f7942b;

    /* renamed from: c  reason: collision with root package name */
    public final C0789g f7943c;

    public C0839g(C0789g gVar, C0789g gVar2) {
        this.f7942b = gVar;
        this.f7943c = gVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0839g) {
            C0839g gVar = (C0839g) obj;
            if (!this.f7942b.equals(gVar.f7942b) || !this.f7943c.equals(gVar.f7943c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7943c.hashCode() + (this.f7942b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f7942b + ", signature=" + this.f7943c + '}';
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f7942b.updateDiskCacheKey(messageDigest);
        this.f7943c.updateDiskCacheKey(messageDigest);
    }
}
