package Y1;

import F1.f;
import I1.e;
import I1.h;
import P1.l;
import P1.p;
import b2.a;
import b2.b;

public enum F {
    ;

    public final <T> void invoke(l lVar, e eVar) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            a.startCoroutineCancellable(lVar, eVar);
        } else if (ordinal == 1) {
        } else {
            if (ordinal == 2) {
                h.startCoroutine(lVar, eVar);
            } else if (ordinal == 3) {
                b.startCoroutineUndispatched(lVar, eVar);
            } else {
                throw new f();
            }
        }
    }

    public final <R, T> void invoke(p pVar, R r2, e eVar) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            a.startCoroutineCancellable$default(pVar, r2, eVar, (l) null, 4, (Object) null);
        } else if (ordinal == 1) {
        } else {
            if (ordinal == 2) {
                h.startCoroutine(pVar, r2, eVar);
            } else if (ordinal == 3) {
                b.startCoroutineUndispatched(pVar, r2, eVar);
            } else {
                throw new f();
            }
        }
    }
}
