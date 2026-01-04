package A0;

import T0.s;
import java.util.ArrayDeque;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayDeque f62a = new ArrayDeque(20);

    public c() {
        char[] cArr = s.f1748a;
    }

    public void offer(r rVar) {
        ArrayDeque arrayDeque = this.f62a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(rVar);
        }
    }
}
