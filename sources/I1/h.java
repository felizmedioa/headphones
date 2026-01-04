package I1;

import F1.j;
import F1.m;
import J1.f;
import P1.l;
import P1.p;

public abstract class h {
    public static final <T> void startCoroutine(l lVar, e eVar) {
        Q1.l.checkNotNullParameter(lVar, "<this>");
        Q1.l.checkNotNullParameter(eVar, "completion");
        e c3 = f.c(f.b(lVar, eVar));
        int i2 = j.f937a;
        c3.resumeWith(m.f942c);
    }

    public static final <R, T> void startCoroutine(p pVar, R r2, e eVar) {
        Q1.l.checkNotNullParameter(pVar, "<this>");
        Q1.l.checkNotNullParameter(eVar, "completion");
        e c3 = f.c(f.a(pVar, r2, eVar));
        int i2 = j.f937a;
        c3.resumeWith(m.f942c);
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }
}
