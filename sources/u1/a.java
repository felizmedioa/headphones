package U1;

import Q1.g;

public class a implements Iterable, R1.a {

    /* renamed from: a  reason: collision with root package name */
    public final int f1757a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1758b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1759c;

    /* renamed from: U1.a$a  reason: collision with other inner class name */
    public static final class C0005a {
        public C0005a(g gVar) {
        }
    }

    static {
        new C0005a((g) null);
    }

    public a(int i2, int i3, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i4 != Integer.MIN_VALUE) {
            this.f1757a = i2;
            if (i4 > 0) {
                if (i2 < i3) {
                    int i5 = i3 % i4;
                    int i6 = i2 % i4;
                    int i7 = ((i5 < 0 ? i5 + i4 : i5) - (i6 < 0 ? i6 + i4 : i6)) % i4;
                    i3 -= i7 < 0 ? i7 + i4 : i7;
                }
            } else if (i4 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            } else if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                int i10 = i3 % i8;
                int i11 = ((i9 < 0 ? i9 + i8 : i9) - (i10 < 0 ? i10 + i8 : i10)) % i8;
                i3 += i11 < 0 ? i11 + i8 : i11;
            }
            this.f1758b = i3;
            this.f1759c = i4;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final b iterator() {
        return new b(this.f1757a, this.f1758b, this.f1759c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (isEmpty() && ((a) obj).isEmpty()) {
            return true;
        }
        a aVar = (a) obj;
        if (this.f1757a == aVar.f1757a && this.f1758b == aVar.f1758b && this.f1759c == aVar.f1759c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f1757a * 31) + this.f1758b) * 31) + this.f1759c;
    }

    public boolean isEmpty() {
        int i2 = this.f1759c;
        int i3 = this.f1758b;
        int i4 = this.f1757a;
        if (i2 > 0) {
            if (i4 > i3) {
                return true;
            }
            return false;
        } else if (i4 < i3) {
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        StringBuilder sb;
        int i2 = this.f1758b;
        int i3 = this.f1757a;
        int i4 = this.f1759c;
        if (i4 > 0) {
            sb.append(i3);
            sb.append("..");
            sb.append(i2);
            sb.append(" step ");
            sb.append(i4);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i2);
            sb.append(" step ");
            sb.append(-i4);
        }
        return sb.toString();
    }
}
