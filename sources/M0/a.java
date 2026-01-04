package M0;

import I0.b;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import x0.k;
import z0.C0831I;

public class a implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap.CompressFormat f1300a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1301b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public final C0831I a(C0831I i2, k kVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) i2.get()).compress(this.f1300a, this.f1301b, byteArrayOutputStream);
        i2.recycle();
        return new b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i2) {
        this.f1300a = compressFormat;
        this.f1301b = i2;
    }
}
