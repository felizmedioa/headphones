package H0;

import A0.d;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import x0.C0789g;

/* renamed from: H0.v  reason: case insensitive filesystem */
public class C0118v extends C0103f {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f1090b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(C0789g.f7590a);

    public final Bitmap b(d dVar, Bitmap bitmap, int i2, int i3) {
        return K.b(dVar, bitmap, i2, i3);
    }

    public final boolean equals(Object obj) {
        return obj instanceof C0118v;
    }

    public final int hashCode() {
        return 1572326941;
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f1090b);
    }
}
