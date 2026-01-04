package x;

/* renamed from: x.a  reason: case insensitive filesystem */
public final class C0774a {

    /* renamed from: s  reason: collision with root package name */
    public static final double[] f7459s = new double[91];

    /* renamed from: a  reason: collision with root package name */
    public double[] f7460a;

    /* renamed from: b  reason: collision with root package name */
    public double f7461b;

    /* renamed from: c  reason: collision with root package name */
    public double f7462c;

    /* renamed from: d  reason: collision with root package name */
    public double f7463d;

    /* renamed from: e  reason: collision with root package name */
    public double f7464e;

    /* renamed from: f  reason: collision with root package name */
    public double f7465f;

    /* renamed from: g  reason: collision with root package name */
    public double f7466g;
    public double h;

    /* renamed from: i  reason: collision with root package name */
    public double f7467i;

    /* renamed from: j  reason: collision with root package name */
    public double f7468j;

    /* renamed from: k  reason: collision with root package name */
    public double f7469k;

    /* renamed from: l  reason: collision with root package name */
    public double f7470l;

    /* renamed from: m  reason: collision with root package name */
    public double f7471m;

    /* renamed from: n  reason: collision with root package name */
    public double f7472n;

    /* renamed from: o  reason: collision with root package name */
    public double f7473o;

    /* renamed from: p  reason: collision with root package name */
    public double f7474p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f7475q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f7476r;

    public final double a() {
        double d3 = this.f7468j * this.f7474p;
        double hypot = this.f7472n / Math.hypot(d3, (-this.f7469k) * this.f7473o);
        if (this.f7475q) {
            return (-d3) * hypot;
        }
        return d3 * hypot;
    }

    public final double b() {
        double d3 = this.f7468j * this.f7474p;
        double d4 = (-this.f7469k) * this.f7473o;
        double hypot = this.f7472n / Math.hypot(d3, d4);
        if (this.f7475q) {
            return (-d4) * hypot;
        }
        return d4 * hypot;
    }

    public final double c(double d3) {
        double d4 = (d3 - this.f7462c) * this.f7467i;
        double d5 = this.f7465f;
        double d6 = this.f7464e;
        return ((d5 - d6) * d4) + d6;
    }

    public final double d(double d3) {
        double d4 = (d3 - this.f7462c) * this.f7467i;
        double d5 = this.h;
        double d6 = this.f7466g;
        return ((d5 - d6) * d4) + d6;
    }

    public final double e() {
        return (this.f7468j * this.f7473o) + this.f7470l;
    }

    public final double f() {
        return (this.f7469k * this.f7474p) + this.f7471m;
    }

    public final void g(double d3) {
        double d4;
        if (this.f7475q) {
            d4 = this.f7463d - d3;
        } else {
            d4 = d3 - this.f7462c;
        }
        double d5 = d4 * this.f7467i;
        double d6 = 0.0d;
        if (d5 > 0.0d) {
            d6 = 1.0d;
            if (d5 < 1.0d) {
                double[] dArr = this.f7460a;
                double length = d5 * ((double) (dArr.length - 1));
                int i2 = (int) length;
                double d7 = dArr[i2];
                d6 = ((dArr[i2 + 1] - d7) * (length - ((double) i2))) + d7;
            }
        }
        double d8 = d6 * 1.5707963267948966d;
        this.f7473o = Math.sin(d8);
        this.f7474p = Math.cos(d8);
    }
}
