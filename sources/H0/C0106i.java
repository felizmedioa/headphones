package H0;

import A0.d;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;
import x0.C0789g;

/* renamed from: H0.i  reason: case insensitive filesystem */
public class C0106i extends C0103f {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f1065b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(C0789g.f7590a);

    public final Bitmap b(d dVar, Bitmap bitmap, int i2, int i3) {
        float f2;
        float f3;
        Bitmap.Config config;
        Paint paint = K.f1040a;
        if (bitmap.getWidth() == i2 && bitmap.getHeight() == i3) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f4 = 0.0f;
        if (bitmap.getWidth() * i3 > bitmap.getHeight() * i2) {
            f3 = ((float) i3) / ((float) bitmap.getHeight());
            f4 = (((float) i2) - (((float) bitmap.getWidth()) * f3)) * 0.5f;
            f2 = 0.0f;
        } else {
            f3 = ((float) i2) / ((float) bitmap.getWidth());
            f2 = (((float) i3) - (((float) bitmap.getHeight()) * f3)) * 0.5f;
        }
        matrix.setScale(f3, f3);
        matrix.postTranslate((float) ((int) (f4 + 0.5f)), (float) ((int) (f2 + 0.5f)));
        if (bitmap.getConfig() != null) {
            config = bitmap.getConfig();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap c3 = dVar.c(i2, i3, config);
        K.setAlpha(bitmap, c3);
        K.a(bitmap, c3, matrix);
        return c3;
    }

    public final boolean equals(Object obj) {
        return obj instanceof C0106i;
    }

    public final int hashCode() {
        return -599754482;
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f1065b);
    }
}
