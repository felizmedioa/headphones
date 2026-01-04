package J1;

import I1.k;
import K1.c;
import P1.p;
import Q1.l;
import Q1.u;

public final class e extends c {

    /* renamed from: d  reason: collision with root package name */
    public int f1191d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ p f1192e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f1193f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(I1.e eVar, k kVar, p pVar, Object obj) {
        super(eVar, kVar);
        this.f1192e = pVar;
        this.f1193f = obj;
        l.checkNotNull(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    public final Object h(Object obj) {
        int i2 = this.f1191d;
        if (i2 == 0) {
            this.f1191d = 1;
            F1.k.throwOnFailure(obj);
            p pVar = this.f1192e;
            l.checkNotNull(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            u.a(2, pVar);
            return pVar.f(this.f1193f, this);
        } else if (i2 == 1) {
            this.f1191d = 2;
            F1.k.throwOnFailure(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed");
        }
    }
}
