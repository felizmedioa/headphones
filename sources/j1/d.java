package J1;

import F1.k;
import I1.e;
import K1.i;
import P1.p;
import Q1.l;
import Q1.u;

public final class d extends i {

    /* renamed from: b  reason: collision with root package name */
    public int f1188b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f1189c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1190d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, p pVar, Object obj) {
        super(eVar);
        this.f1189c = pVar;
        this.f1190d = obj;
        l.checkNotNull(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    public final Object h(Object obj) {
        int i2 = this.f1188b;
        if (i2 == 0) {
            this.f1188b = 1;
            k.throwOnFailure(obj);
            p pVar = this.f1189c;
            l.checkNotNull(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            u.a(2, pVar);
            return pVar.f(this.f1190d, this);
        } else if (i2 == 1) {
            this.f1188b = 2;
            k.throwOnFailure(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed");
        }
    }
}
