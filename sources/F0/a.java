package F0;

import E0.C0081z;
import E0.H;
import E0.I;
import E0.J;
import E0.K;
import E0.L;
import E0.S;
import com.bumptech.glide.load.data.n;
import x0.C0792j;
import x0.k;

public class a implements K {

    /* renamed from: b  reason: collision with root package name */
    public static final C0792j f910b = C0792j.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* renamed from: a  reason: collision with root package name */
    public final I f911a;

    public a() {
        this((I) null);
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        C0081z zVar = (C0081z) obj;
        return true;
    }

    public final J b(Object obj, int i2, int i3, k kVar) {
        C0081z zVar = (C0081z) obj;
        I i4 = this.f911a;
        if (i4 != null) {
            H a3 = H.a(0, 0, zVar);
            Object a4 = i4.f822a.a(a3);
            a3.release();
            C0081z zVar2 = (C0081z) a4;
            if (zVar2 == null) {
                i4.put(zVar, 0, 0, zVar);
            } else {
                zVar = zVar2;
            }
        }
        return new J(zVar, new n(zVar, ((Integer) kVar.b(f910b)).intValue()));
    }

    public a(I i2) {
        this.f911a = i2;
    }

    /* renamed from: F0.a$a  reason: collision with other inner class name */
    public static class C0002a implements L {

        /* renamed from: a  reason: collision with root package name */
        public final I f912a = new I(500);

        public final K b(S s2) {
            return new a(this.f912a);
        }

        public void teardown() {
        }
    }
}
