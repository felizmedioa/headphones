package S1;

import L1.c;
import Q1.g;
import java.io.Serializable;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1691a = new a((g) null);

    /* renamed from: b  reason: collision with root package name */
    public static final d f1692b = c.f1299a.a();

    public static final class a extends d implements Serializable {
        public a(g gVar) {
        }

        public final int a(int i2) {
            return d.f1692b.a(i2);
        }

        public final int b() {
            return d.f1692b.b();
        }

        public final int c(int i2) {
            return d.f1692b.c(i2);
        }

        public final int d(int i2) {
            return d.f1692b.d(i2);
        }
    }

    public abstract int a(int i2);

    public int b() {
        return a(32);
    }

    public int c(int i2) {
        return d(i2);
    }

    public int d(int i2) {
        int b3;
        int i3;
        e.checkRangeBounds(0, i2);
        if (i2 <= 0 && i2 != Integer.MIN_VALUE) {
            while (true) {
                int b4 = b();
                if (b4 >= 0 && b4 < i2) {
                    return b4;
                }
            }
        } else if (((-i2) & i2) == i2) {
            return a(31 - Integer.numberOfLeadingZeros(i2));
        } else {
            do {
                b3 = b() >>> 1;
                i3 = b3 % i2;
            } while ((i2 - 1) + (b3 - i3) < 0);
            return i3;
        }
    }
}
