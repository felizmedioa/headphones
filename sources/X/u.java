package x;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;
import v.c;
import v.g;

public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    public C0777d f7538a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f7539b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    public float[] f7540c = new float[10];

    /* renamed from: d  reason: collision with root package name */
    public int f7541d;

    /* renamed from: e  reason: collision with root package name */
    public String f7542e;

    public static class a extends u {

        /* renamed from: f  reason: collision with root package name */
        public final m f7543f;

        /* renamed from: g  reason: collision with root package name */
        public float[] f7544g;

        public a(String str, m mVar) {
            String str2 = str.split(",")[1];
            this.f7543f = mVar;
        }

        public void setPoint(int i2, float f2) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void setProperty(C0769B b3, float f2) {
            setProperty((g) b3, f2);
        }

        public void setup(int i2) {
            m mVar = this.f7543f;
            int i3 = mVar.f7513c;
            int c3 = mVar.a(0).c();
            double[] dArr = new double[i3];
            this.f7544g = new float[c3];
            int[] iArr = new int[2];
            iArr[1] = c3;
            iArr[0] = i3;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = mVar.f7511a[i4];
                c a3 = mVar.a(i4);
                dArr[i4] = ((double) i5) * 0.01d;
                a3.getValuesToInterpolate(this.f7544g);
                int i6 = 0;
                while (true) {
                    float[] fArr = this.f7544g;
                    if (i6 >= fArr.length) {
                        break;
                    }
                    dArr2[i4][i6] = (double) fArr[i6];
                    i6++;
                }
            }
            this.f7538a = C0777d.a(i2, dArr, dArr2);
        }

        public void setPoint(int i2, c cVar) {
            this.f7543f.append(i2, cVar);
        }

        public void setProperty(g gVar, float f2) {
            this.f7538a.getPos((double) f2, this.f7544g);
            this.f7543f.a(0).setInterpolatedValue(gVar, this.f7544g);
        }
    }

    public final float a(float f2) {
        return (float) this.f7538a.b((double) f2);
    }

    public void setPoint(int i2, float f2) {
        int[] iArr = this.f7539b;
        if (iArr.length < this.f7541d + 1) {
            this.f7539b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f7540c;
            this.f7540c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f7539b;
        int i3 = this.f7541d;
        iArr2[i3] = i2;
        this.f7540c[i3] = f2;
        this.f7541d = i3 + 1;
    }

    public void setProperty(C0769B b3, float f2) {
        b3.b(I.c.d(this.f7542e), a(f2));
    }

    public void setType(String str) {
        this.f7542e = str;
    }

    public void setup(int i2) {
        int i3 = this.f7541d;
        if (i3 != 0) {
            int[] iArr = this.f7539b;
            float[] fArr = this.f7540c;
            int[] iArr2 = new int[(iArr.length + 10)];
            iArr2[0] = i3 - 1;
            iArr2[1] = 0;
            int i4 = 2;
            while (i4 > 0) {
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
                            float f2 = fArr[i11];
                            fArr[i11] = fArr[i10];
                            fArr[i10] = f2;
                            i11++;
                        }
                        i10++;
                    }
                    int i14 = iArr[i11];
                    iArr[i11] = iArr[i8];
                    iArr[i8] = i14;
                    float f3 = fArr[i11];
                    fArr[i11] = fArr[i8];
                    fArr[i8] = f3;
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
            int i16 = 1;
            for (int i17 = 1; i17 < this.f7541d; i17++) {
                int[] iArr3 = this.f7539b;
                if (iArr3[i17 - 1] != iArr3[i17]) {
                    i16++;
                }
            }
            double[] dArr = new double[i16];
            int[] iArr4 = new int[2];
            iArr4[1] = 1;
            iArr4[0] = i16;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr4);
            int i18 = 0;
            for (int i19 = 0; i19 < this.f7541d; i19++) {
                if (i19 > 0) {
                    int[] iArr5 = this.f7539b;
                    if (iArr5[i19] == iArr5[i19 - 1]) {
                    }
                }
                dArr[i18] = ((double) this.f7539b[i19]) * 0.01d;
                dArr2[i18][0] = (double) this.f7540c[i19];
                i18++;
            }
            this.f7538a = C0777d.a(i2, dArr, dArr2);
        }
    }

    public final String toString() {
        String str = this.f7542e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.f7541d; i2++) {
            str = str + "[" + this.f7539b[i2] + " , " + decimalFormat.format((double) this.f7540c[i2]) + "] ";
        }
        return str;
    }
}
