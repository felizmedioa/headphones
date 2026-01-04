package G1;

import R1.a;
import java.util.Iterator;

public abstract class r implements Iterator, a {
    public abstract int a();

    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
