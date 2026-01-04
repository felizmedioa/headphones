package A;

import java.util.Iterator;

public class i extends h {

    /* renamed from: m  reason: collision with root package name */
    public int f32m;

    public i(s sVar) {
        super(sVar);
        if (sVar instanceof n) {
            this.f25e = 2;
        } else {
            this.f25e = 3;
        }
    }

    public void resolve(int i2) {
        if (!this.f29j) {
            this.f29j = true;
            this.f27g = i2;
            Iterator it = this.f30k.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                eVar.update(eVar);
            }
        }
    }
}
