package F0;

import E0.J;
import E0.K;
import E0.L;
import E0.S;
import S0.d;
import Y1.H;
import android.content.Context;
import android.net.Uri;
import x0.k;
import y0.C0805a;
import y0.C0806b;

public class b implements K {

    /* renamed from: a  reason: collision with root package name */
    public final Context f913a;

    public b(Context context) {
        this.f913a = context.getApplicationContext();
    }

    public final boolean a(Object obj) {
        Uri uri = (Uri) obj;
        if (!H.B(uri) || uri.getPathSegments().contains("video")) {
            return false;
        }
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Uri uri = (Uri) obj;
        if (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || i2 > 512 || i3 > 384) {
            return null;
        }
        d dVar = new d(uri);
        Context context = this.f913a;
        return new J(dVar, C0806b.c(context, uri, new C0805a(context.getContentResolver(), 0)));
    }

    public static class a implements L {

        /* renamed from: a  reason: collision with root package name */
        public final Context f914a;

        public a(Context context) {
            this.f914a = context;
        }

        public final K b(S s2) {
            return new b(this.f914a);
        }

        public void teardown() {
        }
    }
}
