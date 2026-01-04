package c2;

import I1.k;
import Y1.C0207y;

public final class m extends C0207y {

    /* renamed from: c  reason: collision with root package name */
    public static final m f4140c = new C0207y();

    public void dispatch(k kVar, Runnable runnable) {
        c.h.dispatchWithContext$kotlinx_coroutines_core(runnable, l.h, false);
    }

    public void dispatchYield(k kVar, Runnable runnable) {
        c.h.dispatchWithContext$kotlinx_coroutines_core(runnable, l.h, true);
    }
}
