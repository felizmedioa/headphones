package m0;

/* renamed from: m0.b  reason: case insensitive filesystem */
public final class C0518b {

    /* renamed from: a  reason: collision with root package name */
    public long f5886a = 0;

    /* renamed from: b  reason: collision with root package name */
    public C0518b f5887b;

    public final void a(int i2) {
        if (i2 >= 64) {
            C0518b bVar = this.f5887b;
            if (bVar != null) {
                bVar.a(i2 - 64);
                return;
            }
            return;
        }
        this.f5886a &= ~(1 << i2);
    }

    public final int b(int i2) {
        C0518b bVar = this.f5887b;
        if (bVar == null) {
            if (i2 >= 64) {
                return Long.bitCount(this.f5886a);
            }
            return Long.bitCount(this.f5886a & ((1 << i2) - 1));
        } else if (i2 < 64) {
            return Long.bitCount(this.f5886a & ((1 << i2) - 1));
        } else {
            return Long.bitCount(this.f5886a) + bVar.b(i2 - 64);
        }
    }

    public final void c() {
        if (this.f5887b == null) {
            this.f5887b = new C0518b();
        }
    }

    public final boolean d(int i2) {
        if (i2 >= 64) {
            c();
            return this.f5887b.d(i2 - 64);
        } else if ((this.f5886a & (1 << i2)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void e(int i2, boolean z2) {
        boolean z3;
        if (i2 >= 64) {
            c();
            this.f5887b.e(i2 - 64, z2);
            return;
        }
        long j2 = this.f5886a;
        if ((Long.MIN_VALUE & j2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j3 = (1 << i2) - 1;
        this.f5886a = ((j2 & (~j3)) << 1) | (j2 & j3);
        if (z2) {
            h(i2);
        } else {
            a(i2);
        }
        if (z3 || this.f5887b != null) {
            c();
            this.f5887b.e(0, z3);
        }
    }

    public final boolean f(int i2) {
        boolean z2;
        if (i2 >= 64) {
            c();
            return this.f5887b.f(i2 - 64);
        }
        long j2 = 1 << i2;
        long j3 = this.f5886a;
        if ((j3 & j2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        long j4 = j3 & (~j2);
        this.f5886a = j4;
        long j5 = j2 - 1;
        this.f5886a = (j4 & j5) | Long.rotateRight((~j5) & j4, 1);
        C0518b bVar = this.f5887b;
        if (bVar != null) {
            if (bVar.d(0)) {
                h(63);
            }
            this.f5887b.f(0);
        }
        return z2;
    }

    public final void g() {
        this.f5886a = 0;
        C0518b bVar = this.f5887b;
        if (bVar != null) {
            bVar.g();
        }
    }

    public final void h(int i2) {
        if (i2 >= 64) {
            c();
            this.f5887b.h(i2 - 64);
            return;
        }
        this.f5886a |= 1 << i2;
    }

    public final String toString() {
        if (this.f5887b == null) {
            return Long.toBinaryString(this.f5886a);
        }
        return this.f5887b.toString() + "xx" + Long.toBinaryString(this.f5886a);
    }
}
