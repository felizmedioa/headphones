package L0;

import H0.C0102e;
import T0.q;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.c;
import java.security.MessageDigest;
import x0.o;
import z0.C0831I;

public class g implements o {

    /* renamed from: b  reason: collision with root package name */
    public final o f1269b;

    public g(o oVar) {
        q.b(oVar, "Argument must not be null");
        this.f1269b = oVar;
    }

    public final C0831I a(Context context, C0831I i2, int i3, int i4) {
        d dVar = (d) i2.get();
        C0102e eVar = new C0102e(((k) dVar.f1259a.f1258b).f1287m, c.a(context).f4149b);
        o oVar = this.f1269b;
        C0831I a3 = oVar.a(context, eVar, i3, i4);
        if (!eVar.equals(a3)) {
            eVar.recycle();
        }
        dVar.setFrameTransformation(oVar, (Bitmap) a3.get());
        return i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f1269b.equals(((g) obj).f1269b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1269b.hashCode();
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f1269b.updateDiskCacheKey(messageDigest);
    }
}
