package androidx.lifecycle;

import I1.e;
import I1.f;
import I1.k;
import Q1.l;
import Q1.r;
import Y1.C0204v;
import Y1.F;
import Y1.O;
import Y1.k0;
import Y1.v0;
import a2.s;
import c2.c;
import java.util.concurrent.CancellationException;

public final class LifecycleCoroutineScopeImpl extends r implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final C0302q f3414a;

    /* renamed from: b  reason: collision with root package name */
    public final k f3415b;

    public LifecycleCoroutineScopeImpl(C0302q qVar, k kVar) {
        l.checkNotNullParameter(qVar, "lifecycle");
        l.checkNotNullParameter(kVar, "coroutineContext");
        this.f3414a = qVar;
        this.f3415b = kVar;
        if (qVar.a() == C0301p.f3484a) {
            k0.cancel$default(kVar, (CancellationException) null, 1, (Object) null);
        }
    }

    public final k c() {
        return this.f3415b;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        l.checkNotNullParameter(xVar, "source");
        l.checkNotNullParameter(oVar, "event");
        C0302q qVar = this.f3414a;
        if (qVar.a().compareTo(C0301p.f3484a) <= 0) {
            qVar.removeObserver(this);
            k0.cancel$default(this.f3415b, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void register() {
        k kVar;
        c cVar = O.f1946a;
        Z1.c cVar2 = s.f2146a.f2065f;
        C0303s sVar = new C0303s(this, (e) null);
        I1.l lVar = I1.l.f1126a;
        F f2 = F.f1928a;
        Boolean bool = Boolean.FALSE;
        k kVar2 = this.f3415b;
        C0204v vVar = C0204v.f2017d;
        boolean booleanValue = ((Boolean) kVar2.h(bool, vVar)).booleanValue();
        boolean booleanValue2 = ((Boolean) cVar2.h(bool, vVar)).booleanValue();
        if (booleanValue || booleanValue2) {
            r rVar = new r();
            rVar.f1509a = cVar2;
            k kVar3 = (k) kVar2.h(lVar, new C0204v(2, 2));
            if (booleanValue2) {
                rVar.f1509a = ((k) rVar.f1509a).h(lVar, C0204v.f2016c);
            }
            kVar = kVar3.g((k) rVar.f1509a);
        } else {
            kVar = kVar2.g(cVar2);
        }
        c cVar3 = O.f1946a;
        if (kVar != cVar3 && kVar.b(f.f1125a) == null) {
            kVar = kVar.g(cVar3);
        }
        v0 v0Var = new v0(kVar, true);
        v0Var.start(f2, v0Var, sVar);
    }
}
