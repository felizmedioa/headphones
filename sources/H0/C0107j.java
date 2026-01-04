package H0;

import A0.d;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;
import x0.C0789g;

/* renamed from: H0.j  reason: case insensitive filesystem */
public class C0107j extends C0103f {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f1066b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(C0789g.f7590a);

    public final Bitmap b(d dVar, Bitmap bitmap, int i2, int i3) {
        Paint paint = K.f1040a;
        if (bitmap.getWidth() > i2 || bitmap.getHeight() > i3) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return K.b(dVar, bitmap, i2, i3);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    public final boolean equals(Object obj) {
        return obj instanceof C0107j;
    }

    public final int hashCode() {
        return -670243078;
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f1066b);
    }
}
