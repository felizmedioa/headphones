package x1;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.d;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: x1.a  reason: case insensitive filesystem */
public final class C0793a extends d {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f7599b;

    /* renamed from: c  reason: collision with root package name */
    public final SideSheetBehavior f7600c;

    public /* synthetic */ C0793a(SideSheetBehavior sideSheetBehavior, int i2) {
        this.f7599b = i2;
        this.f7600c = sideSheetBehavior;
    }

    public final int A() {
        switch (this.f7599b) {
            case 0:
                return -this.f7600c.f4780l;
            default:
                return x();
        }
    }

    public final int B(View view) {
        switch (this.f7599b) {
            case 0:
                return view.getRight() + this.f7600c.f4783o;
            default:
                return view.getLeft() - this.f7600c.f4783o;
        }
    }

    public final int C(CoordinatorLayout coordinatorLayout) {
        switch (this.f7599b) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    public final int D() {
        switch (this.f7599b) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    public final boolean H(float f2) {
        switch (this.f7599b) {
            case 0:
                return f2 > 0.0f;
            default:
                return f2 < 0.0f;
        }
    }

    public final boolean J(View view) {
        switch (this.f7599b) {
            case 0:
                if (view.getRight() < (x() - y()) / 2) {
                    return true;
                }
                return false;
            default:
                if (view.getLeft() > (x() + this.f7600c.f4781m) / 2) {
                    return true;
                }
                return false;
        }
    }

    public final boolean K(float f2, float f3) {
        switch (this.f7599b) {
            case 0:
                if (Math.abs(f2) > Math.abs(f3)) {
                    float abs = Math.abs(f2);
                    this.f7600c.getClass();
                    if (abs > ((float) 500)) {
                        return true;
                    }
                }
                return false;
            default:
                if (Math.abs(f2) > Math.abs(f3)) {
                    float abs2 = Math.abs(f2);
                    this.f7600c.getClass();
                    if (abs2 > ((float) 500)) {
                        return true;
                    }
                }
                return false;
        }
    }

    public final boolean W(View view, float f2) {
        switch (this.f7599b) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f7600c;
                float abs = Math.abs((f2 * sideSheetBehavior.f4779k) + ((float) view.getLeft()));
                sideSheetBehavior.getClass();
                if (abs > 0.5f) {
                    return true;
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f7600c;
                float abs2 = Math.abs((f2 * sideSheetBehavior2.f4779k) + ((float) view.getRight()));
                sideSheetBehavior2.getClass();
                if (abs2 > 0.5f) {
                    return true;
                }
                return false;
        }
    }

    public final void Z(ViewGroup.MarginLayoutParams marginLayoutParams, int i2) {
        switch (this.f7599b) {
            case 0:
                marginLayoutParams.leftMargin = i2;
                return;
            default:
                marginLayoutParams.rightMargin = i2;
                return;
        }
    }

    public final void a0(ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3) {
        switch (this.f7599b) {
            case 0:
                if (i2 <= this.f7600c.f4781m) {
                    marginLayoutParams.leftMargin = i3;
                    return;
                }
                return;
            default:
                int i4 = this.f7600c.f4781m;
                if (i2 <= i4) {
                    marginLayoutParams.rightMargin = i4 - i2;
                    return;
                }
                return;
        }
    }

    public final int f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f7599b) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    public final float g(int i2) {
        switch (this.f7599b) {
            case 0:
                float y2 = (float) y();
                return (((float) i2) - y2) / (((float) x()) - y2);
            default:
                float f2 = (float) this.f7600c.f4781m;
                return (f2 - ((float) i2)) / (f2 - ((float) x()));
        }
    }

    public final int u(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f7599b) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    public final int x() {
        switch (this.f7599b) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f7600c;
                return Math.max(0, sideSheetBehavior.f4782n + sideSheetBehavior.f4783o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f7600c;
                return Math.max(0, (sideSheetBehavior2.f4781m - sideSheetBehavior2.f4780l) - sideSheetBehavior2.f4783o);
        }
    }

    public final int y() {
        switch (this.f7599b) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f7600c;
                return (-sideSheetBehavior.f4780l) - sideSheetBehavior.f4783o;
            default:
                return this.f7600c.f4781m;
        }
    }

    public final int z() {
        switch (this.f7599b) {
            case 0:
                return this.f7600c.f4783o;
            default:
                return this.f7600c.f4781m;
        }
    }
}
