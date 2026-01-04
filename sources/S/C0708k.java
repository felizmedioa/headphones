package s;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: s.k  reason: case insensitive filesystem */
public final class C0708k implements Collection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0698a f6854a;

    public C0708k(C0698a aVar) {
        this.f6854a = aVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public void clear() {
        this.f6854a.a();
    }

    public final boolean contains(Object obj) {
        if (this.f6854a.f(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        if (this.f6854a.d() == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return new C0704g(this.f6854a, 1);
    }

    public final boolean remove(Object obj) {
        C0698a aVar = this.f6854a;
        int f2 = aVar.f(obj);
        if (f2 < 0) {
            return false;
        }
        aVar.g(f2);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        C0698a aVar = this.f6854a;
        int d3 = aVar.d();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < d3) {
            if (collection.contains(aVar.b(i2, 1))) {
                aVar.g(i2);
                i2--;
                d3--;
                z2 = true;
            }
            i2++;
        }
        return z2;
    }

    public final boolean retainAll(Collection collection) {
        C0698a aVar = this.f6854a;
        int d3 = aVar.d();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < d3) {
            if (!collection.contains(aVar.b(i2, 1))) {
                aVar.g(i2);
                i2--;
                d3--;
                z2 = true;
            }
            i2++;
        }
        return z2;
    }

    public final int size() {
        return this.f6854a.d();
    }

    public final Object[] toArray() {
        C0698a aVar = this.f6854a;
        int d3 = aVar.d();
        Object[] objArr = new Object[d3];
        for (int i2 = 0; i2 < d3; i2++) {
            objArr[i2] = aVar.b(i2, 1);
        }
        return objArr;
    }

    public final Object[] toArray(Object[] objArr) {
        return this.f6854a.j(objArr, 1);
    }
}
