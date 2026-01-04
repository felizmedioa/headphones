package S;

import K.c;
import com.bumptech.glide.d;

public abstract class c1 {

    /* renamed from: a  reason: collision with root package name */
    public final Y0 f1606a;

    /* renamed from: b  reason: collision with root package name */
    public c[] f1607b;

    public c1() {
        this(new Y0((Y0) null));
    }

    public final void a() {
        c[] cVarArr = this.f1607b;
        if (cVarArr != null) {
            c cVar = cVarArr[0];
            c cVar2 = cVarArr[1];
            Y0 y02 = this.f1606a;
            if (cVar2 == null) {
                cVar2 = y02.f1589a.g(2);
            }
            if (cVar == null) {
                cVar = y02.f1589a.g(1);
            }
            g(c.a(cVar, cVar2));
            c cVar3 = this.f1607b[d.E(16)];
            if (cVar3 != null) {
                f(cVar3);
            }
            c cVar4 = this.f1607b[d.E(32)];
            if (cVar4 != null) {
                d(cVar4);
            }
            c cVar5 = this.f1607b[d.E(64)];
            if (cVar5 != null) {
                h(cVar5);
            }
        }
    }

    public abstract Y0 b();

    public void c(int i2, c cVar) {
        if (this.f1607b == null) {
            this.f1607b = new c[9];
        }
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                this.f1607b[d.E(i3)] = cVar;
            }
        }
    }

    public abstract void e(c cVar);

    public abstract void g(c cVar);

    public c1(Y0 y02) {
        this.f1606a = y02;
    }

    public void d(c cVar) {
    }

    public void f(c cVar) {
    }

    public void h(c cVar) {
    }
}
