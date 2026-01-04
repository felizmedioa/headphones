package androidx.lifecycle;

import Q1.l;
import androidx.savedstate.a;

public final class SavedStateHandleController implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final String f3449a;

    /* renamed from: b  reason: collision with root package name */
    public final N f3450b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3451c;

    public SavedStateHandleController(String str, N n2) {
        l.checkNotNullParameter(str, "key");
        l.checkNotNullParameter(n2, "handle");
        this.f3449a = str;
        this.f3450b = n2;
    }

    public final void attachToLifecycle(a aVar, C0302q qVar) {
        l.checkNotNullParameter(aVar, "registry");
        l.checkNotNullParameter(qVar, "lifecycle");
        if (!this.f3451c) {
            this.f3451c = true;
            qVar.addObserver(this);
            aVar.registerSavedStateProvider(this.f3449a, this.f3450b.f3436e);
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        l.checkNotNullParameter(xVar, "source");
        l.checkNotNullParameter(oVar, "event");
        if (oVar == C0300o.ON_DESTROY) {
            this.f3451c = false;
            xVar.getLifecycle().removeObserver(this);
        }
    }
}
