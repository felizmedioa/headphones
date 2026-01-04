package z0;

import P0.h;
import T0.i;

public final class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final h f8021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y f8022b;

    public u(y yVar, h hVar) {
        this.f8022b = yVar;
        this.f8021a = hVar;
    }

    public void run() {
        h hVar = this.f8021a;
        hVar.f1411c.throwIfRecycled();
        synchronized (hVar.f1412d) {
            synchronized (this.f8022b) {
                try {
                    x xVar = this.f8022b.f8029a;
                    h hVar2 = this.f8021a;
                    xVar.getClass();
                    if (xVar.f8027a.contains(new w(hVar2, i.f1732b))) {
                        y yVar = this.f8022b;
                        h hVar3 = this.f8021a;
                        yVar.getClass();
                        hVar3.onLoadFailed(yVar.f8044q);
                    }
                    this.f8022b.c();
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }
}
