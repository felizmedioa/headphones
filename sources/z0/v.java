package z0;

import P0.h;
import T0.i;

public final class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final h f8023a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y f8024b;

    public v(y yVar, h hVar) {
        this.f8024b = yVar;
        this.f8023a = hVar;
    }

    public void run() {
        h hVar = this.f8023a;
        hVar.f1411c.throwIfRecycled();
        synchronized (hVar.f1412d) {
            synchronized (this.f8024b) {
                try {
                    x xVar = this.f8024b.f8029a;
                    h hVar2 = this.f8023a;
                    xVar.getClass();
                    if (xVar.f8027a.contains(new w(hVar2, i.f1732b))) {
                        this.f8024b.f8046s.a();
                        y yVar = this.f8024b;
                        h hVar3 = this.f8023a;
                        yVar.getClass();
                        hVar3.onResourceReady(yVar.f8046s, yVar.f8042o, yVar.f8049v);
                        this.f8024b.i(this.f8023a);
                    }
                    this.f8024b.c();
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }
}
