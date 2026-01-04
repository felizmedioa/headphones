package E0;

import S0.d;
import java.io.File;
import x0.k;

/* renamed from: E0.j  reason: case insensitive filesystem */
public class C0066j implements K {
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        File file = (File) obj;
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        File file = (File) obj;
        return new J(new d(file), new C0065i(file));
    }

    /* renamed from: E0.j$a */
    public static class a implements L {
        public final K b(S s2) {
            return new C0066j();
        }

        public void teardown() {
        }
    }
}
