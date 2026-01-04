package T0;

import B0.a;
import B0.c;
import B0.d;
import B0.k;
import java.io.File;

public final class j implements k {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1733a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f1734b;

    public /* synthetic */ j(Object obj) {
        this.f1733a = obj;
    }

    public c a() {
        if (((c) this.f1734b) == null) {
            synchronized (this) {
                try {
                    if (((c) this.f1734b) == null) {
                        B0.j jVar = (B0.j) ((a) this.f1733a);
                        File h = jVar.f266b.h();
                        k kVar = null;
                        if (h != null) {
                            if (h.isDirectory() || h.mkdirs()) {
                                kVar = new k(h, jVar.f265a);
                            }
                        }
                        this.f1734b = kVar;
                    }
                    if (((c) this.f1734b) == null) {
                        this.f1734b = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (c) this.f1734b;
    }

    public Object get() {
        if (this.f1734b == null) {
            synchronized (this) {
                try {
                    if (this.f1734b == null) {
                        Object obj = ((k) this.f1733a).get();
                        q.b(obj, "Argument must not be null");
                        this.f1734b = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1734b;
    }
}
