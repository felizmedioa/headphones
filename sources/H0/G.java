package H0;

import A0.d;
import J0.c;
import J0.e;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import x0.k;
import x0.m;
import z0.C0831I;

public class G implements m {

    /* renamed from: a  reason: collision with root package name */
    public final e f1034a;

    /* renamed from: b  reason: collision with root package name */
    public final d f1035b;

    public G(e eVar, d dVar) {
        this.f1034a = eVar;
        this.f1035b = dVar;
    }

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        C0831I c3 = this.f1034a.c((Uri) obj, kVar);
        if (c3 == null) {
            return null;
        }
        return C0115s.a(this.f1035b, (Drawable) ((c) c3).get(), i2, i3);
    }

    public final boolean b(Object obj, k kVar) {
        return "android.resource".equals(((Uri) obj).getScheme());
    }
}
