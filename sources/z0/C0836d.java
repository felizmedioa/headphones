package z0;

import C0.b;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import x0.C0789g;

/* renamed from: z0.d  reason: case insensitive filesystem */
public final class C0836d {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7928a;

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f7929b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f7930c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final ReferenceQueue f7931d = new ReferenceQueue();

    /* renamed from: e  reason: collision with root package name */
    public t f7932e;

    /* renamed from: f  reason: collision with root package name */
    public volatile boolean f7933f;

    public C0836d(boolean z2) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new b(2));
        this.f7928a = z2;
        this.f7929b = newSingleThreadExecutor;
        newSingleThreadExecutor.execute(new C0834b(this));
    }

    public final synchronized void a(C0789g gVar, C0825C c3) {
        C0835c cVar = (C0835c) this.f7930c.put(gVar, new C0835c(gVar, c3, this.f7931d, this.f7928a));
        if (cVar != null) {
            cVar.f7927c = null;
            cVar.clear();
        }
    }

    public final void b(C0835c cVar) {
        synchronized (this) {
            try {
                this.f7930c.remove(cVar.f7925a);
                if (cVar.f7926b) {
                    C0831I i2 = cVar.f7927c;
                    if (i2 != null) {
                        this.f7932e.onResourceReleased(cVar.f7925a, new C0825C(i2, true, false, cVar.f7925a, this.f7932e));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
