package H0;

import A0.b;
import T0.a;
import T0.c;
import Y1.H;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.util.List;
import x0.C0788f;

/* renamed from: H0.x  reason: case insensitive filesystem */
public final class C0120x implements A {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f1098a;

    /* renamed from: b  reason: collision with root package name */
    public final List f1099b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1100c;

    public C0120x(ByteBuffer byteBuffer, List list, b bVar) {
        this.f1098a = byteBuffer;
        this.f1099b = list;
        this.f1100c = bVar;
    }

    public final Bitmap a(BitmapFactory.Options options) {
        return BitmapFactory.decodeStream(new a(c.c(this.f1098a)), (Rect) null, options);
    }

    public final ImageHeaderParser$ImageType b() {
        return H.x(this.f1099b, c.c(this.f1098a));
    }

    public final int c() {
        ByteBuffer c3 = c.c(this.f1098a);
        b bVar = this.f1100c;
        if (c3 != null) {
            List list = this.f1099b;
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                try {
                    int d3 = ((C0788f) list.get(i2)).d(c3, bVar);
                    if (d3 != -1) {
                        return d3;
                    }
                    i2++;
                } finally {
                    ByteBuffer byteBuffer = (ByteBuffer) c3.position(0);
                }
            }
        }
        return -1;
    }

    public void stopGrowingBuffers() {
    }
}
