package J0;

import A0.l;
import B0.g;
import T0.c;
import Y1.H;
import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import x0.k;
import x0.m;
import z0.C0831I;

public final class b implements m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1177a;

    /* renamed from: b  reason: collision with root package name */
    public final g f1178b;

    public /* synthetic */ b(g gVar, int i2) {
        this.f1177a = i2;
        this.f1178b = gVar;
    }

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        switch (this.f1177a) {
            case 0:
                return g.j(ImageDecoder.createSource((ByteBuffer) obj), i2, i3, kVar);
            default:
                return g.j(ImageDecoder.createSource(c.b((InputStream) obj)), i2, i3, kVar);
        }
    }

    public final boolean b(Object obj, k kVar) {
        switch (this.f1177a) {
            case 0:
                ImageHeaderParser$ImageType x2 = H.x((ArrayList) this.f1178b.f262b, (ByteBuffer) obj);
                if (x2 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && x2 == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                    return true;
                }
                return false;
            default:
                g gVar = this.f1178b;
                ImageHeaderParser$ImageType w2 = H.w((ArrayList) gVar.f262b, (InputStream) obj, (l) gVar.f263c);
                if (w2 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && w2 == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                    return true;
                }
                return false;
        }
    }
}
