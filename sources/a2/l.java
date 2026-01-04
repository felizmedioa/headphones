package a2;

public class l extends n {
    public final /* synthetic */ <T extends n> void forEach(P1.l lVar) {
        Object j2 = j();
        Q1.l.checkNotNull(j2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        for (n nVar = (n) j2; !Q1.l.a(nVar, this); nVar = nVar.k()) {
            Q1.l.reifiedOperationMarker(3, "T");
            if (nVar instanceof n) {
                lVar.g(nVar);
            }
        }
    }

    public final boolean m() {
        return false;
    }

    public final void validate$kotlinx_coroutines_core() {
        Object j2 = j();
        Q1.l.checkNotNull(j2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        n nVar = (n) j2;
        l lVar = this;
        while (!Q1.l.a(nVar, this)) {
            n k2 = nVar.k();
            nVar.validateNode$kotlinx_coroutines_core(lVar, k2);
            lVar = nVar;
            nVar = k2;
        }
        Object j3 = j();
        Q1.l.checkNotNull(j3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        validateNode$kotlinx_coroutines_core(lVar, (n) j3);
    }
}
