package O0;

import java.util.ArrayList;
import x0.n;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1344a = new ArrayList();

    public final synchronized n a(Class cls) {
        int size = this.f1344a.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) this.f1344a.get(i2);
            if (gVar.f1342a.isAssignableFrom(cls)) {
                return gVar.f1343b;
            }
        }
        return null;
    }

    public synchronized <Z> void append(Class<Z> cls, n nVar) {
        this.f1344a.add(new g(cls, nVar));
    }

    public synchronized <Z> void prepend(Class<Z> cls, n nVar) {
        this.f1344a.add(0, new g(cls, nVar));
    }
}
