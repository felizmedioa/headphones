package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.w  reason: case insensitive filesystem */
public class C0332w extends RecyclerView.l {

    /* renamed from: i  reason: collision with root package name */
    public final LinearInterpolator f3904i = new LinearInterpolator();

    /* renamed from: j  reason: collision with root package name */
    public final DecelerateInterpolator f3905j = new DecelerateInterpolator();

    /* renamed from: k  reason: collision with root package name */
    public PointF f3906k;

    /* renamed from: l  reason: collision with root package name */
    public final DisplayMetrics f3907l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3908m = false;

    /* renamed from: n  reason: collision with root package name */
    public float f3909n;

    /* renamed from: o  reason: collision with root package name */
    public int f3910o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f3911p = 0;

    public C0332w(Context context) {
        this.f3907l = context.getResources().getDisplayMetrics();
    }

    public static int g(int i2, int i3, int i4, int i5, int i6) {
        if (i6 == -1) {
            return i4 - i2;
        }
        if (i6 == 0) {
            int i7 = i4 - i2;
            if (i7 > 0) {
                return i7;
            }
            int i8 = i5 - i3;
            if (i8 < 0) {
                return i8;
            }
            return 0;
        } else if (i6 == 1) {
            return i5 - i3;
        } else {
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
    }

    public final void c(int i2, int i3, RecyclerView.l.a aVar) {
        if (this.f3672b.f3605m.r() == 0) {
            f();
            return;
        }
        int i4 = this.f3910o;
        int i5 = i4 - i2;
        int i6 = 0;
        if (i4 * i5 <= 0) {
            i5 = 0;
        }
        this.f3910o = i5;
        int i7 = this.f3911p;
        int i8 = i7 - i3;
        if (i7 * i8 > 0) {
            i6 = i8;
        }
        this.f3911p = i6;
        if (i5 == 0 && i6 == 0) {
            PointF a3 = a(this.f3671a);
            if (a3 != null) {
                float f2 = a3.x;
                if (!(f2 == 0.0f && a3.y == 0.0f)) {
                    float f3 = a3.y;
                    float sqrt = (float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)));
                    float f4 = a3.x / sqrt;
                    a3.x = f4;
                    float f5 = a3.y / sqrt;
                    a3.y = f5;
                    this.f3906k = a3;
                    this.f3910o = (int) (f4 * 10000.0f);
                    this.f3911p = (int) (f5 * 10000.0f);
                    aVar.update((int) (((float) this.f3910o) * 1.2f), (int) (((float) this.f3911p) * 1.2f), (int) (((float) k(10000)) * 1.2f), this.f3904i);
                    return;
                }
            }
            aVar.jumpTo(this.f3671a);
            f();
        }
    }

    public final void d() {
        this.f3911p = 0;
        this.f3910o = 0;
        this.f3906k = null;
    }

    public void e(View view, RecyclerView.l.a aVar) {
        int i2;
        int i3;
        int i4;
        PointF pointF = this.f3906k;
        int i5 = 0;
        if (pointF == null || pointF.x == 0.0f) {
            i2 = 0;
        } else if (i4 > 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int h = h(view, i2);
        PointF pointF2 = this.f3906k;
        if (!(pointF2 == null || pointF2.y == 0.0f)) {
            i5 = i3 > 0 ? 1 : -1;
        }
        int i6 = i(view, i5);
        int ceil = (int) Math.ceil(((double) k((int) Math.sqrt((double) ((i6 * i6) + (h * h))))) / 0.3356d);
        if (ceil > 0) {
            aVar.update(-h, -i6, ceil, this.f3905j);
        }
    }

    public int h(View view, int i2) {
        RecyclerView.f fVar = this.f3673c;
        if (fVar == null || !fVar.c()) {
            return 0;
        }
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        return g((view.getLeft() - ((RecyclerView.g) view.getLayoutParams()).f3658b.left) - gVar.leftMargin, view.getRight() + ((RecyclerView.g) view.getLayoutParams()).f3658b.right + gVar.rightMargin, fVar.z(), fVar.f3651o - fVar.A(), i2);
    }

    public int i(View view, int i2) {
        RecyclerView.f fVar = this.f3673c;
        if (fVar == null || !fVar.d()) {
            return 0;
        }
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        return g((view.getTop() - ((RecyclerView.g) view.getLayoutParams()).f3658b.top) - gVar.topMargin, view.getBottom() + ((RecyclerView.g) view.getLayoutParams()).f3658b.bottom + gVar.bottomMargin, fVar.B(), fVar.f3652p - fVar.y(), i2);
    }

    public float j(DisplayMetrics displayMetrics) {
        return 25.0f / ((float) displayMetrics.densityDpi);
    }

    public int k(int i2) {
        float abs = (float) Math.abs(i2);
        if (!this.f3908m) {
            this.f3909n = j(this.f3907l);
            this.f3908m = true;
        }
        return (int) Math.ceil((double) (abs * this.f3909n));
    }
}
