package S0;

import T0.s;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import x0.C0789g;

public final class a implements C0789g {

    /* renamed from: b  reason: collision with root package name */
    public final int f1685b;

    /* renamed from: c  reason: collision with root package name */
    public final C0789g f1686c;

    public a(int i2, C0789g gVar) {
        this.f1685b = i2;
        this.f1686c = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r4 = (S0.a) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof S0.a
            r1 = 0
            if (r0 == 0) goto L_0x0019
            S0.a r4 = (S0.a) r4
            int r0 = r4.f1685b
            int r2 = r3.f1685b
            if (r2 != r0) goto L_0x0019
            x0.g r0 = r3.f1686c
            x0.g r4 = r4.f1686c
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0019
            r4 = 1
            return r4
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return s.g(this.f1685b, this.f1686c);
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f1686c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f1685b).array());
    }
}
