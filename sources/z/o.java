package z;

import u.f;

public class o extends p {
    public void addToSolver(f fVar, boolean z2) {
        super.addToSolver(fVar, z2);
        if (this.f7851A0 > 0) {
            g gVar = this.f7852z0[0];
            gVar.resetAllConstraints();
            C0820d dVar = C0820d.f7686a;
            gVar.connect(dVar, (g) this, dVar);
            C0820d dVar2 = C0820d.f7688c;
            gVar.connect(dVar2, (g) this, dVar2);
            C0820d dVar3 = C0820d.f7687b;
            gVar.connect(dVar3, (g) this, dVar3);
            C0820d dVar4 = C0820d.f7689d;
            gVar.connect(dVar4, (g) this, dVar4);
        }
    }

    public void measure(int i2, int i3, int i4, int i5) {
        int i6 = this.f7858F0 + this.f7859G0;
        int i7 = this.f7854B0 + this.f7855C0;
        boolean z2 = false;
        if (this.f7851A0 > 0) {
            i6 += this.f7852z0[0].k();
            i7 += this.f7852z0[0].f();
        }
        int max = Math.max(this.f7746h0, i6);
        int max2 = Math.max(this.f7748i0, i7);
        if (i2 != 1073741824) {
            if (i2 == Integer.MIN_VALUE) {
                i3 = Math.min(max, i3);
            } else if (i2 == 0) {
                i3 = max;
            } else {
                i3 = 0;
            }
        }
        if (i4 != 1073741824) {
            if (i4 == Integer.MIN_VALUE) {
                i5 = Math.min(max2, i5);
            } else if (i4 == 0) {
                i5 = max2;
            } else {
                i5 = 0;
            }
        }
        setMeasure(i3, i5);
        setWidth(i3);
        setHeight(i5);
        if (this.f7851A0 > 0) {
            z2 = true;
        }
        this.f7860H0 = z2;
    }
}
