package O0;

import T0.p;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import s.C0699b;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f1335a = new AtomicReference();

    /* renamed from: b  reason: collision with root package name */
    public final C0699b f1336b = new C0699b();

    public void clear() {
        synchronized (this.f1336b) {
            this.f1336b.clear();
        }
    }

    public void put(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f1336b) {
            this.f1336b.put(new p(cls, cls2, cls3), list);
        }
    }
}
