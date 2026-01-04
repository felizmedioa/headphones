package x;

/* renamed from: x.e  reason: case insensitive filesystem */
public final class C0778e extends C0779f {

    /* renamed from: d  reason: collision with root package name */
    public final double f7482d;

    /* renamed from: e  reason: collision with root package name */
    public final double f7483e;

    /* renamed from: f  reason: collision with root package name */
    public final double f7484f;

    /* renamed from: g  reason: collision with root package name */
    public final double f7485g;

    public C0778e(String str) {
        this.f7488a = str;
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(44, indexOf);
        this.f7482d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
        int i2 = indexOf2 + 1;
        int indexOf3 = str.indexOf(44, i2);
        this.f7483e = Double.parseDouble(str.substring(i2, indexOf3).trim());
        int i3 = indexOf3 + 1;
        int indexOf4 = str.indexOf(44, i3);
        this.f7484f = Double.parseDouble(str.substring(i3, indexOf4).trim());
        int i4 = indexOf4 + 1;
        this.f7485g = Double.parseDouble(str.substring(i4, str.indexOf(41, i4)).trim());
    }

    public final double a(double d3) {
        if (d3 <= 0.0d) {
            return 0.0d;
        }
        if (d3 >= 1.0d) {
            return 1.0d;
        }
        double d4 = 0.5d;
        double d5 = 0.5d;
        while (d4 > 0.01d) {
            d4 *= 0.5d;
            if (d(d5) < d3) {
                d5 += d4;
            } else {
                d5 -= d4;
            }
        }
        double d6 = d5 - d4;
        double d7 = d(d6);
        double d8 = d5 + d4;
        double d9 = d(d8);
        double e2 = e(d6);
        return (((d3 - d7) * (e(d8) - e2)) / (d9 - d7)) + e2;
    }

    public final double b(double d3) {
        double d4 = 0.5d;
        double d5 = 0.5d;
        while (d4 > 1.0E-4d) {
            d4 *= 0.5d;
            if (d(d5) < d3) {
                d5 += d4;
            } else {
                d5 -= d4;
            }
        }
        double d6 = d5 - d4;
        double d7 = d(d6);
        double d8 = d5 + d4;
        return (e(d8) - e(d6)) / (d(d8) - d7);
    }

    public final double d(double d3) {
        double d4 = 1.0d - d3;
        double d5 = 3.0d * d4;
        double d6 = d4 * d5 * d3;
        double d7 = d5 * d3 * d3;
        return (this.f7484f * d7) + (this.f7482d * d6) + (d3 * d3 * d3);
    }

    public final double e(double d3) {
        double d4 = 1.0d - d3;
        double d5 = 3.0d * d4;
        double d6 = d4 * d5 * d3;
        double d7 = d5 * d3 * d3;
        return (this.f7485g * d7) + (this.f7483e * d6) + (d3 * d3 * d3);
    }
}
