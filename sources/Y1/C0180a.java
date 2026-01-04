package Y1;

import I1.e;
import I1.k;
import P1.p;
import Q1.l;

/* renamed from: Y1.a  reason: case insensitive filesystem */
public abstract class C0180a extends m0 implements e, E {

    /* renamed from: c  reason: collision with root package name */
    public final k f1964c;

    public C0180a(k kVar, boolean z2, boolean z3) {
        super(z3);
        int E2;
        if (z2) {
            f0 f0Var = (f0) kVar.b(C0208z.f2024b);
            s0 s0Var = s0.f2015a;
            if (f0Var == null) {
                setParentHandle$kotlinx_coroutines_core(s0Var);
            } else {
                m0 m0Var = (m0) f0Var;
                do {
                    E2 = m0Var.E(m0Var.v());
                    if (E2 == 0 || E2 == 1) {
                        P a3 = e0.a(m0Var, new C0198o(this), 2);
                        l.checkNotNull(a3, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
                        C0197n nVar = (C0197n) a3;
                        setParentHandle$kotlinx_coroutines_core(nVar);
                    }
                    E2 = m0Var.E(m0Var.v());
                    break;
                } while (E2 == 1);
                P a32 = e0.a(m0Var, new C0198o(this), 2);
                l.checkNotNull(a32, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
                C0197n nVar2 = (C0197n) a32;
                setParentHandle$kotlinx_coroutines_core(nVar2);
                if (!(v() instanceof C0181a0)) {
                    nVar2.dispose();
                    setParentHandle$kotlinx_coroutines_core(s0Var);
                }
            }
        }
        this.f1964c = kVar.g(this);
    }

    public final void B(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            Throwable th = rVar.f2012a;
            rVar.getClass();
            r.f2011b.get(rVar);
        }
    }

    public final k c() {
        return this.f1964c;
    }

    public final k e() {
        return this.f1964c;
    }

    public final void handleOnCompletionException$kotlinx_coroutines_core(Throwable th) {
        B.handleCoroutineException(this.f1964c, th);
    }

    public final String n() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public final void resumeWith(Object obj) {
        Object G2;
        r rVar;
        Throwable th = null;
        Object N = H.N(obj, (P1.l) null);
        do {
            G2 = G(v(), N);
            if (G2 == p0.f1999a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + N;
                if (N instanceof r) {
                    rVar = (r) N;
                } else {
                    rVar = null;
                }
                if (rVar != null) {
                    th = rVar.f2012a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (G2 == p0.f2001c);
        if (G2 != p0.f2000b) {
            k(G2);
        }
    }

    public final <R> void start(F f2, R r2, p pVar) {
        f2.invoke(pVar, r2, this);
    }

    public static /* synthetic */ void getContext$annotations() {
    }
}
