package H0;

import A0.e;
import G0.a;
import G0.c;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import x0.k;
import x0.m;
import z0.C0831I;

/* renamed from: H0.d  reason: case insensitive filesystem */
public final class C0101d implements m {

    /* renamed from: a  reason: collision with root package name */
    public final e f1060a = new e();

    public final /* bridge */ /* synthetic */ C0831I a(Object obj, int i2, int i3, k kVar) {
        return c(a.f(obj), i2, i3, kVar);
    }

    public final /* bridge */ /* synthetic */ boolean b(Object obj, k kVar) {
        a.w(obj);
        return true;
    }

    public final C0102e c(ImageDecoder.Source source, int i2, int i3, k kVar) {
        Bitmap d3 = ImageDecoder.decodeBitmap(source, new c(i2, i3, kVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + d3.getWidth() + "x" + d3.getHeight() + "] for [" + i2 + "x" + i3 + "]");
        }
        return new C0102e(d3, this.f1060a);
    }
}
