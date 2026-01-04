package J1;

import F1.k;
import I1.e;
import K1.i;
import P1.l;
import Q1.u;

public final class b extends i {

    /* renamed from: b  reason: collision with root package name */
    public int f1184b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f1185c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar, l lVar) {
        super(eVar);
        this.f1185c = lVar;
        Q1.l.checkNotNull(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    public final Object h(Object obj) {
        int i2 = this.f1184b;
        if (i2 == 0) {
            this.f1184b = 1;
            k.throwOnFailure(obj);
            l lVar = this.f1185c;
            Q1.l.checkNotNull(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
            u.a(1, lVar);
            return lVar.g(this);
        } else if (i2 == 1) {
            this.f1184b = 2;
            k.throwOnFailure(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed");
        }
    }
}
