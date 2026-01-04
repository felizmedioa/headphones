package androidx.fragment.app;

import O.e;
import android.util.Log;
import android.view.View;

public final class J0 extends L0 {
    public final t0 h;

    public J0(int i2, int i3, t0 t0Var, e eVar) {
        super(i2, i3, t0Var.f3337c, eVar);
        this.h = t0Var;
    }

    public final void c() {
        float f2;
        int i2 = this.f3205b;
        t0 t0Var = this.h;
        if (i2 == 2) {
            D d3 = t0Var.f3337c;
            View findFocus = d3.f3082I.findFocus();
            if (findFocus != null) {
                d3.c().f3071t = findFocus;
                if (FragmentManager.F(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + d3);
                }
            }
            View r2 = this.f3206c.r();
            if (r2.getParent() == null) {
                t0Var.b();
                r2.setAlpha(0.0f);
            }
            if (r2.getAlpha() == 0.0f && r2.getVisibility() == 0) {
                r2.setVisibility(4);
            }
            C c3 = d3.f3085L;
            if (c3 == null) {
                f2 = 1.0f;
            } else {
                f2 = c3.f3070s;
            }
            r2.setAlpha(f2);
        } else if (i2 == 3) {
            D d4 = t0Var.f3337c;
            View r3 = d4.r();
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "Clearing focus " + r3.findFocus() + " on view " + r3 + " for Fragment " + d4);
            }
            r3.clearFocus();
        }
    }

    public void complete() {
        super.complete();
        this.h.k();
    }
}
