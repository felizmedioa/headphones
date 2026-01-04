package O0;

import java.util.ArrayList;
import x0.C0785c;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1330a = new ArrayList();

    public synchronized <T> void append(Class<T> cls, C0785c cVar) {
        this.f1330a.add(new a(cls, cVar));
    }

    public synchronized <T> void prepend(Class<T> cls, C0785c cVar) {
        this.f1330a.add(0, new a(cls, cVar));
    }
}
