package M0;

import A0.d;
import H0.C0102e;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import x0.k;
import z0.C0831I;

public final class c implements e {

    /* renamed from: a  reason: collision with root package name */
    public final d f1303a;

    /* renamed from: b  reason: collision with root package name */
    public final e f1304b;

    /* renamed from: c  reason: collision with root package name */
    public final e f1305c;

    public c(d dVar, e eVar, e eVar2) {
        this.f1303a = dVar;
        this.f1304b = eVar;
        this.f1305c = eVar2;
    }

    public final C0831I a(C0831I i2, k kVar) {
        Drawable drawable = (Drawable) i2.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f1304b.a(C0102e.a(((BitmapDrawable) drawable).getBitmap(), this.f1303a), kVar);
        } else if (drawable instanceof L0.d) {
            return this.f1305c.a(i2, kVar);
        } else {
            return null;
        }
    }
}
