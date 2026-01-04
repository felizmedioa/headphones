package w1;

/* renamed from: w1.e  reason: case insensitive filesystem */
public class C0758e extends C0757d {

    /* renamed from: a  reason: collision with root package name */
    public final float f7316a;

    public C0758e() {
        this.f7316a = -1.0f;
    }

    public void getCornerPath(q qVar, float f2, float f3, float f4) {
        qVar.reset(0.0f, f4 * f3, 180.0f, 180.0f - f2);
        double d3 = (double) f4;
        double d4 = (double) f3;
        qVar.lineTo((float) (Math.sin(Math.toRadians((double) f2)) * d3 * d4), (float) (Math.sin(Math.toRadians((double) (90.0f - f2))) * d3 * d4));
    }

    @Deprecated
    public C0758e(float f2) {
        this.f7316a = f2;
    }
}
