package H0;

import T0.c;
import android.graphics.ImageDecoder;
import java.io.InputStream;
import x0.k;
import x0.m;
import z0.C0831I;

public final class B implements m {

    /* renamed from: a  reason: collision with root package name */
    public final C0101d f1024a = new C0101d();

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        return this.f1024a.c(ImageDecoder.createSource(c.b((InputStream) obj)), i2, i3, kVar);
    }

    public final /* bridge */ /* synthetic */ boolean b(Object obj, k kVar) {
        InputStream inputStream = (InputStream) obj;
        return true;
    }
}
