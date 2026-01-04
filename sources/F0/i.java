package F0;

import E0.J;
import E0.K;
import S0.d;
import Y1.H;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import x0.k;

public final class i implements K {

    /* renamed from: a  reason: collision with root package name */
    public final Context f929a;

    /* renamed from: b  reason: collision with root package name */
    public final K f930b;

    /* renamed from: c  reason: collision with root package name */
    public final K f931c;

    /* renamed from: d  reason: collision with root package name */
    public final Class f932d;

    public i(Context context, K k2, K k3, Class cls) {
        this.f929a = context.getApplicationContext();
        this.f930b = k2;
        this.f931c = k3;
        this.f932d = cls;
    }

    public final boolean a(Object obj) {
        Uri uri = (Uri) obj;
        if (Build.VERSION.SDK_INT < 29 || !H.B(uri)) {
            return false;
        }
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Uri uri = (Uri) obj;
        return new J(new d(uri), new h(this.f929a, this.f930b, this.f931c, uri, i2, i3, kVar, this.f932d));
    }
}
