package Q1;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class a implements Iterator, R1.a {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f1493a;

    /* renamed from: b  reason: collision with root package name */
    public int f1494b;

    public a(Object[] objArr) {
        l.checkNotNullParameter(objArr, "array");
        this.f1493a = objArr;
    }

    public final boolean hasNext() {
        if (this.f1494b < this.f1493a.length) {
            return true;
        }
        return false;
    }

    public final Object next() {
        try {
            Object[] objArr = this.f1493a;
            int i2 = this.f1494b;
            this.f1494b = i2 + 1;
            return objArr[i2];
        } catch (ArrayIndexOutOfBoundsException e2) {
            this.f1494b--;
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
