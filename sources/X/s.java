package x;

public final class s extends C0779f {

    /* renamed from: d  reason: collision with root package name */
    public double f7535d;

    /* renamed from: e  reason: collision with root package name */
    public double f7536e;

    public final double a(double d3) {
        double d4 = this.f7535d;
        double d5 = this.f7536e;
        if (d3 < d5) {
            return (d5 * d3) / (((d5 - d3) * d4) + d3);
        }
        return ((d3 - 1.0d) * (1.0d - d5)) / ((1.0d - d3) - ((d5 - d3) * d4));
    }

    public final double b(double d3) {
        double d4 = this.f7535d;
        double d5 = this.f7536e;
        if (d3 < d5) {
            double d6 = d4 * d5 * d5;
            double d7 = ((d5 - d3) * d4) + d3;
            return d6 / (d7 * d7);
        }
        double d8 = d5 - 1.0d;
        double d9 = (((d5 - d3) * (-d4)) - d3) + 1.0d;
        return ((d8 * d4) * d8) / (d9 * d9);
    }
}
