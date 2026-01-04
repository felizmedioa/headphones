package x;

/* renamed from: x.c  reason: case insensitive filesystem */
public final class C0776c extends C0777d {

    /* renamed from: a  reason: collision with root package name */
    public double f7480a;

    /* renamed from: b  reason: collision with root package name */
    public double[] f7481b;

    public final double b(double d3) {
        return this.f7481b[0];
    }

    public final double c(double d3) {
        return 0.0d;
    }

    public final double[] d() {
        return new double[]{this.f7480a};
    }

    public void getPos(double d3, double[] dArr) {
        double[] dArr2 = this.f7481b;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    public void getSlope(double d3, double[] dArr) {
        for (int i2 = 0; i2 < this.f7481b.length; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    public void getPos(double d3, float[] fArr) {
        int i2 = 0;
        while (true) {
            double[] dArr = this.f7481b;
            if (i2 < dArr.length) {
                fArr[i2] = (float) dArr[i2];
                i2++;
            } else {
                return;
            }
        }
    }
}
