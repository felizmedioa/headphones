package A;

import java.util.Iterator;
import z.C0817a;
import z.g;

public final class m extends s {
    public void applyToWidget() {
        g gVar = this.f54b;
        if (gVar instanceof C0817a) {
            int i2 = ((C0817a) gVar).f7666B0;
            h hVar = this.h;
            if (i2 == 0 || i2 == 1) {
                gVar.setX(hVar.f27g);
            } else {
                gVar.setY(hVar.f27g);
            }
        }
    }

    public final void c() {
        g gVar = this.f54b;
        if (gVar instanceof C0817a) {
            h hVar = this.h;
            hVar.f22b = true;
            C0817a aVar = (C0817a) gVar;
            int i2 = aVar.f7666B0;
            boolean z2 = aVar.f7667C0;
            int i3 = 0;
            if (i2 == 0) {
                hVar.f25e = 4;
                while (i3 < aVar.f7851A0) {
                    g gVar2 = aVar.f7852z0[i3];
                    if (z2 || gVar2.f7756m0 != 8) {
                        h hVar2 = gVar2.f7738d.h;
                        hVar2.f30k.add(hVar);
                        hVar.f31l.add(hVar2);
                    }
                    i3++;
                }
                k(this.f54b.f7738d.h);
                k(this.f54b.f7738d.f60i);
            } else if (i2 == 1) {
                hVar.f25e = 5;
                while (i3 < aVar.f7851A0) {
                    g gVar3 = aVar.f7852z0[i3];
                    if (z2 || gVar3.f7756m0 != 8) {
                        h hVar3 = gVar3.f7738d.f60i;
                        hVar3.f30k.add(hVar);
                        hVar.f31l.add(hVar3);
                    }
                    i3++;
                }
                k(this.f54b.f7738d.h);
                k(this.f54b.f7738d.f60i);
            } else if (i2 == 2) {
                hVar.f25e = 6;
                while (i3 < aVar.f7851A0) {
                    g gVar4 = aVar.f7852z0[i3];
                    if (z2 || gVar4.f7756m0 != 8) {
                        h hVar4 = gVar4.f7740e.h;
                        hVar4.f30k.add(hVar);
                        hVar.f31l.add(hVar4);
                    }
                    i3++;
                }
                k(this.f54b.f7740e.h);
                k(this.f54b.f7740e.f60i);
            } else if (i2 == 3) {
                hVar.f25e = 7;
                while (i3 < aVar.f7851A0) {
                    g gVar5 = aVar.f7852z0[i3];
                    if (z2 || gVar5.f7756m0 != 8) {
                        h hVar5 = gVar5.f7740e.f60i;
                        hVar5.f30k.add(hVar);
                        hVar.f31l.add(hVar5);
                    }
                    i3++;
                }
                k(this.f54b.f7740e.h);
                k(this.f54b.f7740e.f60i);
            }
        }
    }

    public final void d() {
        this.f55c = null;
        this.h.clear();
    }

    public final boolean i() {
        return false;
    }

    public final void k(h hVar) {
        h hVar2 = this.h;
        hVar2.f30k.add(hVar);
        hVar.f31l.add(hVar2);
    }

    public void update(e eVar) {
        C0817a aVar = (C0817a) this.f54b;
        int i2 = aVar.f7666B0;
        h hVar = this.h;
        Iterator it = hVar.f31l.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            int i5 = ((h) it.next()).f27g;
            if (i4 == -1 || i5 < i4) {
                i4 = i5;
            }
            if (i3 < i5) {
                i3 = i5;
            }
        }
        if (i2 == 0 || i2 == 2) {
            hVar.resolve(i4 + aVar.f7668D0);
        } else {
            hVar.resolve(i3 + aVar.f7668D0);
        }
    }
}
