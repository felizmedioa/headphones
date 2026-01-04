package Y1;

import Z1.c;
import a2.s;

public abstract class q0 extends C0207y {
    public String toString() {
        String str;
        c cVar;
        c2.c cVar2 = O.f1946a;
        c cVar3 = s.f2146a;
        if (this == cVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar3.f2065f;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            if (this == cVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + H.t(this);
    }
}
