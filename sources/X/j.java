package x;

import java.lang.reflect.Array;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public q f7491a;

    /* renamed from: b  reason: collision with root package name */
    public float[] f7492b;

    /* renamed from: c  reason: collision with root package name */
    public double[] f7493c;

    /* renamed from: d  reason: collision with root package name */
    public float[] f7494d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f7495e;

    /* renamed from: f  reason: collision with root package name */
    public float[] f7496f;

    /* renamed from: g  reason: collision with root package name */
    public C0777d f7497g;
    public double[] h;

    /* renamed from: i  reason: collision with root package name */
    public double[] f7498i;

    public void setPoint(int i2, int i3, float f2, float f3, float f4, float f5) {
        this.f7493c[i2] = ((double) i3) / 100.0d;
        this.f7494d[i2] = f2;
        this.f7495e[i2] = f3;
        this.f7496f[i2] = f4;
        this.f7492b[i2] = f5;
    }

    public void setup(float f2) {
        double[] dArr = this.f7493c;
        int length = dArr.length;
        int[] iArr = new int[2];
        iArr[1] = 3;
        iArr[0] = length;
        double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
        float[] fArr = this.f7492b;
        this.h = new double[(fArr.length + 2)];
        this.f7498i = new double[(fArr.length + 2)];
        double d3 = dArr[0];
        float[] fArr2 = this.f7494d;
        q qVar = this.f7491a;
        if (d3 > 0.0d) {
            qVar.addPoint(0.0d, fArr2[0]);
        }
        int length2 = dArr.length - 1;
        if (dArr[length2] < 1.0d) {
            qVar.addPoint(1.0d, fArr2[length2]);
        }
        for (int i2 = 0; i2 < dArr2.length; i2++) {
            double[] dArr3 = dArr2[i2];
            dArr3[0] = (double) this.f7495e[i2];
            dArr3[1] = (double) this.f7496f[i2];
            dArr3[2] = (double) fArr[i2];
            qVar.addPoint(dArr[i2], fArr2[i2]);
        }
        qVar.normalize();
        if (dArr.length > 1) {
            this.f7497g = C0777d.a(0, dArr, dArr2);
        } else {
            this.f7497g = null;
        }
    }
}
