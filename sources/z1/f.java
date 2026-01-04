package Z1;

import Y1.C0192i;
import Y1.O;
import a2.s;
import android.view.Choreographer;
import c2.c;

public final /* synthetic */ class f implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0192i f2070a;

    public /* synthetic */ f(C0192i iVar) {
        this.f2070a = iVar;
    }

    public final void doFrame(long j2) {
        c cVar = O.f1946a;
        this.f2070a.resumeUndispatched(s.f2146a, Long.valueOf(j2));
    }
}
