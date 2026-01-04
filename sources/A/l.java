package A;

import z.g;
import z.k;

public final class l extends s {
    public void applyToWidget() {
        g gVar = this.f54b;
        int i2 = ((k) gVar).f7848D0;
        h hVar = this.h;
        if (i2 == 1) {
            gVar.setX(hVar.f27g);
        } else {
            gVar.setY(hVar.f27g);
        }
    }

    public final void c() {
        g gVar = this.f54b;
        k kVar = (k) gVar;
        int i2 = kVar.f7845A0;
        int i3 = kVar.f7846B0;
        int i4 = kVar.f7848D0;
        h hVar = this.h;
        if (i4 == 1) {
            if (i2 != -1) {
                hVar.f31l.add(gVar.f7729X.f7738d.h);
                this.f54b.f7729X.f7738d.h.f30k.add(hVar);
                hVar.f26f = i2;
            } else if (i3 != -1) {
                hVar.f31l.add(gVar.f7729X.f7738d.f60i);
                this.f54b.f7729X.f7738d.f60i.f30k.add(hVar);
                hVar.f26f = -i3;
            } else {
                hVar.f22b = true;
                hVar.f31l.add(gVar.f7729X.f7738d.f60i);
                this.f54b.f7729X.f7738d.f60i.f30k.add(hVar);
            }
            k(this.f54b.f7738d.h);
            k(this.f54b.f7738d.f60i);
            return;
        }
        if (i2 != -1) {
            hVar.f31l.add(gVar.f7729X.f7740e.h);
            this.f54b.f7729X.f7740e.h.f30k.add(hVar);
            hVar.f26f = i2;
        } else if (i3 != -1) {
            hVar.f31l.add(gVar.f7729X.f7740e.f60i);
            this.f54b.f7729X.f7740e.f60i.f30k.add(hVar);
            hVar.f26f = -i3;
        } else {
            hVar.f22b = true;
            hVar.f31l.add(gVar.f7729X.f7740e.f60i);
            this.f54b.f7729X.f7740e.f60i.f30k.add(hVar);
        }
        k(this.f54b.f7740e.h);
        k(this.f54b.f7740e.f60i);
    }

    public final void d() {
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
        h hVar = this.h;
        if (hVar.f23c && !hVar.f29j) {
            hVar.resolve((int) ((((float) ((h) hVar.f31l.get(0)).f27g) * ((k) this.f54b).f7850z0) + 0.5f));
        }
    }
}
