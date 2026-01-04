package z0;

import T0.d;
import T0.q;
import java.security.MessageDigest;
import x0.C0789g;
import x0.k;

/* renamed from: z0.A  reason: case insensitive filesystem */
public final class C0823A implements C0789g {

    /* renamed from: b  reason: collision with root package name */
    public final Object f7866b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7867c;

    /* renamed from: d  reason: collision with root package name */
    public final int f7868d;

    /* renamed from: e  reason: collision with root package name */
    public final Class f7869e;

    /* renamed from: f  reason: collision with root package name */
    public final Class f7870f;

    /* renamed from: g  reason: collision with root package name */
    public final C0789g f7871g;
    public final d h;

    /* renamed from: i  reason: collision with root package name */
    public final k f7872i;

    /* renamed from: j  reason: collision with root package name */
    public int f7873j;

    public C0823A(Object obj, C0789g gVar, int i2, int i3, d dVar, Class cls, Class cls2, k kVar) {
        q.b(obj, "Argument must not be null");
        this.f7866b = obj;
        q.b(gVar, "Signature must not be null");
        this.f7871g = gVar;
        this.f7867c = i2;
        this.f7868d = i3;
        q.b(dVar, "Argument must not be null");
        this.h = dVar;
        q.b(cls, "Resource class must not be null");
        this.f7869e = cls;
        q.b(cls2, "Transcode class must not be null");
        this.f7870f = cls2;
        q.b(kVar, "Argument must not be null");
        this.f7872i = kVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0823A)) {
            return false;
        }
        C0823A a3 = (C0823A) obj;
        if (!this.f7866b.equals(a3.f7866b) || !this.f7871g.equals(a3.f7871g) || this.f7868d != a3.f7868d || this.f7867c != a3.f7867c || !this.h.equals(a3.h) || !this.f7869e.equals(a3.f7869e) || !this.f7870f.equals(a3.f7870f) || !this.f7872i.equals(a3.f7872i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f7873j == 0) {
            int hashCode = this.f7866b.hashCode();
            this.f7873j = hashCode;
            int hashCode2 = ((((this.f7871g.hashCode() + (hashCode * 31)) * 31) + this.f7867c) * 31) + this.f7868d;
            this.f7873j = hashCode2;
            int hashCode3 = this.h.hashCode() + (hashCode2 * 31);
            this.f7873j = hashCode3;
            int hashCode4 = this.f7869e.hashCode() + (hashCode3 * 31);
            this.f7873j = hashCode4;
            int hashCode5 = this.f7870f.hashCode() + (hashCode4 * 31);
            this.f7873j = hashCode5;
            this.f7873j = this.f7872i.f7596b.hashCode() + (hashCode5 * 31);
        }
        return this.f7873j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f7866b + ", width=" + this.f7867c + ", height=" + this.f7868d + ", resourceClass=" + this.f7869e + ", transcodeClass=" + this.f7870f + ", signature=" + this.f7871g + ", hashCode=" + this.f7873j + ", transformations=" + this.h + ", options=" + this.f7872i + '}';
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
