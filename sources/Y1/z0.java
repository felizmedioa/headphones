package Y1;

import I1.k;

public final class z0 extends C0207y {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f2025c = 0;

    static {
        new C0207y();
    }

    public void dispatch(k kVar, Runnable runnable) {
        if (((D0) kVar.b(D0.f1927b)) == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
