package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public class B extends Y {

    /* renamed from: c  reason: collision with root package name */
    public C0334y f3506c;

    /* renamed from: d  reason: collision with root package name */
    public C0333x f3507d;

    public static int g(View view, C0335z zVar) {
        return ((zVar.c(view) / 2) + zVar.e(view)) - ((zVar.l() / 2) + zVar.k());
    }

    public static View h(RecyclerView.f fVar, C0335z zVar) {
        int r2 = fVar.r();
        View view = null;
        if (r2 == 0) {
            return null;
        }
        int l2 = (zVar.l() / 2) + zVar.k();
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < r2; i3++) {
            View q2 = fVar.q(i3);
            int abs = Math.abs(((zVar.c(q2) / 2) + zVar.e(q2)) - l2);
            if (abs < i2) {
                view = q2;
                i2 = abs;
            }
        }
        return view;
    }

    public final int[] b(RecyclerView.f fVar, View view) {
        int[] iArr = new int[2];
        if (fVar.c()) {
            iArr[0] = g(view, i(fVar));
        } else {
            iArr[0] = 0;
        }
        if (fVar.d()) {
            iArr[1] = g(view, j(fVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final C0332w c(RecyclerView.f fVar) {
        if (!(fVar instanceof Q)) {
            return null;
        }
        return new A(this, this.f3766a.getContext());
    }

    public View d(RecyclerView.f fVar) {
        if (fVar.d()) {
            return h(fVar, j(fVar));
        }
        if (fVar.c()) {
            return h(fVar, i(fVar));
        }
        return null;
    }

    public final int e(RecyclerView.f fVar, int i2, int i3) {
        C0335z zVar;
        boolean z2;
        PointF a3;
        int w2 = fVar.w();
        if (w2 != 0) {
            View view = null;
            if (fVar.d()) {
                zVar = j(fVar);
            } else if (fVar.c()) {
                zVar = i(fVar);
            } else {
                zVar = null;
            }
            if (zVar != null) {
                int r2 = fVar.r();
                boolean z3 = false;
                View view2 = null;
                int i4 = Integer.MIN_VALUE;
                int i5 = Integer.MAX_VALUE;
                for (int i6 = 0; i6 < r2; i6++) {
                    View q2 = fVar.q(i6);
                    if (q2 != null) {
                        int g2 = g(q2, zVar);
                        if (g2 <= 0 && g2 > i4) {
                            view2 = q2;
                            i4 = g2;
                        }
                        if (g2 >= 0 && g2 < i5) {
                            view = q2;
                            i5 = g2;
                        }
                    }
                }
                int i7 = 1;
                if (!fVar.c() ? i3 <= 0 : i2 <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 && view != null) {
                    return RecyclerView.f.C(view);
                }
                if (!z2 && view2 != null) {
                    return RecyclerView.f.C(view2);
                }
                if (z2) {
                    view = view2;
                }
                if (view != null) {
                    int C2 = RecyclerView.f.C(view);
                    int w3 = fVar.w();
                    if ((fVar instanceof Q) && (a3 = ((Q) fVar).a(w3 - 1)) != null && (a3.x < 0.0f || a3.y < 0.0f)) {
                        z3 = true;
                    }
                    if (z3 == z2) {
                        i7 = -1;
                    }
                    int i8 = C2 + i7;
                    if (i8 < 0 || i8 >= w2) {
                        return -1;
                    }
                    return i8;
                }
            }
        }
        return -1;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.recyclerview.widget.x, androidx.recyclerview.widget.z] */
    public final C0335z i(RecyclerView.f fVar) {
        C0333x xVar = this.f3507d;
        if (xVar == null || xVar.f3912a != fVar) {
            this.f3507d = new C0335z(fVar);
        }
        return this.f3507d;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.recyclerview.widget.y, androidx.recyclerview.widget.z] */
    public final C0335z j(RecyclerView.f fVar) {
        C0334y yVar = this.f3506c;
        if (yVar == null || yVar.f3912a != fVar) {
            this.f3506c = new C0335z(fVar);
        }
        return this.f3506c;
    }
}
