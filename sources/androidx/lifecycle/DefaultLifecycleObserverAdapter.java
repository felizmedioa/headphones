package androidx.lifecycle;

import Q1.l;

public final class DefaultLifecycleObserverAdapter implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final C0291f f3400a;

    /* renamed from: b  reason: collision with root package name */
    public final C0306v f3401b;

    public DefaultLifecycleObserverAdapter(C0291f fVar, C0306v vVar) {
        l.checkNotNullParameter(fVar, "defaultLifecycleObserver");
        this.f3400a = fVar;
        this.f3401b = vVar;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        l.checkNotNullParameter(xVar, "source");
        l.checkNotNullParameter(oVar, "event");
        int i2 = C0292g.f3482a[oVar.ordinal()];
        C0291f fVar = this.f3400a;
        switch (i2) {
            case 1:
                fVar.onCreate(xVar);
                break;
            case 2:
                fVar.onStart(xVar);
                break;
            case 3:
                fVar.onResume(xVar);
                break;
            case 4:
                fVar.onPause(xVar);
                break;
            case 5:
                fVar.onStop(xVar);
                break;
            case 6:
                fVar.onDestroy(xVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        C0306v vVar = this.f3401b;
        if (vVar != null) {
            vVar.onStateChanged(xVar, oVar);
        }
    }
}
