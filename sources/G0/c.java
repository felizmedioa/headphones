package G0;

import H0.C0111n;
import H0.C0114q;
import H0.C0119w;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import x0.C0784b;
import x0.C0792j;
import x0.k;
import x0.l;

public final class c implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a  reason: collision with root package name */
    public final C0119w f949a = C0119w.a();

    /* renamed from: b  reason: collision with root package name */
    public final int f950b;

    /* renamed from: c  reason: collision with root package name */
    public final int f951c;

    /* renamed from: d  reason: collision with root package name */
    public final C0784b f952d;

    /* renamed from: e  reason: collision with root package name */
    public final C0111n f953e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f954f;

    /* renamed from: g  reason: collision with root package name */
    public final l f955g;

    public c(int i2, int i3, k kVar) {
        boolean z2;
        this.f950b = i2;
        this.f951c = i3;
        this.f952d = (C0784b) kVar.b(C0114q.f1076f);
        this.f953e = (C0111n) kVar.b(C0111n.f1074f);
        C0792j jVar = C0114q.f1078i;
        if (kVar.b(jVar) == null || !((Boolean) kVar.b(jVar)).booleanValue()) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.f954f = z2;
        this.f955g = (l) kVar.b(C0114q.f1077g);
    }

    /* JADX WARNING: type inference failed for: r9v4, types: [java.lang.Object, G0.b] */
    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ColorSpace.Named named;
        if (this.f949a.c(this.f950b, this.f951c, this.f954f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f952d == C0784b.f7586b) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new Object());
        Size o2 = imageInfo.getSize();
        int i2 = this.f950b;
        if (i2 == Integer.MIN_VALUE) {
            i2 = o2.getWidth();
        }
        int i3 = this.f951c;
        if (i3 == Integer.MIN_VALUE) {
            i3 = o2.getHeight();
        }
        float b3 = this.f953e.b(o2.getWidth(), o2.getHeight(), i2, i3);
        int round = Math.round(((float) o2.getWidth()) * b3);
        int round2 = Math.round(((float) o2.getHeight()) * b3);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + o2.getWidth() + "x" + o2.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + b3);
        }
        imageDecoder.setTargetSize(round, round2);
        l lVar = this.f955g;
        if (lVar != null) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 28) {
                if (lVar != l.f7597a || imageInfo.getColorSpace() == null || !imageInfo.getColorSpace().isWideGamut()) {
                    named = ColorSpace.Named.SRGB;
                } else {
                    named = ColorSpace.Named.DISPLAY_P3;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(named));
            } else if (i4 >= 26) {
                ColorSpace.Named unused = ColorSpace.Named.SRGB;
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
