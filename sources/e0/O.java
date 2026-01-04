package E0;

import R.d;
import java.util.ArrayList;
import java.util.Iterator;

public class O {

    /* renamed from: a  reason: collision with root package name */
    public final S f828a;

    /* renamed from: b  reason: collision with root package name */
    public final N f829b = new N();

    public O(d dVar) {
        S s2 = new S(dVar);
        this.f828a = s2;
    }

    public final synchronized ArrayList a(Class cls) {
        return this.f828a.e(cls);
    }

    public synchronized <Model, Data> void append(Class<Model> cls, Class<Data> cls2, L l2) {
        this.f828a.a(cls, cls2, l2);
        this.f829b.clear();
    }

    public synchronized <Model, Data> void prepend(Class<Model> cls, Class<Data> cls2, L l2) {
        this.f828a.f(cls, cls2, l2);
        this.f829b.clear();
    }

    public synchronized <Model, Data> void remove(Class<Model> cls, Class<Data> cls2) {
        Iterator it = this.f828a.g(cls, cls2).iterator();
        while (it.hasNext()) {
            ((L) it.next()).teardown();
        }
        this.f829b.clear();
    }

    public synchronized <Model, Data> void replace(Class<Model> cls, Class<Data> cls2, L l2) {
        Iterator it = this.f828a.h(cls, cls2, l2).iterator();
        while (it.hasNext()) {
            ((L) it.next()).teardown();
        }
        this.f829b.clear();
    }
}
