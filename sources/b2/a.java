package b2;

import F1.j;
import F1.k;
import F1.m;
import I1.e;
import J1.f;
import P1.l;
import P1.p;
import a2.i;

public abstract class a {
    public static final <T> void startCoroutineCancellable(l lVar, e eVar) {
        try {
            e c3 = f.c(f.b(lVar, eVar));
            int i2 = j.f937a;
            i.resumeCancellableWith$default(c3, m.f942c, (l) null, 2, (Object) null);
        } catch (Throwable th) {
            int i3 = j.f937a;
            eVar.resumeWith(k.a(th));
            throw th;
        }
    }

    public static /* synthetic */ void startCoroutineCancellable$default(p pVar, Object obj, e eVar, l lVar, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            lVar = null;
        }
        startCoroutineCancellable(pVar, obj, eVar, lVar);
    }

    public static final <R, T> void startCoroutineCancellable(p pVar, R r2, e eVar, l lVar) {
        try {
            e c3 = f.c(f.a(pVar, r2, eVar));
            int i2 = j.f937a;
            i.resumeCancellableWith(c3, m.f942c, lVar);
        } catch (Throwable th) {
            int i3 = j.f937a;
            eVar.resumeWith(k.a(th));
            throw th;
        }
    }

    public static final void startCoroutineCancellable(e eVar, e eVar2) {
        try {
            e c3 = f.c(eVar);
            int i2 = j.f937a;
            i.resumeCancellableWith$default(c3, m.f942c, (l) null, 2, (Object) null);
        } catch (Throwable th) {
            int i3 = j.f937a;
            eVar2.resumeWith(k.a(th));
            throw th;
        }
    }
}
