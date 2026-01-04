package s;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: s.i  reason: case insensitive filesystem */
public final class C0706i implements Set {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0698a f6849a;

    public C0706i(C0698a aVar) {
        this.f6849a = aVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public void clear() {
        this.f6849a.a();
    }

    public final boolean contains(Object obj) {
        if (this.f6849a.e(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        Map c3 = this.f6849a.c();
        for (Object containsKey : collection) {
            if (!c3.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return C0698a.h(this, obj);
    }

    public final int hashCode() {
        int i2;
        C0698a aVar = this.f6849a;
        int i3 = 0;
        for (int d3 = aVar.d() - 1; d3 >= 0; d3--) {
            Object b3 = aVar.b(d3, 0);
            if (b3 == null) {
                i2 = 0;
            } else {
                i2 = b3.hashCode();
            }
            i3 += i2;
        }
        return i3;
    }

    public final boolean isEmpty() {
        if (this.f6849a.d() == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return new C0704g(this.f6849a, 0);
    }

    public final boolean remove(Object obj) {
        C0698a aVar = this.f6849a;
        int e2 = aVar.e(obj);
        if (e2 < 0) {
            return false;
        }
        aVar.g(e2);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        Map c3 = this.f6849a.c();
        int size = c3.size();
        for (Object remove : collection) {
            c3.remove(remove);
        }
        if (size != c3.size()) {
            return true;
        }
        return false;
    }

    public final boolean retainAll(Collection collection) {
        return C0698a.i(this.f6849a.c(), collection);
    }

    public final int size() {
        return this.f6849a.d();
    }

    public final Object[] toArray(Object[] objArr) {
        return this.f6849a.j(objArr, 0);
    }

    public final Object[] toArray() {
        C0698a aVar = this.f6849a;
        int d3 = aVar.d();
        Object[] objArr = new Object[d3];
        for (int i2 = 0; i2 < d3; i2++) {
            objArr[i2] = aVar.b(i2, 0);
        }
        return objArr;
    }
}
