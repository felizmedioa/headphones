package F0;

import E0.J;
import E0.K;
import E0.L;
import E0.S;
import H0.X;
import S0.d;
import Y1.H;
import android.content.Context;
import android.net.Uri;
import x0.k;
import y0.C0805a;
import y0.C0806b;

public class c implements K {

    /* renamed from: a  reason: collision with root package name */
    public final Context f915a;

    public c(Context context) {
        this.f915a = context.getApplicationContext();
    }

    public final boolean a(Object obj) {
        Uri uri = (Uri) obj;
        if (!H.B(uri) || !uri.getPathSegments().contains("video")) {
            return false;
        }
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Long l2;
        Uri uri = (Uri) obj;
        if (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || i2 > 512 || i3 > 384 || (l2 = (Long) kVar.b(X.f1046d)) == null || l2.longValue() != -1) {
            return null;
        }
        d dVar = new d(uri);
        Context context = this.f915a;
        return new J(dVar, C0806b.c(context, uri, new C0805a(context.getContentResolver(), 1)));
    }

    public static class a implements L {

        /* renamed from: a  reason: collision with root package name */
        public final Context f916a;

        public a(Context context) {
            this.f916a = context;
        }

        public final K b(S s2) {
            return new c(this.f916a);
        }

        public void teardown() {
        }
    }
}
