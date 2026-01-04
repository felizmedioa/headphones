package H0;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;
import x0.k;
import x0.m;
import z0.C0831I;

/* renamed from: H0.h  reason: case insensitive filesystem */
public final class C0105h implements m {

    /* renamed from: a  reason: collision with root package name */
    public final C0101d f1064a = new C0101d();

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        return this.f1064a.c(ImageDecoder.createSource((ByteBuffer) obj), i2, i3, kVar);
    }

    public final /* bridge */ /* synthetic */ boolean b(Object obj, k kVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        return true;
    }
}
