package x;

import java.lang.reflect.Array;
import java.util.Arrays;

public class q {

    /* renamed from: a  reason: collision with root package name */
    public float[] f7526a = new float[0];

    /* renamed from: b  reason: collision with root package name */
    public double[] f7527b = new double[0];

    /* renamed from: c  reason: collision with root package name */
    public double[] f7528c;

    /* renamed from: d  reason: collision with root package name */
    public p f7529d;

    /* renamed from: e  reason: collision with root package name */
    public int f7530e;

    public final double a(double d3) {
        if (d3 <= 0.0d) {
            return 0.0d;
        }
        if (d3 >= 1.0d) {
            return 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f7527b, d3);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        float[] fArr = this.f7526a;
        float f2 = fArr[binarySearch];
        int i2 = binarySearch - 1;
        float f3 = fArr[i2];
        double d4 = (double) (f2 - f3);
        double[] dArr = this.f7527b;
        double d5 = dArr[binarySearch];
        double d6 = dArr[i2];
        double d7 = d4 / (d5 - d6);
        return ((((d3 * d3) - (d6 * d6)) * d7) / 2.0d) + ((d3 - d6) * (((double) f3) - (d7 * d6))) + this.f7528c[i2];
    }

    public void addPoint(double d3, float f2) {
        int length = this.f7526a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f7527b, d3);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f7527b = Arrays.copyOf(this.f7527b, length);
        this.f7526a = Arrays.copyOf(this.f7526a, length);
        this.f7528c = new double[length];
        double[] dArr = this.f7527b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f7527b[binarySearch] = d3;
        this.f7526a[binarySearch] = f2;
    }

    public final double b(double d3, double d4) {
        double abs;
        double a3 = a(d3) + d4;
        switch (this.f7530e) {
            case 1:
                return Math.signum(0.5d - (a3 % 1.0d));
            case 2:
                abs = Math.abs((((a3 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((a3 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((a3 * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos((d4 + a3) * 6.283185307179586d);
            case 6:
                double abs2 = 1.0d - Math.abs(((a3 * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            case 7:
                return this.f7529d.b(a3 % 1.0d);
            default:
                return Math.sin(6.283185307179586d * a3);
        }
        return 1.0d - abs;
    }

    public void normalize() {
        double d3 = 0.0d;
        int i2 = 0;
        while (true) {
            float[] fArr = this.f7526a;
            if (i2 >= fArr.length) {
                break;
            }
            d3 += (double) fArr[i2];
            i2++;
        }
        int i3 = 1;
        double d4 = 0.0d;
        int i4 = 1;
        while (true) {
            float[] fArr2 = this.f7526a;
            if (i4 >= fArr2.length) {
                break;
            }
            int i5 = i4 - 1;
            double[] dArr = this.f7527b;
            d4 += (dArr[i4] - dArr[i5]) * ((double) ((fArr2[i5] + fArr2[i4]) / 2.0f));
            i4++;
        }
        int i6 = 0;
        while (true) {
            float[] fArr3 = this.f7526a;
            if (i6 >= fArr3.length) {
                break;
            }
            fArr3[i6] = fArr3[i6] * ((float) (d3 / d4));
            i6++;
        }
        this.f7528c[0] = 0.0d;
        while (true) {
            float[] fArr4 = this.f7526a;
            if (i3 < fArr4.length) {
                int i7 = i3 - 1;
                double[] dArr2 = this.f7527b;
                double d5 = dArr2[i3] - dArr2[i7];
                double[] dArr3 = this.f7528c;
                dArr3[i3] = (d5 * ((double) ((fArr4[i7] + fArr4[i3]) / 2.0f))) + dArr3[i7];
                i3++;
            } else {
                return;
            }
        }
    }

    public void setType(int i2, String str) {
        String str2 = str;
        this.f7530e = i2;
        if (str2 != null) {
            double[] dArr = new double[(str2.length() / 2)];
            int indexOf = str2.indexOf(40) + 1;
            int indexOf2 = str2.indexOf(44, indexOf);
            int i3 = 0;
            while (indexOf2 != -1) {
                dArr[i3] = Double.parseDouble(str2.substring(indexOf, indexOf2).trim());
                indexOf = indexOf2 + 1;
                indexOf2 = str2.indexOf(44, indexOf);
                i3++;
            }
            dArr[i3] = Double.parseDouble(str2.substring(indexOf, str2.indexOf(41, indexOf)).trim());
            double[] copyOf = Arrays.copyOf(dArr, i3 + 1);
            int length = (copyOf.length * 3) - 2;
            int length2 = copyOf.length - 1;
            double d3 = 1.0d / ((double) length2);
            int[] iArr = new int[2];
            iArr[1] = 1;
            iArr[0] = length;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            double[] dArr3 = new double[length];
            for (int i4 = 0; i4 < copyOf.length; i4++) {
                double d4 = copyOf[i4];
                int i5 = i4 + length2;
                dArr2[i5][0] = d4;
                double d5 = ((double) i4) * d3;
                dArr3[i5] = d5;
                if (i4 > 0) {
                    int i6 = (length2 * 2) + i4;
                    dArr2[i6][0] = d4 + 1.0d;
                    dArr3[i6] = d5 + 1.0d;
                    int i7 = i4 - 1;
                    dArr2[i7][0] = (d4 - 1.0d) - d3;
                    dArr3[i7] = (d5 - 4.0d) - d3;
                }
            }
            this.f7529d = new p(dArr3, dArr2);
        }
    }

    public final String toString() {
        return "pos =" + Arrays.toString(this.f7527b) + " period=" + Arrays.toString(this.f7526a);
    }
}
