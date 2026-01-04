package F0;

import E0.C0081z;
import E0.J;
import E0.K;
import E0.L;
import E0.S;
import java.io.InputStream;
import java.net.URL;
import x0.k;

public class j implements K {

    /* renamed from: a  reason: collision with root package name */
    public final K f933a;

    public j(K k2) {
        this.f933a = k2;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        URL url = (URL) obj;
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        return this.f933a.b(new C0081z((URL) obj), i2, i3, kVar);
    }

    public static class a implements L {
        public final K b(S s2) {
            return new j(s2.c(C0081z.class, InputStream.class));
        }

        public void teardown() {
        }
    }
}
