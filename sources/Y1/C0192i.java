package Y1;

import I1.e;
import P1.l;

/* renamed from: Y1.i  reason: case insensitive filesystem */
public interface C0192i extends e {
    void completeResume(Object obj);

    void initCancellability();

    void invokeOnCancellation(l lVar);

    void resume(Object obj, l lVar);

    void resumeUndispatched(C0207y yVar, Object obj);

    void resumeUndispatchedWithException(C0207y yVar, Throwable th);

    /* synthetic */ void resumeWith(Object obj);
}
