package J1;

import I1.e;
import I1.k;
import P1.l;
import Q1.u;

public final class c extends K1.c {

    /* renamed from: d  reason: collision with root package name */
    public int f1186d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ l f1187e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, k kVar, l lVar) {
        super(eVar, kVar);
        this.f1187e = lVar;
        Q1.l.checkNotNull(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    public final Object h(Object obj) {
        int i2 = this.f1186d;
        if (i2 == 0) {
            this.f1186d = 1;
            F1.k.throwOnFailure(obj);
            l lVar = this.f1187e;
            Q1.l.checkNotNull(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
            u.a(1, lVar);
            return lVar.g(this);
        } else if (i2 == 1) {
            this.f1186d = 2;
            F1.k.throwOnFailure(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed");
        }
    }
}
