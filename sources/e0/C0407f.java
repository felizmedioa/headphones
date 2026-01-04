package e0;

/* renamed from: e0.f  reason: case insensitive filesystem */
public final class C0407f {

    /* renamed from: a  reason: collision with root package name */
    public final long f5125a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5126b;

    public C0407f(double d3) {
        this((long) (d3 * 10000.0d), 10000);
    }

    public final String toString() {
        return this.f5125a + "/" + this.f5126b;
    }

    public C0407f(long j2, long j3) {
        if (j3 == 0) {
            this.f5125a = 0;
            this.f5126b = 1;
            return;
        }
        this.f5125a = j2;
        this.f5126b = j3;
    }
}
