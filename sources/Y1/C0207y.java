package Y1;

import I1.b;
import I1.e;
import I1.f;
import I1.g;
import I1.i;
import I1.j;
import I1.k;
import Q1.l;
import a2.h;

/* renamed from: Y1.y  reason: case insensitive filesystem */
public abstract class C0207y extends I1.a implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final a f2022b = new a((Q1.g) null);

    /* renamed from: Y1.y$a */
    public static final class a extends b {
        public a(Q1.g gVar) {
            super(f.f1125a, C0206x.f2019b);
        }
    }

    public C0207y() {
        super(f.f1125a);
    }

    public final i b(j jVar) {
        l.checkNotNullParameter(jVar, "key");
        if (jVar instanceof b) {
            b bVar = (b) jVar;
            bVar.getClass();
            j jVar2 = this.f1117a;
            l.checkNotNullParameter(jVar2, "key");
            if (jVar2 != bVar && bVar.f1119b != jVar2) {
                return null;
            }
            l.checkNotNullParameter(this, "element");
            i iVar = (i) bVar.f1118a.g(this);
            if (iVar instanceof i) {
                return iVar;
            }
            return null;
        } else if (f.f1125a != jVar) {
            return null;
        } else {
            l.checkNotNull(this, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return this;
        }
    }

    public boolean c() {
        return !(this instanceof z0);
    }

    public abstract void dispatch(k kVar, Runnable runnable);

    public void dispatchYield(k kVar, Runnable runnable) {
        dispatch(kVar, runnable);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final I1.k f(I1.j r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            Q1.l.checkNotNullParameter(r4, r0)
            boolean r1 = r4 instanceof I1.b
            I1.l r2 = I1.l.f1126a
            if (r1 == 0) goto L_0x002d
            I1.b r4 = (I1.b) r4
            r4.getClass()
            I1.j r1 = r3.f1117a
            Q1.l.checkNotNullParameter(r1, r0)
            if (r1 == r4) goto L_0x001d
            I1.j r0 = r4.f1119b
            if (r0 != r1) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            return r3
        L_0x001d:
            java.lang.String r0 = "element"
            Q1.l.checkNotNullParameter(r3, r0)
            P1.l r4 = r4.f1118a
            java.lang.Object r4 = r4.g(r3)
            I1.i r4 = (I1.i) r4
            if (r4 == 0) goto L_0x0032
            goto L_0x0031
        L_0x002d:
            I1.f r0 = I1.f.f1125a
            if (r0 != r4) goto L_0x0032
        L_0x0031:
            return r2
        L_0x0032:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.C0207y.f(I1.j):I1.k");
    }

    public final void releaseInterceptedContinuation(e eVar) {
        l.checkNotNull(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((h) eVar).release$kotlinx_coroutines_core();
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + H.t(this);
    }
}
