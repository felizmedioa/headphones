package E0;

import S0.d;
import Y1.H;
import android.content.Context;
import android.net.Uri;
import x0.k;

public final class E implements K {

    /* renamed from: a  reason: collision with root package name */
    public final Context f813a;

    public E(Context context) {
        this.f813a = context;
    }

    public final boolean a(Object obj) {
        return H.B((Uri) obj);
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        Uri uri = (Uri) obj;
        return new J(new d(uri), new F(this.f813a, uri));
    }

    public static final class a implements L {

        /* renamed from: a  reason: collision with root package name */
        public final Context f814a;

        public a(Context context) {
            this.f814a = context;
        }

        public final K b(S s2) {
            return new E(this.f814a);
        }

        public void teardown() {
        }
    }
}
