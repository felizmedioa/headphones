package J1;

import I1.e;
import I1.g;
import I1.k;
import K1.a;
import K1.c;
import P1.p;
import Q1.l;
import Y1.C0207y;
import a2.h;

public class f {
    public static e a(p pVar, Object obj, e eVar) {
        l.checkNotNullParameter(pVar, "<this>");
        l.checkNotNullParameter(eVar, "completion");
        l.checkNotNullParameter(eVar, "completion");
        if (pVar instanceof a) {
            return ((a) pVar).a(obj, eVar);
        }
        k e2 = eVar.e();
        if (e2 == I1.l.f1126a) {
            return new d(eVar, pVar, obj);
        }
        return new e(eVar, e2, pVar, obj);
    }

    public static a b(P1.l lVar, e eVar) {
        l.checkNotNullParameter(lVar, "<this>");
        l.checkNotNullParameter(eVar, "completion");
        l.checkNotNullParameter(eVar, "completion");
        if (!(lVar instanceof a)) {
            k e2 = eVar.e();
            if (e2 == I1.l.f1126a) {
                return new b(eVar, lVar);
            }
            return new c(eVar, e2, lVar);
        }
        ((a) lVar).getClass();
        l.checkNotNullParameter(eVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public static e c(e eVar) {
        c cVar;
        e eVar2;
        l.checkNotNullParameter(eVar, "<this>");
        if (eVar instanceof c) {
            cVar = (c) eVar;
        } else {
            cVar = null;
        }
        if (cVar == null || (eVar = cVar.f1225c) != null) {
            return eVar;
        }
        k kVar = cVar.f1224b;
        l.checkNotNull(kVar);
        g gVar = (g) kVar.b(I1.f.f1125a);
        if (gVar != null) {
            eVar2 = new h((C0207y) gVar, cVar);
        } else {
            eVar2 = cVar;
        }
        cVar.f1225c = eVar2;
        return eVar2;
    }
}
