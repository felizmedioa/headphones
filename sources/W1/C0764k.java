package w1;

/* renamed from: w1.k  reason: case insensitive filesystem */
public class C0764k extends C0757d {

    /* renamed from: a  reason: collision with root package name */
    public final float f7362a;

    public C0764k() {
        this.f7362a = -1.0f;
    }

    public void getCornerPath(q qVar, float f2, float f3, float f4) {
        qVar.reset(0.0f, f4 * f3, 180.0f, 180.0f - f2);
        float f5 = f4 * 2.0f * f3;
        qVar.addArc(0.0f, 0.0f, f5, f5, 180.0f, f2);
    }

    @Deprecated
    public C0764k(float f2) {
        this.f7362a = f2;
    }
}
