package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import s.C0702e;
import s.C0709l;

public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0709l f3791a = new C0709l();

    /* renamed from: b  reason: collision with root package name */
    public final C0702e f3792b = new C0702e();

    public final void a(RecyclerView.o oVar, RecyclerView.d.a aVar) {
        C0709l lVar = this.f3791a;
        c0 c0Var = (c0) lVar.getOrDefault(oVar, (Object) null);
        if (c0Var == null) {
            c0Var = c0.a();
            lVar.put(oVar, c0Var);
        }
        c0Var.f3785c = aVar;
        c0Var.f3783a |= 8;
    }

    public final RecyclerView.d.a b(RecyclerView.o oVar, int i2) {
        c0 c0Var;
        RecyclerView.d.a aVar;
        C0709l lVar = this.f3791a;
        int d3 = lVar.d(oVar);
        if (d3 >= 0 && (c0Var = (c0) lVar.j(d3)) != null) {
            int i3 = c0Var.f3783a;
            if ((i3 & i2) != 0) {
                int i4 = i3 & (~i2);
                c0Var.f3783a = i4;
                if (i2 == 4) {
                    aVar = c0Var.f3784b;
                } else if (i2 == 8) {
                    aVar = c0Var.f3785c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i4 & 12) == 0) {
                    lVar.h(d3);
                    c0Var.f3783a = 0;
                    c0Var.f3784b = null;
                    c0Var.f3785c = null;
                    c0.f3782d.a(c0Var);
                }
                return aVar;
            }
        }
        return null;
    }

    public final void c(RecyclerView.o oVar) {
        c0 c0Var = (c0) this.f3791a.getOrDefault(oVar, (Object) null);
        if (c0Var != null) {
            c0Var.f3783a &= -2;
        }
    }

    public final void d(RecyclerView.o oVar) {
        C0702e eVar = this.f3792b;
        int e2 = eVar.e() - 1;
        while (true) {
            if (e2 < 0) {
                break;
            } else if (oVar == eVar.f(e2)) {
                eVar.removeAt(e2);
                break;
            } else {
                e2--;
            }
        }
        c0 c0Var = (c0) this.f3791a.remove(oVar);
        if (c0Var != null) {
            c0Var.f3783a = 0;
            c0Var.f3784b = null;
            c0Var.f3785c = null;
            c0.f3782d.a(c0Var);
        }
    }

    public void onViewDetached(RecyclerView.o oVar) {
        c(oVar);
    }
}
