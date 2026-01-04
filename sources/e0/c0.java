package E0;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import x0.k;

public class c0 implements K {

    /* renamed from: b  reason: collision with root package name */
    public static final Set f867b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"http", "https"})));

    /* renamed from: a  reason: collision with root package name */
    public final K f868a;

    public c0(K k2) {
        this.f868a = k2;
    }

    public final boolean a(Object obj) {
        return f867b.contains(((Uri) obj).getScheme());
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        return this.f868a.b(new C0081z(((Uri) obj).toString()), i2, i3, kVar);
    }

    public static class a implements L {
        public final K b(S s2) {
            return new c0(s2.c(C0081z.class, InputStream.class));
        }

        public void teardown() {
        }
    }
}
