package z;

import java.util.ArrayList;
import u.d;

public class q extends g {

    /* renamed from: z0  reason: collision with root package name */
    public ArrayList f7865z0 = new ArrayList();

    public q() {
    }

    public void add(g gVar) {
        this.f7865z0.add(gVar);
        g gVar2 = gVar.f7729X;
        if (gVar2 != null) {
            ((q) gVar2).remove(gVar);
        }
        gVar.setParent(this);
    }

    public void layout() {
        ArrayList arrayList = this.f7865z0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                g gVar = (g) this.f7865z0.get(i2);
                if (gVar instanceof q) {
                    ((q) gVar).layout();
                }
            }
        }
    }

    public void remove(g gVar) {
        this.f7865z0.remove(gVar);
        gVar.reset();
    }

    public void removeAllChildren() {
        this.f7865z0.clear();
    }

    public void reset() {
        this.f7865z0.clear();
        super.reset();
    }

    public void resetSolverVariables(d dVar) {
        super.resetSolverVariables(dVar);
        int size = this.f7865z0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((g) this.f7865z0.get(i2)).resetSolverVariables(dVar);
        }
    }

    public void setOffset(int i2, int i3) {
        super.setOffset(i2, i3);
        int size = this.f7865z0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((g) this.f7865z0.get(i4)).setOffset(this.f7737c0 + this.f7741e0, this.f7739d0 + this.f7743f0);
        }
    }

    public q(int i2, int i3, int i4, int i5) {
        super(i2, i3, i4, i5);
    }

    public q(int i2, int i3) {
        super(i2, i3);
    }

    public void add(g... gVarArr) {
        for (g add : gVarArr) {
            add(add);
        }
    }
}
