package b2;

import F1.j;
import I1.e;
import I1.k;
import J1.a;
import P1.l;
import P1.p;
import Q1.u;
import a2.C;

public abstract class b {
    public static final <T> void startCoroutineUndispatched(l lVar, e eVar) {
        k e2;
        Object a3;
        Q1.l.checkNotNullParameter(eVar, "completion");
        try {
            e2 = eVar.e();
            a3 = C.a(e2, (Object) null);
            u.a(1, lVar);
            Object g2 = lVar.g(eVar);
            C.restoreThreadContext(e2, a3);
            if (g2 != a.f1182a) {
                int i2 = j.f937a;
                eVar.resumeWith(g2);
            }
        } catch (Throwable th) {
            int i3 = j.f937a;
            eVar.resumeWith(F1.k.a(th));
        }
    }

    public static final <T> void startCoroutineUnintercepted(l lVar, e eVar) {
        Q1.l.checkNotNullParameter(eVar, "completion");
        try {
            u.a(1, lVar);
            Object g2 = lVar.g(eVar);
            if (g2 != a.f1182a) {
                int i2 = j.f937a;
                eVar.resumeWith(g2);
            }
        } catch (Throwable th) {
            int i3 = j.f937a;
            eVar.resumeWith(F1.k.a(th));
        }
    }

    public static final <R, T> void startCoroutineUndispatched(p pVar, R r2, e eVar) {
        k e2;
        Object a3;
        Q1.l.checkNotNullParameter(eVar, "completion");
        try {
            e2 = eVar.e();
            a3 = C.a(e2, (Object) null);
            u.a(2, pVar);
            Object f2 = pVar.f(r2, eVar);
            C.restoreThreadContext(e2, a3);
            if (f2 != a.f1182a) {
                int i2 = j.f937a;
                eVar.resumeWith(f2);
            }
        } catch (Throwable th) {
            int i3 = j.f937a;
            eVar.resumeWith(F1.k.a(th));
        }
    }
}
