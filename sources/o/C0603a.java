package o;

/* renamed from: o.a  reason: case insensitive filesystem */
public final class C0603a extends C0607e {

    /* renamed from: c  reason: collision with root package name */
    public static volatile C0603a f6367c;

    /* renamed from: a  reason: collision with root package name */
    public C0607e f6368a;

    /* renamed from: b  reason: collision with root package name */
    public final C0606d f6369b;

    public C0603a() {
        C0606d dVar = new C0606d();
        this.f6369b = dVar;
        this.f6368a = dVar;
    }

    public static C0603a b() {
        if (f6367c != null) {
            return f6367c;
        }
        synchronized (C0603a.class) {
            try {
                if (f6367c == null) {
                    f6367c = new C0603a();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f6367c;
    }

    public final boolean a() {
        return this.f6368a.a();
    }

    public void executeOnDiskIO(Runnable runnable) {
        this.f6368a.executeOnDiskIO(runnable);
    }

    public void postToMainThread(Runnable runnable) {
        this.f6368a.postToMainThread(runnable);
    }

    public void setDelegate(C0607e eVar) {
        if (eVar == null) {
            eVar = this.f6369b;
        }
        this.f6368a = eVar;
    }
}
