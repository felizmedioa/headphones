package x;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import v.c;

public abstract class z {

    /* renamed from: a  reason: collision with root package name */
    public C0777d f7567a;

    /* renamed from: b  reason: collision with root package name */
    public int f7568b = 0;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f7569c = new int[10];

    /* renamed from: d  reason: collision with root package name */
    public final float[][] f7570d;

    /* renamed from: e  reason: collision with root package name */
    public int f7571e;

    /* renamed from: f  reason: collision with root package name */
    public String f7572f;

    /* renamed from: g  reason: collision with root package name */
    public float[] f7573g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public long f7574i;

    /* renamed from: j  reason: collision with root package name */
    public float f7575j;

    public static class a extends z {

        /* renamed from: k  reason: collision with root package name */
        public final m f7576k;

        /* renamed from: l  reason: collision with root package name */
        public final n f7577l;

        /* renamed from: m  reason: collision with root package name */
        public float[] f7578m;

        /* JADX WARNING: type inference failed for: r0v0, types: [x.n, java.lang.Object] */
        public a(String str, m mVar) {
            ? obj = new Object();
            obj.f7514a = new int[101];
            obj.f7515b = new float[101][];
            obj.clear();
            this.f7577l = obj;
            String str2 = str.split(",")[1];
            this.f7576k = mVar;
        }

        public void setPoint(int i2, float f2, float f3, int i3, float f4) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public void setup(int i2) {
            m mVar = this.f7576k;
            int i3 = mVar.f7513c;
            int c3 = mVar.a(0).c();
            double[] dArr = new double[i3];
            int i4 = c3 + 2;
            this.f7578m = new float[i4];
            float[] fArr = new float[c3];
            int[] iArr = new int[2];
            iArr[1] = i4;
            iArr[0] = i3;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i5 = 0; i5 < i3; i5++) {
                int i6 = mVar.f7511a[i5];
                c a3 = mVar.a(i5);
                n nVar = this.f7577l;
                float[] fArr2 = nVar.f7515b[nVar.f7514a[i5]];
                dArr[i5] = ((double) i6) * 0.01d;
                a3.getValuesToInterpolate(this.f7578m);
                int i7 = 0;
                while (true) {
                    float[] fArr3 = this.f7578m;
                    if (i7 >= fArr3.length) {
                        break;
                    }
                    dArr2[i5][i7] = (double) fArr3[i7];
                    i7++;
                }
                double[] dArr3 = dArr2[i5];
                dArr3[c3] = (double) fArr2[0];
                dArr3[c3 + 1] = (double) fArr2[1];
            }
            this.f7567a = C0777d.a(i2, dArr, dArr2);
        }

        public void setPoint(int i2, c cVar, float f2, int i3, float f3) {
            this.f7576k.append(i2, cVar);
            this.f7577l.append(i2, new float[]{f2, f3});
            this.f7568b = Math.max(this.f7568b, i3);
        }
    }

    public z() {
        int[] iArr = new int[2];
        iArr[1] = 3;
        iArr[0] = 10;
        this.f7570d = (float[][]) Array.newInstance(Float.TYPE, iArr);
        this.f7573g = new float[3];
        this.h = false;
        this.f7575j = Float.NaN;
    }

    public final float a(float f2) {
        float abs;
        switch (this.f7568b) {
            case 1:
                return Math.signum(f2 * 6.2831855f);
            case 2:
                abs = Math.abs(f2);
                break;
            case 3:
                return (((f2 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f2 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos((double) (f2 * 6.2831855f));
            case 6:
                float abs2 = 1.0f - Math.abs(((f2 * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin((double) (f2 * 6.2831855f));
        }
        return 1.0f - abs;
    }

    public void setPoint(int i2, float f2, float f3, int i3, float f4) {
        int i4 = this.f7571e;
        this.f7569c[i4] = i2;
        float[] fArr = this.f7570d[i4];
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        this.f7568b = Math.max(this.f7568b, i3);
        this.f7571e++;
    }

    public void setType(String str) {
        this.f7572f = str;
    }

    public void setup(int i2) {
        float[][] fArr;
        int i3 = this.f7571e;
        if (i3 == 0) {
            System.err.println("Error no points added to " + this.f7572f);
            return;
        }
        int[] iArr = this.f7569c;
        int[] iArr2 = new int[(iArr.length + 10)];
        iArr2[0] = i3 - 1;
        iArr2[1] = 0;
        int i4 = 2;
        while (true) {
            fArr = this.f7570d;
            if (i4 <= 0) {
                break;
            }
            int i5 = i4 - 1;
            int i6 = iArr2[i5];
            int i7 = i4 - 2;
            int i8 = iArr2[i7];
            if (i6 < i8) {
                int i9 = iArr[i8];
                int i10 = i6;
                int i11 = i10;
                while (i10 < i8) {
                    int i12 = iArr[i10];
                    if (i12 <= i9) {
                        int i13 = iArr[i11];
                        iArr[i11] = i12;
                        iArr[i10] = i13;
                        float[] fArr2 = fArr[i11];
                        fArr[i11] = fArr[i10];
                        fArr[i10] = fArr2;
                        i11++;
                    }
                    i10++;
                }
                int i14 = iArr[i11];
                iArr[i11] = iArr[i8];
                iArr[i8] = i14;
                float[] fArr3 = fArr[i11];
                fArr[i11] = fArr[i8];
                fArr[i8] = fArr3;
                iArr2[i7] = i11 - 1;
                iArr2[i5] = i6;
                int i15 = i4 + 1;
                iArr2[i4] = i8;
                i4 += 2;
                iArr2[i15] = i11 + 1;
            } else {
                i4 = i7;
            }
        }
        int i16 = 0;
        for (int i17 = 1; i17 < iArr.length; i17++) {
            if (iArr[i17] != iArr[i17 - 1]) {
                i16++;
            }
        }
        if (i16 == 0) {
            i16 = 1;
        }
        double[] dArr = new double[i16];
        int[] iArr3 = new int[2];
        iArr3[1] = 3;
        iArr3[0] = i16;
        double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr3);
        int i18 = 0;
        for (int i19 = 0; i19 < this.f7571e; i19++) {
            if (i19 <= 0 || iArr[i19] != iArr[i19 - 1]) {
                dArr[i18] = ((double) iArr[i19]) * 0.01d;
                double[] dArr3 = dArr2[i18];
                float[] fArr4 = fArr[i19];
                dArr3[0] = (double) fArr4[0];
                dArr3[1] = (double) fArr4[1];
                dArr3[2] = (double) fArr4[2];
                i18++;
            }
        }
        this.f7567a = C0777d.a(i2, dArr, dArr2);
    }

    public final String toString() {
        String str = this.f7572f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.f7571e; i2++) {
            str = str + "[" + this.f7569c[i2] + " , " + decimalFormat.format(this.f7570d[i2]) + "] ";
        }
        return str;
    }
}
