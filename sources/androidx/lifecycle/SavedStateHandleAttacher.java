package androidx.lifecycle;

import Q1.l;

public final class SavedStateHandleAttacher implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final Q f3448a;

    public SavedStateHandleAttacher(Q q2) {
        l.checkNotNullParameter(q2, "provider");
        this.f3448a = q2;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        l.checkNotNullParameter(xVar, "source");
        l.checkNotNullParameter(oVar, "event");
        if (oVar == C0300o.ON_CREATE) {
            xVar.getLifecycle().removeObserver(this);
            this.f3448a.performRestore();
            return;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + oVar).toString());
    }
}
