package H0;

import A0.d;
import T0.s;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.c;
import java.security.MessageDigest;
import x0.o;
import z0.C0831I;

/* renamed from: H0.f  reason: case insensitive filesystem */
public abstract class C0103f implements o {
    public final C0831I a(Context context, C0831I i2, int i3, int i4) {
        if (s.h(i3, i4)) {
            d dVar = c.a(context).f4149b;
            Bitmap bitmap = (Bitmap) i2.get();
            if (i3 == Integer.MIN_VALUE) {
                i3 = bitmap.getWidth();
            }
            if (i4 == Integer.MIN_VALUE) {
                i4 = bitmap.getHeight();
            }
            Bitmap b3 = b(dVar, bitmap, i3, i4);
            if (bitmap.equals(b3)) {
                return i2;
            }
            return C0102e.a(b3, dVar);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i3 + " or height: " + i4 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    public abstract Bitmap b(d dVar, Bitmap bitmap, int i2, int i3);

    public abstract /* synthetic */ void updateDiskCacheKey(MessageDigest messageDigest);
}
