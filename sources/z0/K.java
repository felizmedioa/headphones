package z0;

import A0.b;
import A0.j;
import A0.l;
import A0.r;
import T0.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import x0.C0789g;
import x0.k;
import x0.o;

public final class K implements C0789g {

    /* renamed from: j  reason: collision with root package name */
    public static final n f7906j = new n(50);

    /* renamed from: b  reason: collision with root package name */
    public final b f7907b;

    /* renamed from: c  reason: collision with root package name */
    public final C0789g f7908c;

    /* renamed from: d  reason: collision with root package name */
    public final C0789g f7909d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7910e;

    /* renamed from: f  reason: collision with root package name */
    public final int f7911f;

    /* renamed from: g  reason: collision with root package name */
    public final Class f7912g;
    public final k h;

    /* renamed from: i  reason: collision with root package name */
    public final o f7913i;

    public K(b bVar, C0789g gVar, C0789g gVar2, int i2, int i3, o oVar, Class cls, k kVar) {
        this.f7907b = bVar;
        this.f7908c = gVar;
        this.f7909d = gVar2;
        this.f7910e = i2;
        this.f7911f = i3;
        this.f7913i = oVar;
        this.f7912g = cls;
        this.h = kVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r4 = (z0.K) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof z0.K
            r1 = 0
            if (r0 == 0) goto L_0x0047
            z0.K r4 = (z0.K) r4
            int r0 = r4.f7911f
            int r2 = r3.f7911f
            if (r2 != r0) goto L_0x0047
            int r0 = r3.f7910e
            int r2 = r4.f7910e
            if (r0 != r2) goto L_0x0047
            x0.o r0 = r3.f7913i
            x0.o r2 = r4.f7913i
            boolean r0 = T0.s.a(r0, r2)
            if (r0 == 0) goto L_0x0047
            java.lang.Class r0 = r3.f7912g
            java.lang.Class r2 = r4.f7912g
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0047
            x0.g r0 = r3.f7908c
            x0.g r2 = r4.f7908c
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0047
            x0.g r0 = r3.f7909d
            x0.g r2 = r4.f7909d
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0047
            x0.k r0 = r3.h
            x0.k r4 = r4.h
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0047
            r4 = 1
            return r4
        L_0x0047:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.K.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = ((((this.f7909d.hashCode() + (this.f7908c.hashCode() * 31)) * 31) + this.f7910e) * 31) + this.f7911f;
        o oVar = this.f7913i;
        if (oVar != null) {
            hashCode = (hashCode * 31) + oVar.hashCode();
        }
        int hashCode2 = this.f7912g.hashCode();
        return this.h.f7596b.hashCode() + ((hashCode2 + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f7908c + ", signature=" + this.f7909d + ", width=" + this.f7910e + ", height=" + this.f7911f + ", decodedResourceClass=" + this.f7912g + ", transformation='" + this.f7913i + "', options=" + this.h + '}';
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        Object e2;
        Class<byte[]> cls = byte[].class;
        l lVar = (l) this.f7907b;
        synchronized (lVar) {
            A0.k kVar = lVar.f73b;
            r rVar = (r) kVar.f62a.poll();
            if (rVar == null) {
                rVar = kVar.a();
            }
            j jVar = (j) rVar;
            jVar.f70b = 8;
            jVar.f71c = cls;
            e2 = lVar.e(jVar, cls);
        }
        byte[] bArr = (byte[]) e2;
        ByteBuffer.wrap(bArr).putInt(this.f7910e).putInt(this.f7911f).array();
        this.f7909d.updateDiskCacheKey(messageDigest);
        this.f7908c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        o oVar = this.f7913i;
        if (oVar != null) {
            oVar.updateDiskCacheKey(messageDigest);
        }
        this.h.updateDiskCacheKey(messageDigest);
        n nVar = f7906j;
        Class cls2 = this.f7912g;
        byte[] bArr2 = (byte[]) nVar.a(cls2);
        if (bArr2 == null) {
            bArr2 = cls2.getName().getBytes(C0789g.f7590a);
            nVar.e(cls2, bArr2);
        }
        messageDigest.update(bArr2);
        this.f7907b.put(bArr);
    }
}
