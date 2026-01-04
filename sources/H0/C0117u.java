package H0;

import A0.b;
import T0.a;
import T0.c;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import e0.C0404c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import x0.C0788f;

/* renamed from: H0.u  reason: case insensitive filesystem */
public final class C0117u implements C0788f {
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public final int b(InputStream inputStream, b bVar) {
        int e2 = new C0404c(inputStream).e();
        if (e2 == 0) {
            return -1;
        }
        return e2;
    }

    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public final int d(ByteBuffer byteBuffer, b bVar) {
        AtomicReference atomicReference = c.f1724a;
        return b(new a(byteBuffer), bVar);
    }
}
