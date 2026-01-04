package Y1;

import I1.e;
import I1.k;
import K1.d;

/* renamed from: Y1.w  reason: case insensitive filesystem */
public abstract class C0205w {
    public static final A0 a(e eVar, k kVar, Object obj) {
        A0 a02 = null;
        if ((eVar instanceof d) && kVar.b(B0.f1922a) != null) {
            d dVar = (d) eVar;
            while (true) {
                if (!(dVar instanceof L) && (dVar = dVar.d()) != null) {
                    if (dVar instanceof A0) {
                        a02 = (A0) dVar;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (a02 != null) {
                a02.saveThreadContext(kVar, obj);
            }
        }
        return a02;
    }
}
