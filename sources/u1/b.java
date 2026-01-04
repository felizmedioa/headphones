package U1;

import G1.r;
import java.util.NoSuchElementException;

public final class b extends r {

    /* renamed from: a  reason: collision with root package name */
    public final int f1760a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1761b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1762c;

    /* renamed from: d  reason: collision with root package name */
    public int f1763d;

    public b(int i2, int i3, int i4) {
        this.f1760a = i4;
        this.f1761b = i3;
        boolean z2 = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z2 = true;
        }
        this.f1762c = z2;
        this.f1763d = !z2 ? i3 : i2;
    }

    public final int a() {
        int i2 = this.f1763d;
        if (i2 != this.f1761b) {
            this.f1763d = this.f1760a + i2;
            return i2;
        } else if (this.f1762c) {
            this.f1762c = false;
            return i2;
        } else {
            throw new NoSuchElementException();
        }
    }

    public final boolean hasNext() {
        return this.f1762c;
    }
}
