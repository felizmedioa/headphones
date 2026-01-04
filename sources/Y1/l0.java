package Y1;

import Q1.l;

public abstract class l0 extends C0202t implements P, C0181a0 {

    /* renamed from: d  reason: collision with root package name */
    public m0 f1979d;

    public final boolean a() {
        return true;
    }

    public void dispose() {
        n().removeNode$kotlinx_coroutines_core(this);
    }

    public final r0 e() {
        return null;
    }

    public final m0 n() {
        m0 m0Var = this.f1979d;
        if (m0Var != null) {
            return m0Var;
        }
        l.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public final void setJob(m0 m0Var) {
        this.f1979d = m0Var;
    }

    public final String toString() {
        return getClass().getSimpleName() + '@' + H.t(this) + "[job@" + H.t(n()) + ']';
    }
}
