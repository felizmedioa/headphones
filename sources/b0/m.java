package B0;

import T0.n;
import android.annotation.SuppressLint;
import x0.C0789g;
import z0.C0831I;

public class m extends n implements o {

    /* renamed from: e  reason: collision with root package name */
    public n f272e;

    public m(long j2) {
        super(j2);
    }

    public final int c(Object obj) {
        C0831I i2 = (C0831I) obj;
        if (i2 == null) {
            return 1;
        }
        return i2.b();
    }

    public final void d(Object obj, Object obj2) {
        C0789g gVar = (C0789g) obj;
        C0831I i2 = (C0831I) obj2;
        n nVar = this.f272e;
        if (nVar != null && i2 != null) {
            nVar.onResourceRemoved(i2);
        }
    }

    public void setResourceRemovedListener(n nVar) {
        this.f272e = nVar;
    }

    @SuppressLint({"InlinedApi"})
    public void trimMemory(int i2) {
        long j2;
        if (i2 >= 40) {
            clearMemory();
        } else if (i2 >= 20 || i2 == 15) {
            synchronized (this) {
                j2 = this.f1741c;
            }
            f(j2 / 2);
        }
    }
}
