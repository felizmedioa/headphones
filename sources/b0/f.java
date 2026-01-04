package B0;

import T0.s;
import java.util.ArrayDeque;
import w0.C0752e;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayDeque f260a;

    public f(int i2) {
        switch (i2) {
            case 1:
                char[] cArr = s.f1748a;
                this.f260a = new ArrayDeque(0);
                return;
            default:
                this.f260a = new ArrayDeque();
                return;
        }
    }

    public e a() {
        e eVar;
        synchronized (this.f260a) {
            eVar = (e) this.f260a.poll();
        }
        if (eVar == null) {
            return new e();
        }
        return eVar;
    }

    public void b(e eVar) {
        synchronized (this.f260a) {
            try {
                if (this.f260a.size() < 10) {
                    this.f260a.offer(eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void c(C0752e eVar) {
        eVar.clear();
        this.f260a.offer(eVar);
    }
}
