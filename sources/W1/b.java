package W1;

import P1.l;
import R1.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class b implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public Object f1826a;

    /* renamed from: b  reason: collision with root package name */
    public int f1827b = -2;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f1828c;

    public b(c cVar) {
        this.f1828c = cVar;
    }

    public final void a() {
        Object obj;
        int i2;
        int i3 = this.f1827b;
        c cVar = this.f1828c;
        if (i3 == -2) {
            obj = cVar.f1829a.b();
        } else {
            l lVar = cVar.f1830b;
            Object obj2 = this.f1826a;
            Q1.l.checkNotNull(obj2);
            obj = lVar.g(obj2);
        }
        this.f1826a = obj;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        this.f1827b = i2;
    }

    public final boolean hasNext() {
        if (this.f1827b < 0) {
            a();
        }
        if (this.f1827b == 1) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (this.f1827b < 0) {
            a();
        }
        if (this.f1827b != 0) {
            Object obj = this.f1826a;
            Q1.l.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f1827b = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setNextItem(Object obj) {
        this.f1826a = obj;
    }

    public final void setNextState(int i2) {
        this.f1827b = i2;
    }
}
