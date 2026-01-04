package E0;

import S0.d;
import java.io.File;
import x0.k;

/* renamed from: E0.u  reason: case insensitive filesystem */
public class C0076u implements K {

    /* renamed from: a  reason: collision with root package name */
    public final C0079x f889a;

    /* renamed from: E0.u$b */
    public static class b extends a {
        /* JADX WARNING: type inference failed for: r0v0, types: [E0.x, java.lang.Object] */
        public b() {
            super(new Object());
        }
    }

    /* renamed from: E0.u$c */
    public static class c extends a {
        /* JADX WARNING: type inference failed for: r0v0, types: [E0.x, java.lang.Object] */
        public c() {
            super(new Object());
        }
    }

    public C0076u(C0079x xVar) {
        this.f889a = xVar;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        File file = (File) obj;
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        File file = (File) obj;
        return new J(new d(file), new C0078w(file, this.f889a));
    }

    /* renamed from: E0.u$a */
    public static class a implements L {

        /* renamed from: a  reason: collision with root package name */
        public final C0079x f890a;

        public a(C0079x xVar) {
            this.f890a = xVar;
        }

        public final K b(S s2) {
            return new C0076u(this.f890a);
        }

        public final void teardown() {
        }
    }
}
