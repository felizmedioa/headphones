package E0;

import S0.d;
import x0.k;

/* renamed from: E0.n  reason: case insensitive filesystem */
public final class C0070n implements K {

    /* renamed from: a  reason: collision with root package name */
    public final C0067k f876a;

    public C0070n(C0067k kVar) {
        this.f876a = kVar;
    }

    public final boolean a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        return new J(new d(obj), new C0068l(obj.toString(), this.f876a));
    }

    /* renamed from: E0.n$a */
    public static final class a implements L {

        /* renamed from: a  reason: collision with root package name */
        public final C0069m f877a = new Object();

        public final K b(S s2) {
            return new C0070n(this.f877a);
        }

        public void teardown() {
        }
    }
}
