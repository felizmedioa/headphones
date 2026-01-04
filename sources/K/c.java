package K;

import android.graphics.Insets;

public final class c {

    /* renamed from: e  reason: collision with root package name */
    public static final c f1195e = new c(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f1196a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1197b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1198c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1199d;

    public c(int i2, int i3, int i4, int i5) {
        this.f1196a = i2;
        this.f1197b = i3;
        this.f1198c = i4;
        this.f1199d = i5;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f1196a, cVar2.f1196a), Math.max(cVar.f1197b, cVar2.f1197b), Math.max(cVar.f1198c, cVar2.f1198c), Math.max(cVar.f1199d, cVar2.f1199d));
    }

    public static c b(int i2, int i3, int i4, int i5) {
        if (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return f1195e;
        }
        return new c(i2, i3, i4, i5);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.f1196a, this.f1197b, this.f1198c, this.f1199d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f1199d == cVar.f1199d && this.f1196a == cVar.f1196a && this.f1198c == cVar.f1198c && this.f1197b == cVar.f1197b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f1196a * 31) + this.f1197b) * 31) + this.f1198c) * 31) + this.f1199d;
    }

    public final String toString() {
        return "Insets{left=" + this.f1196a + ", top=" + this.f1197b + ", right=" + this.f1198c + ", bottom=" + this.f1199d + '}';
    }
}
