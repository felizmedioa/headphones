package S1;

import Q1.l;

public abstract class e {
    public static final String a(Number number, Number number2) {
        l.checkNotNullParameter(number, "from");
        l.checkNotNullParameter(number2, "until");
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static final void checkRangeBounds(int i2, int i3) {
        if (i3 <= i2) {
            throw new IllegalArgumentException(a(Integer.valueOf(i2), Integer.valueOf(i3)).toString());
        }
    }

    public static final void checkRangeBounds(long j2, long j3) {
        if (j3 <= j2) {
            throw new IllegalArgumentException(a(Long.valueOf(j2), Long.valueOf(j3)).toString());
        }
    }

    public static final void checkRangeBounds(double d3, double d4) {
        if (d4 <= d3) {
            throw new IllegalArgumentException(a(Double.valueOf(d3), Double.valueOf(d4)).toString());
        }
    }
}
