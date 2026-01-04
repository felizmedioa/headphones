package G1;

import Q1.f;
import Q1.l;
import R1.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public final class e implements Collection, a {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f959a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f960b;

    public e(Object[] objArr, boolean z2) {
        l.checkNotNullParameter(objArr, "values");
        this.f959a = objArr;
        this.f960b = z2;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        int i2;
        Object[] objArr = this.f959a;
        l.checkNotNullParameter(objArr, "<this>");
        l.checkNotNullParameter(objArr, "<this>");
        if (obj != null) {
            int length = objArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (obj.equals(objArr[i3])) {
                    i2 = i3;
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            int length2 = objArr.length;
            i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                } else if (objArr[i2] == null) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        l.checkNotNullParameter(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        if (this.f959a.length == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        Object[] objArr = this.f959a;
        l.checkNotNullParameter(objArr, "array");
        return new Q1.a(objArr);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.f959a.length;
    }

    public final Object[] toArray() {
        Object[] objArr = this.f959a;
        l.checkNotNullParameter(objArr, "<this>");
        Class<Object[]> cls = Object[].class;
        if (this.f960b && objArr.getClass().equals(cls)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, cls);
        l.checkNotNullExpressionValue(copyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return copyOf;
    }

    public final Object[] toArray(Object[] objArr) {
        l.checkNotNullParameter(objArr, "array");
        return f.b(this, objArr);
    }
}
