package androidx.lifecycle;

import F1.m;
import I1.e;
import K1.k;
import P1.p;
import Y1.E;
import Y1.k0;
import java.util.concurrent.CancellationException;

/* renamed from: androidx.lifecycle.s  reason: case insensitive filesystem */
public final class C0303s extends k implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f3490e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ LifecycleCoroutineScopeImpl f3491f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0303s(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, e eVar) {
        super(2, eVar);
        this.f3491f = lifecycleCoroutineScopeImpl;
    }

    public final e a(Object obj, e eVar) {
        C0303s sVar = new C0303s(this.f3491f, eVar);
        sVar.f3490e = obj;
        return sVar;
    }

    public final Object f(Object obj, Object obj2) {
        m mVar = m.f942c;
        ((C0303s) a((E) obj, (e) obj2)).h(mVar);
        return mVar;
    }

    public final Object h(Object obj) {
        F1.k.throwOnFailure(obj);
        E e2 = (E) this.f3490e;
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = this.f3491f;
        C0302q qVar = lifecycleCoroutineScopeImpl.f3414a;
        if (qVar.a().compareTo(C0301p.f3485b) >= 0) {
            qVar.addObserver(lifecycleCoroutineScopeImpl);
        } else {
            k0.cancel$default(e2.c(), (CancellationException) null, 1, (Object) null);
        }
        return m.f942c;
    }
}
