package I0;

import T0.q;
import z0.C0831I;

public class b implements C0831I {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f1116a;

    public b(byte[] bArr) {
        q.b(bArr, "Argument must not be null");
        this.f1116a = bArr;
    }

    public final int b() {
        return this.f1116a.length;
    }

    public final Class c() {
        return byte[].class;
    }

    public final Object get() {
        return this.f1116a;
    }

    public void recycle() {
    }
}
