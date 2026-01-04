package O0;

import M0.h;
import T0.p;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import s.C0699b;
import z0.C0829G;
import z0.o;

public class d {

    /* renamed from: c  reason: collision with root package name */
    public static final C0829G f1332c = new C0829G(Object.class, Object.class, Object.class, Collections.singletonList(new o(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new h(), (R.d) null)), (R.d) null);

    /* renamed from: a  reason: collision with root package name */
    public final C0699b f1333a = new C0699b();

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f1334b = new AtomicReference();

    public void put(Class<?> cls, Class<?> cls2, Class<?> cls3, C0829G g2) {
        synchronized (this.f1333a) {
            C0699b bVar = this.f1333a;
            p pVar = new p(cls, cls2, cls3);
            if (g2 == null) {
                g2 = f1332c;
            }
            bVar.put(pVar, g2);
        }
    }
}
