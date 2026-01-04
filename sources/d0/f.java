package D0;

import T0.q;
import android.graphics.Bitmap;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final int f787a;

    /* renamed from: b  reason: collision with root package name */
    public final int f788b;

    /* renamed from: c  reason: collision with root package name */
    public final Bitmap.Config f789c;

    /* renamed from: d  reason: collision with root package name */
    public final int f790d;

    static {
        Bitmap.Config config = Bitmap.Config.RGB_565;
    }

    public f(int i2, int i3, Bitmap.Config config, int i4) {
        q.b(config, "Config must not be null");
        this.f789c = config;
        this.f787a = i2;
        this.f788b = i3;
        this.f790d = i4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = (D0.f) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof D0.f
            if (r0 == 0) goto L_0x0020
            D0.f r3 = (D0.f) r3
            int r0 = r3.f788b
            int r1 = r2.f788b
            if (r1 != r0) goto L_0x0020
            int r0 = r2.f787a
            int r1 = r3.f787a
            if (r0 != r1) goto L_0x0020
            int r0 = r2.f790d
            int r1 = r3.f790d
            if (r0 != r1) goto L_0x0020
            android.graphics.Bitmap$Config r0 = r2.f789c
            android.graphics.Bitmap$Config r3 = r3.f789c
            if (r0 != r3) goto L_0x0020
            r3 = 1
            return r3
        L_0x0020:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return ((this.f789c.hashCode() + (((this.f787a * 31) + this.f788b) * 31)) * 31) + this.f790d;
    }

    public final String toString() {
        return "PreFillSize{width=" + this.f787a + ", height=" + this.f788b + ", config=" + this.f789c + ", weight=" + this.f790d + '}';
    }
}
