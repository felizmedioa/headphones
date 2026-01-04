package Y1;

import F1.m;
import I1.e;
import K1.j;
import P1.p;
import W1.f;
import a2.l;

public final class o0 extends j implements p {

    /* renamed from: c  reason: collision with root package name */
    public l f1994c;

    /* renamed from: d  reason: collision with root package name */
    public C0198o f1995d;

    /* renamed from: e  reason: collision with root package name */
    public int f1996e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f1997f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ m0 f1998g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0(m0 m0Var, e eVar) {
        super(2, eVar);
        this.f1998g = m0Var;
    }

    public final e a(Object obj, e eVar) {
        o0 o0Var = new o0(this.f1998g, eVar);
        o0Var.f1997f = obj;
        return o0Var;
    }

    public final Object f(Object obj, Object obj2) {
        return ((o0) a((f) obj, (e) obj2)).h(m.f942c);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(java.lang.Object r6) {
        /*
            r5 = this;
            J1.a r0 = J1.a.f1182a
            int r1 = r5.f1996e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0024
            if (r1 == r3) goto L_0x0020
            if (r1 != r2) goto L_0x0018
            Y1.o r1 = r5.f1995d
            a2.l r3 = r5.f1994c
            java.lang.Object r4 = r5.f1997f
            W1.f r4 = (W1.f) r4
            F1.k.throwOnFailure(r6)
            goto L_0x0077
        L_0x0018:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0020:
            F1.k.throwOnFailure(r6)
            goto L_0x007c
        L_0x0024:
            F1.k.throwOnFailure(r6)
            java.lang.Object r6 = r5.f1997f
            W1.f r6 = (W1.f) r6
            Y1.m0 r1 = r5.f1998g
            java.lang.Object r1 = r1.v()
            boolean r4 = r1 instanceof Y1.C0198o
            if (r4 == 0) goto L_0x003f
            Y1.o r1 = (Y1.C0198o) r1
            Y1.p r1 = r1.f1993e
            r5.f1996e = r3
            r6.a(r1, r5)
            return r0
        L_0x003f:
            boolean r3 = r1 instanceof Y1.C0181a0
            if (r3 == 0) goto L_0x007c
            Y1.a0 r1 = (Y1.C0181a0) r1
            Y1.r0 r1 = r1.e()
            if (r1 == 0) goto L_0x007c
            java.lang.Object r3 = r1.j()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            Q1.l.checkNotNull(r3, r4)
            a2.n r3 = (a2.n) r3
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L_0x005a:
            boolean r6 = Q1.l.a(r1, r3)
            if (r6 != 0) goto L_0x007c
            boolean r6 = r1 instanceof Y1.C0198o
            if (r6 == 0) goto L_0x0077
            r6 = r1
            Y1.o r6 = (Y1.C0198o) r6
            Y1.p r6 = r6.f1993e
            r5.f1997f = r4
            r5.f1994c = r3
            Y1.o r1 = (Y1.C0198o) r1
            r5.f1995d = r1
            r5.f1996e = r2
            r4.a(r6, r5)
            return r0
        L_0x0077:
            a2.n r1 = r1.k()
            goto L_0x005a
        L_0x007c:
            F1.m r6 = F1.m.f942c
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.o0.h(java.lang.Object):java.lang.Object");
    }
}
