package Y1;

import a2.z;

public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    public static final x0 f2020a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final ThreadLocal f2021b = new ThreadLocal();

    /* JADX WARNING: type inference failed for: r0v0, types: [Y1.x0, java.lang.Object] */
    static {
        new z("ThreadLocalEventLoop");
    }

    public static T a() {
        ThreadLocal threadLocal = f2021b;
        T t2 = (T) threadLocal.get();
        if (t2 != null) {
            return t2;
        }
        C0188e eVar = new C0188e(Thread.currentThread());
        threadLocal.set(eVar);
        return eVar;
    }

    public final void resetEventLoop$kotlinx_coroutines_core() {
        f2021b.set((Object) null);
    }

    public final void setEventLoop$kotlinx_coroutines_core(T t2) {
        f2021b.set(t2);
    }
}
