package H0;

import A0.b;
import T0.q;
import Y1.H;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.o;
import java.util.List;

public final class y implements A {

    /* renamed from: a  reason: collision with root package name */
    public final o f1101a;

    /* renamed from: b  reason: collision with root package name */
    public final b f1102b;

    /* renamed from: c  reason: collision with root package name */
    public final List f1103c;

    public y(T0.o oVar, List list, b bVar) {
        q.b(bVar, "Argument must not be null");
        this.f1102b = bVar;
        q.b(list, "Argument must not be null");
        this.f1103c = list;
        this.f1101a = new o(oVar, bVar);
    }

    public final Bitmap a(BitmapFactory.Options options) {
        F f2 = this.f1101a.f4224a;
        f2.reset();
        return BitmapFactory.decodeStream(f2, (Rect) null, options);
    }

    public final ImageHeaderParser$ImageType b() {
        F f2 = this.f1101a.f4224a;
        f2.reset();
        return H.w(this.f1103c, f2, this.f1102b);
    }

    public final int c() {
        F f2 = this.f1101a.f4224a;
        f2.reset();
        return H.v(this.f1103c, f2, this.f1102b);
    }

    public void stopGrowingBuffers() {
        this.f1101a.fixMarkLimits();
    }
}
