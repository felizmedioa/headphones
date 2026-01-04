package H0;

import A0.d;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.c;
import java.security.MessageDigest;
import x0.o;
import z0.C0831I;

/* renamed from: H0.t  reason: case insensitive filesystem */
public class C0116t implements o {

    /* renamed from: b  reason: collision with root package name */
    public final o f1088b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1089c;

    public C0116t(o oVar, boolean z2) {
        this.f1088b = oVar;
        this.f1089c = z2;
    }

    public final C0831I a(Context context, C0831I i2, int i3, int i4) {
        d dVar = c.a(context).f4149b;
        Drawable drawable = (Drawable) i2.get();
        C0102e a3 = C0115s.a(dVar, drawable, i3, i4);
        if (a3 != null) {
            C0831I a4 = this.f1088b.a(context, a3, i3, i4);
            if (!a4.equals(a3)) {
                return new C(context.getResources(), a4);
            }
            a4.recycle();
            return i2;
        } else if (!this.f1089c) {
            return i2;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0116t) {
            return this.f1088b.equals(((C0116t) obj).f1088b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1088b.hashCode();
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f1088b.updateDiskCacheKey(messageDigest);
    }
}
