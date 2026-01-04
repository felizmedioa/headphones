package x;

/* renamed from: x.d  reason: case insensitive filesystem */
public abstract class C0777d {
    /* JADX WARNING: type inference failed for: r3v3, types: [x.c, x.d] */
    public static C0777d a(int i2, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i2 = 2;
        }
        if (i2 == 0) {
            return new p(dArr, dArr2);
        }
        if (i2 != 2) {
            return new o(dArr, dArr2);
        }
        double d3 = dArr[0];
        double[] dArr3 = dArr2[0];
        ? dVar = new C0777d();
        dVar.f7480a = d3;
        dVar.f7481b = dArr3;
        return dVar;
    }

    public abstract double b(double d3);

    public abstract double c(double d3);

    public abstract double[] d();

    public abstract void getPos(double d3, double[] dArr);

    public abstract void getPos(double d3, float[] fArr);

    public abstract void getSlope(double d3, double[] dArr);
}
