package E0;

import T0.n;

public class I {

    /* renamed from: a  reason: collision with root package name */
    public final G f822a;

    public I() {
        this(250);
    }

    public void clear() {
        this.f822a.clearMemory();
    }

    public void put(Object obj, int i2, int i3, Object obj2) {
        this.f822a.e(H.a(i2, i3, obj), obj2);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [E0.G, T0.n] */
    public I(long j2) {
        this.f822a = new n(j2);
    }
}
