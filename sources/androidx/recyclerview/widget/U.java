package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public abstract class U {
    public static int a(RecyclerView.m mVar, C0335z zVar, View view, View view2, RecyclerView.f fVar, boolean z2) {
        if (fVar.r() == 0 || mVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return Math.abs(RecyclerView.f.C(view) - RecyclerView.f.C(view2)) + 1;
        }
        return Math.min(zVar.l(), zVar.b(view2) - zVar.e(view));
    }

    public static int b(RecyclerView.m mVar, C0335z zVar, View view, View view2, RecyclerView.f fVar, boolean z2, boolean z3) {
        int i2;
        if (fVar.r() == 0 || mVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(RecyclerView.f.C(view), RecyclerView.f.C(view2));
        int max = Math.max(RecyclerView.f.C(view), RecyclerView.f.C(view2));
        if (z3) {
            i2 = Math.max(0, (mVar.b() - max) - 1);
        } else {
            i2 = Math.max(0, min);
        }
        if (!z2) {
            return i2;
        }
        return Math.round((((float) i2) * (((float) Math.abs(zVar.b(view2) - zVar.e(view))) / ((float) (Math.abs(RecyclerView.f.C(view) - RecyclerView.f.C(view2)) + 1)))) + ((float) (zVar.k() - zVar.e(view))));
    }

    public static int c(RecyclerView.m mVar, C0335z zVar, View view, View view2, RecyclerView.f fVar, boolean z2) {
        if (fVar.r() == 0 || mVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return mVar.b();
        }
        return (int) ((((float) (zVar.b(view2) - zVar.e(view))) / ((float) (Math.abs(RecyclerView.f.C(view) - RecyclerView.f.C(view2)) + 1))) * ((float) mVar.b()));
    }
}
