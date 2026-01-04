package i;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import s.C0702e;
import s.C0710m;

/* renamed from: i.b  reason: case insensitive filesystem */
public final class C0472b extends o {

    /* renamed from: J  reason: collision with root package name */
    public C0702e f5484J;

    /* renamed from: K  reason: collision with root package name */
    public C0710m f5485K;

    public C0472b(C0472b bVar, C0477g gVar, Resources resources) {
        super(bVar, gVar, resources);
        if (bVar != null) {
            this.f5484J = bVar.f5484J;
            this.f5485K = bVar.f5485K;
            return;
        }
        this.f5484J = new C0702e();
        this.f5485K = new C0710m();
    }

    public final void e() {
        this.f5484J = this.f5484J.clone();
        this.f5485K = this.f5485K.clone();
    }

    public final int g(int i2, int i3, Drawable drawable, boolean z2) {
        long j2;
        int a3 = a(drawable);
        long j3 = (long) i2;
        long j4 = (long) i3;
        long j5 = (j3 << 32) | j4;
        if (z2) {
            j2 = 8589934592L;
        } else {
            j2 = 0;
        }
        long j6 = (long) a3;
        this.f5484J.append(j5, Long.valueOf(j6 | j2));
        if (z2) {
            this.f5484J.append(j3 | (j4 << 32), Long.valueOf(4294967296L | j6 | j2));
        }
        return a3;
    }

    public final Drawable newDrawable() {
        return new C0477g(this, (Resources) null);
    }

    public final Drawable newDrawable(Resources resources) {
        return new C0477g(this, resources);
    }
}
