package androidx.lifecycle;

import Q1.l;
import androidx.savedstate.a;

public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0302q f3412a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f3413b;

    public LegacySavedStateHandleController$tryToAddRecreator$1(a aVar, C0302q qVar) {
        this.f3412a = qVar;
        this.f3413b = aVar;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        l.checkNotNullParameter(xVar, "source");
        l.checkNotNullParameter(oVar, "event");
        if (oVar == C0300o.ON_START) {
            this.f3412a.removeObserver(this);
            this.f3413b.runOnNextRecreation(C0296k.class);
        }
    }
}
