package androidx.recyclerview.widget;

import I.c;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import m0.C0524h;
import m0.i;

public class LinearLayoutManager extends RecyclerView.f implements C0524h, Q {

    /* renamed from: A  reason: collision with root package name */
    public boolean f3529A;

    /* renamed from: B  reason: collision with root package name */
    public a f3530B;

    /* renamed from: C  reason: collision with root package name */
    public final C0329t f3531C;

    /* renamed from: D  reason: collision with root package name */
    public final i f3532D;

    /* renamed from: E  reason: collision with root package name */
    public int f3533E;

    /* renamed from: F  reason: collision with root package name */
    public final int[] f3534F;

    /* renamed from: q  reason: collision with root package name */
    public int f3535q;

    /* renamed from: r  reason: collision with root package name */
    public C0330u f3536r;

    /* renamed from: s  reason: collision with root package name */
    public C0335z f3537s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f3538t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f3539u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f3540v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f3541w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f3542x;

    /* renamed from: y  reason: collision with root package name */
    public int f3543y;

    /* renamed from: z  reason: collision with root package name */
    public int f3544z;

    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new Object();

        /* renamed from: a  reason: collision with root package name */
        public int f3545a;

        /* renamed from: b  reason: collision with root package name */
        public int f3546b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f3547c;

        public a() {
        }

        public final int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f3545a);
            parcel.writeInt(this.f3546b);
            parcel.writeInt(this.f3547c ? 1 : 0);
        }

        public a(a aVar) {
            this.f3545a = aVar.f3545a;
            this.f3546b = aVar.f3546b;
            this.f3547c = aVar.f3547c;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public final void A0(int i2, int i3) {
        int i4;
        this.f3536r.f3895c = i3 - this.f3537s.k();
        C0330u uVar = this.f3536r;
        uVar.f3896d = i2;
        if (this.f3540v) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        uVar.f3897e = i4;
        uVar.f3898f = -1;
        uVar.f3894b = i3;
        uVar.f3899g = Integer.MIN_VALUE;
    }

    public final boolean F() {
        return true;
    }

    public View H(View view, int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        int d02;
        View view2;
        View view3;
        w0();
        if (!(r() == 0 || (d02 = d0(i2)) == Integer.MIN_VALUE)) {
            e0();
            y0(d02, (int) (((float) this.f3537s.l()) * 0.33333334f), false, mVar);
            C0330u uVar = this.f3536r;
            uVar.f3899g = Integer.MIN_VALUE;
            uVar.f3893a = false;
            f0(kVar, uVar, mVar, true);
            if (d02 == -1) {
                if (this.f3540v) {
                    view2 = k0(r() - 1, -1);
                } else {
                    view2 = k0(0, r());
                }
            } else if (this.f3540v) {
                view2 = k0(0, r());
            } else {
                view2 = k0(r() - 1, -1);
            }
            if (d02 == -1) {
                view3 = q0();
            } else {
                view3 = p0();
            }
            if (!view3.hasFocusable()) {
                return view2;
            }
            if (view2 == null) {
                return null;
            }
            return view3;
        }
        return null;
    }

    public final Parcelable J() {
        a aVar = this.f3530B;
        if (aVar != null) {
            return new a(aVar);
        }
        a aVar2 = new a();
        if (r() > 0) {
            e0();
            boolean z2 = this.f3538t ^ this.f3540v;
            aVar2.f3547c = z2;
            if (z2) {
                View p02 = p0();
                aVar2.f3546b = this.f3537s.g() - this.f3537s.b(p02);
                aVar2.f3545a = RecyclerView.f.C(p02);
                return aVar2;
            }
            View q02 = q0();
            aVar2.f3545a = RecyclerView.f.C(q02);
            aVar2.f3546b = this.f3537s.e(q02) - this.f3537s.k();
            return aVar2;
        }
        aVar2.f3545a = -1;
        return aVar2;
    }

    public int O(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (this.f3535q == 1) {
            return 0;
        }
        return x0(i2, kVar, mVar);
    }

    public int P(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (this.f3535q == 0) {
            return 0;
        }
        return x0(i2, kVar, mVar);
    }

    public final boolean V() {
        if (!(this.f3650n == 1073741824 || this.f3649m == 1073741824)) {
            int r2 = r();
            for (int i2 = 0; i2 < r2; i2++) {
                ViewGroup.LayoutParams layoutParams = q(i2).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean X() {
        if (this.f3530B == null && this.f3538t == this.f3541w) {
            return true;
        }
        return false;
    }

    public void Y(RecyclerView.m mVar, int[] iArr) {
        int i2;
        int i3;
        if (mVar.f3685a != -1) {
            i2 = this.f3537s.l();
        } else {
            i2 = 0;
        }
        if (this.f3536r.f3898f == -1) {
            i3 = 0;
        } else {
            i3 = i2;
            i2 = 0;
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public void Z(RecyclerView.m mVar, C0330u uVar, L l2) {
        int i2 = uVar.f3896d;
        if (i2 >= 0 && i2 < mVar.b()) {
            ((C0327q) l2).addPosition(i2, Math.max(0, uVar.f3899g));
        }
    }

    public final PointF a(int i2) {
        if (r() == 0) {
            return null;
        }
        boolean z2 = false;
        int i3 = 1;
        if (i2 < RecyclerView.f.C(q(0))) {
            z2 = true;
        }
        if (z2 != this.f3540v) {
            i3 = -1;
        }
        if (this.f3535q == 0) {
            return new PointF((float) i3, 0.0f);
        }
        return new PointF(0.0f, (float) i3);
    }

    public final int a0(RecyclerView.m mVar) {
        if (r() == 0) {
            return 0;
        }
        e0();
        return U.a(mVar, this.f3537s, h0(!this.f3542x), g0(!this.f3542x), this, this.f3542x);
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (this.f3530B == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final int b0(RecyclerView.m mVar) {
        if (r() == 0) {
            return 0;
        }
        e0();
        return U.b(mVar, this.f3537s, h0(!this.f3542x), g0(!this.f3542x), this, this.f3542x, this.f3540v);
    }

    public final boolean c() {
        if (this.f3535q == 0) {
            return true;
        }
        return false;
    }

    public final int c0(RecyclerView.m mVar) {
        if (r() == 0) {
            return 0;
        }
        e0();
        return U.c(mVar, this.f3537s, h0(!this.f3542x), g0(!this.f3542x), this, this.f3542x);
    }

    public void collectAdjacentPrefetchPositions(int i2, int i3, RecyclerView.m mVar, L l2) {
        int i4;
        if (this.f3535q != 0) {
            i2 = i3;
        }
        if (r() != 0 && i2 != 0) {
            e0();
            if (i2 > 0) {
                i4 = 1;
            } else {
                i4 = -1;
            }
            y0(i4, Math.abs(i2), true, mVar);
            Z(mVar, this.f3536r, l2);
        }
    }

    public void collectInitialPrefetchPositions(int i2, L l2) {
        int i3;
        boolean z2;
        a aVar = this.f3530B;
        int i4 = -1;
        if (aVar == null || (i3 = aVar.f3545a) < 0) {
            w0();
            z2 = this.f3540v;
            i3 = this.f3543y;
            if (i3 == -1) {
                if (z2) {
                    i3 = i2 - 1;
                } else {
                    i3 = 0;
                }
            }
        } else {
            z2 = aVar.f3547c;
        }
        if (!z2) {
            i4 = 1;
        }
        for (int i5 = 0; i5 < this.f3533E && i3 >= 0 && i3 < i2; i5++) {
            ((C0327q) l2).addPosition(i3, 0);
            i3 += i4;
        }
    }

    public final boolean d() {
        if (this.f3535q == 1) {
            return true;
        }
        return false;
    }

    public final int d0(int i2) {
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 17) {
                    if (i2 != 33) {
                        if (i2 != 66) {
                            if (i2 == 130 && this.f3535q == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        } else if (this.f3535q == 0) {
                            return 1;
                        } else {
                            return Integer.MIN_VALUE;
                        }
                    } else if (this.f3535q == 1) {
                        return -1;
                    } else {
                        return Integer.MIN_VALUE;
                    }
                } else if (this.f3535q == 0) {
                    return -1;
                } else {
                    return Integer.MIN_VALUE;
                }
            } else if (this.f3535q != 1 && r0()) {
                return -1;
            } else {
                return 1;
            }
        } else if (this.f3535q != 1 && r0()) {
            return 1;
        } else {
            return -1;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.recyclerview.widget.u, java.lang.Object] */
    public final void e0() {
        if (this.f3536r == null) {
            ? obj = new Object();
            obj.f3893a = true;
            obj.h = 0;
            obj.f3900i = 0;
            obj.f3902k = null;
            this.f3536r = obj;
        }
    }

    public final int f0(RecyclerView.k kVar, C0330u uVar, RecyclerView.m mVar, boolean z2) {
        int i2;
        int i3 = uVar.f3895c;
        int i4 = uVar.f3899g;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                uVar.f3899g = i4 + i3;
            }
            u0(kVar, uVar);
        }
        int i5 = uVar.f3895c + uVar.h;
        while (true) {
            if ((!uVar.f3903l && i5 <= 0) || (i2 = uVar.f3896d) < 0 || i2 >= mVar.b()) {
                break;
            }
            i iVar = this.f3532D;
            iVar.f5899a = 0;
            iVar.f5900b = false;
            iVar.f5901c = false;
            iVar.f5902d = false;
            s0(kVar, mVar, uVar, iVar);
            if (!iVar.f5900b) {
                int i6 = uVar.f3894b;
                int i7 = iVar.f5899a;
                uVar.f3894b = (uVar.f3898f * i7) + i6;
                if (!iVar.f5901c || uVar.f3902k != null || !mVar.h) {
                    uVar.f3895c -= i7;
                    i5 -= i7;
                }
                int i8 = uVar.f3899g;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + i7;
                    uVar.f3899g = i9;
                    int i10 = uVar.f3895c;
                    if (i10 < 0) {
                        uVar.f3899g = i9 + i10;
                    }
                    u0(kVar, uVar);
                }
                if (z2 && iVar.f5902d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - uVar.f3895c;
    }

    public final int g(RecyclerView.m mVar) {
        return a0(mVar);
    }

    public final View g0(boolean z2) {
        if (this.f3540v) {
            return l0(0, r(), z2);
        }
        return l0(r() - 1, -1, z2);
    }

    public int h(RecyclerView.m mVar) {
        return b0(mVar);
    }

    public final View h0(boolean z2) {
        if (this.f3540v) {
            return l0(r() - 1, -1, z2);
        }
        return l0(0, r(), z2);
    }

    public int i(RecyclerView.m mVar) {
        return c0(mVar);
    }

    public final int i0() {
        View l02 = l0(0, r(), false);
        if (l02 == null) {
            return -1;
        }
        return RecyclerView.f.C(l02);
    }

    public final int j(RecyclerView.m mVar) {
        return a0(mVar);
    }

    public final int j0() {
        View l02 = l0(r() - 1, -1, false);
        if (l02 == null) {
            return -1;
        }
        return RecyclerView.f.C(l02);
    }

    public int k(RecyclerView.m mVar) {
        return b0(mVar);
    }

    public final View k0(int i2, int i3) {
        int i4;
        int i5;
        e0();
        if (i3 <= i2 && i3 >= i2) {
            return q(i2);
        }
        if (this.f3537s.e(q(i2)) < this.f3537s.k()) {
            i5 = 16644;
            i4 = 16388;
        } else {
            i5 = 4161;
            i4 = 4097;
        }
        if (this.f3535q == 0) {
            return this.f3640c.l(i2, i3, i5, i4);
        }
        return this.f3641d.l(i2, i3, i5, i4);
    }

    public int l(RecyclerView.m mVar) {
        return c0(mVar);
    }

    public final View l0(int i2, int i3, boolean z2) {
        int i4;
        e0();
        if (z2) {
            i4 = 24579;
        } else {
            i4 = 320;
        }
        if (this.f3535q == 0) {
            return this.f3640c.l(i2, i3, i4, 320);
        }
        return this.f3641d.l(i2, i3, i4, 320);
    }

    public final View m(int i2) {
        int r2 = r();
        if (r2 == 0) {
            return null;
        }
        int C2 = i2 - RecyclerView.f.C(q(0));
        if (C2 >= 0 && C2 < r2) {
            View q2 = q(C2);
            if (RecyclerView.f.C(q2) == i2) {
                return q2;
            }
        }
        return super.m(i2);
    }

    public View m0(RecyclerView.k kVar, RecyclerView.m mVar, int i2, int i3, int i4) {
        int i5;
        e0();
        int k2 = this.f3537s.k();
        int g2 = this.f3537s.g();
        if (i3 > i2) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        View view2 = null;
        while (i2 != i3) {
            View q2 = q(i2);
            int C2 = RecyclerView.f.C(q2);
            if (C2 >= 0 && C2 < i4) {
                if (((RecyclerView.g) q2.getLayoutParams()).f3657a.h()) {
                    if (view2 == null) {
                        view2 = q2;
                    }
                } else if (this.f3537s.e(q2) < g2 && this.f3537s.b(q2) >= k2) {
                    return q2;
                } else {
                    if (view == null) {
                        view = q2;
                    }
                }
            }
            i2 += i5;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    public RecyclerView.g n() {
        return new RecyclerView.g(-2, -2);
    }

    public final int n0(int i2, RecyclerView.k kVar, RecyclerView.m mVar, boolean z2) {
        int g2;
        int g3 = this.f3537s.g() - i2;
        if (g3 <= 0) {
            return 0;
        }
        int i3 = -x0(-g3, kVar, mVar);
        int i4 = i2 + i3;
        if (!z2 || (g2 = this.f3537s.g() - i4) <= 0) {
            return i3;
        }
        this.f3537s.offsetChildren(g2);
        return g2 + i3;
    }

    public final int o0(int i2, RecyclerView.k kVar, RecyclerView.m mVar, boolean z2) {
        int k2;
        int k3 = i2 - this.f3537s.k();
        if (k3 <= 0) {
            return 0;
        }
        int i3 = -x0(k3, kVar, mVar);
        int i4 = i2 + i3;
        if (!z2 || (k2 = i4 - this.f3537s.k()) <= 0) {
            return i3;
        }
        this.f3537s.offsetChildren(-k2);
        return i3 - k2;
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.k kVar) {
        super.onDetachedFromWindow(recyclerView, kVar);
        if (this.f3529A) {
            removeAndRecycleAllViews(kVar);
            kVar.clear();
        }
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (r() > 0) {
            accessibilityEvent.setFromIndex(i0());
            accessibilityEvent.setToIndex(j0());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0287  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x028d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.k r18, androidx.recyclerview.widget.RecyclerView.m r19) {
        /*
            r17 = this;
            r0 = r17
            r2 = r19
            androidx.recyclerview.widget.LinearLayoutManager$a r1 = r0.f3530B
            r6 = -1
            if (r1 != 0) goto L_0x000d
            int r1 = r0.f3543y
            if (r1 == r6) goto L_0x0017
        L_0x000d:
            int r1 = r2.b()
            if (r1 != 0) goto L_0x0017
            r17.removeAndRecycleAllViews(r18)
            return
        L_0x0017:
            androidx.recyclerview.widget.LinearLayoutManager$a r1 = r0.f3530B
            if (r1 == 0) goto L_0x0021
            int r1 = r1.f3545a
            if (r1 < 0) goto L_0x0021
            r0.f3543y = r1
        L_0x0021:
            r0.e0()
            androidx.recyclerview.widget.u r1 = r0.f3536r
            r7 = 0
            r1.f3893a = r7
            r0.w0()
            androidx.recyclerview.widget.RecyclerView r1 = r0.f3639b
            if (r1 != 0) goto L_0x0031
            goto L_0x0041
        L_0x0031:
            android.view.View r1 = r1.getFocusedChild()
            if (r1 == 0) goto L_0x0041
            androidx.recyclerview.widget.d r3 = r0.f3638a
            java.util.ArrayList r3 = r3.f3788c
            boolean r3 = r3.contains(r1)
            if (r3 == 0) goto L_0x0042
        L_0x0041:
            r1 = 0
        L_0x0042:
            androidx.recyclerview.widget.t r9 = r0.f3531C
            boolean r3 = r9.f3892e
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            r11 = 1
            if (r3 == 0) goto L_0x007f
            int r3 = r0.f3543y
            if (r3 != r6) goto L_0x007f
            androidx.recyclerview.widget.LinearLayoutManager$a r3 = r0.f3530B
            if (r3 == 0) goto L_0x0054
            goto L_0x007f
        L_0x0054:
            if (r1 == 0) goto L_0x0073
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r3 = r3.e(r1)
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.g()
            if (r3 >= r4) goto L_0x0077
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r3 = r3.b(r1)
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.k()
            if (r3 > r4) goto L_0x0073
            goto L_0x0077
        L_0x0073:
            r1 = r18
            goto L_0x0292
        L_0x0077:
            int r3 = androidx.recyclerview.widget.RecyclerView.f.C(r1)
            r9.assignFromViewAndKeepVisibleRect(r1, r3)
            goto L_0x0073
        L_0x007f:
            r9.b()
            boolean r1 = r0.f3540v
            boolean r3 = r0.f3541w
            r1 = r1 ^ r3
            r9.f3891d = r1
            boolean r1 = r2.h
            if (r1 != 0) goto L_0x018a
            int r1 = r0.f3543y
            if (r1 != r6) goto L_0x0093
            goto L_0x018a
        L_0x0093:
            if (r1 < 0) goto L_0x0186
            int r3 = r2.b()
            if (r1 < r3) goto L_0x009d
            goto L_0x0186
        L_0x009d:
            int r1 = r0.f3543y
            r9.f3889b = r1
            androidx.recyclerview.widget.LinearLayoutManager$a r3 = r0.f3530B
            if (r3 == 0) goto L_0x00ce
            int r4 = r3.f3545a
            if (r4 < 0) goto L_0x00ce
            boolean r1 = r3.f3547c
            r9.f3891d = r1
            if (r1 == 0) goto L_0x00c0
            androidx.recyclerview.widget.z r1 = r0.f3537s
            int r1 = r1.g()
            androidx.recyclerview.widget.LinearLayoutManager$a r3 = r0.f3530B
            int r3 = r3.f3546b
            int r1 = r1 - r3
            r9.f3890c = r1
        L_0x00bc:
            r1 = r18
            goto L_0x0290
        L_0x00c0:
            androidx.recyclerview.widget.z r1 = r0.f3537s
            int r1 = r1.k()
            androidx.recyclerview.widget.LinearLayoutManager$a r3 = r0.f3530B
            int r3 = r3.f3546b
            int r1 = r1 + r3
            r9.f3890c = r1
            goto L_0x00bc
        L_0x00ce:
            int r3 = r0.f3544z
            if (r3 != r10) goto L_0x0166
            android.view.View r1 = r0.m(r1)
            if (r1 == 0) goto L_0x0143
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r3 = r3.c(r1)
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.l()
            if (r3 <= r4) goto L_0x00ea
            r9.a()
            goto L_0x00bc
        L_0x00ea:
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r3 = r3.e(r1)
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.k()
            int r3 = r3 - r4
            if (r3 >= 0) goto L_0x0104
            androidx.recyclerview.widget.z r1 = r0.f3537s
            int r1 = r1.k()
            r9.f3890c = r1
            r9.f3891d = r7
            goto L_0x00bc
        L_0x0104:
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r3 = r3.g()
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.b(r1)
            int r3 = r3 - r4
            if (r3 >= 0) goto L_0x011e
            androidx.recyclerview.widget.z r1 = r0.f3537s
            int r1 = r1.g()
            r9.f3890c = r1
            r9.f3891d = r11
            goto L_0x00bc
        L_0x011e:
            boolean r3 = r9.f3891d
            if (r3 == 0) goto L_0x0139
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r1 = r3.b(r1)
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r4 = r3.f3913b
            if (r10 != r4) goto L_0x0130
            r4 = 0
            goto L_0x0137
        L_0x0130:
            int r4 = r3.l()
            int r3 = r3.f3913b
            int r4 = r4 - r3
        L_0x0137:
            int r4 = r4 + r1
            goto L_0x013f
        L_0x0139:
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r4 = r3.e(r1)
        L_0x013f:
            r9.f3890c = r4
            goto L_0x00bc
        L_0x0143:
            int r1 = r0.r()
            if (r1 <= 0) goto L_0x0161
            android.view.View r1 = r0.q(r7)
            int r1 = androidx.recyclerview.widget.RecyclerView.f.C(r1)
            int r3 = r0.f3543y
            if (r3 >= r1) goto L_0x0157
            r1 = 1
            goto L_0x0158
        L_0x0157:
            r1 = 0
        L_0x0158:
            boolean r3 = r0.f3540v
            if (r1 != r3) goto L_0x015e
            r1 = 1
            goto L_0x015f
        L_0x015e:
            r1 = 0
        L_0x015f:
            r9.f3891d = r1
        L_0x0161:
            r9.a()
            goto L_0x00bc
        L_0x0166:
            boolean r1 = r0.f3540v
            r9.f3891d = r1
            if (r1 == 0) goto L_0x0179
            androidx.recyclerview.widget.z r1 = r0.f3537s
            int r1 = r1.g()
            int r3 = r0.f3544z
            int r1 = r1 - r3
            r9.f3890c = r1
            goto L_0x00bc
        L_0x0179:
            androidx.recyclerview.widget.z r1 = r0.f3537s
            int r1 = r1.k()
            int r3 = r0.f3544z
            int r1 = r1 + r3
            r9.f3890c = r1
            goto L_0x00bc
        L_0x0186:
            r0.f3543y = r6
            r0.f3544z = r10
        L_0x018a:
            int r1 = r0.r()
            if (r1 != 0) goto L_0x0194
        L_0x0190:
            r1 = r18
            goto L_0x0280
        L_0x0194:
            androidx.recyclerview.widget.RecyclerView r1 = r0.f3639b
            if (r1 != 0) goto L_0x0199
            goto L_0x01a9
        L_0x0199:
            android.view.View r1 = r1.getFocusedChild()
            if (r1 == 0) goto L_0x01a9
            androidx.recyclerview.widget.d r3 = r0.f3638a
            java.util.ArrayList r3 = r3.f3788c
            boolean r3 = r3.contains(r1)
            if (r3 == 0) goto L_0x01aa
        L_0x01a9:
            r1 = 0
        L_0x01aa:
            if (r1 == 0) goto L_0x01d7
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$g r3 = (androidx.recyclerview.widget.RecyclerView.g) r3
            androidx.recyclerview.widget.RecyclerView$o r4 = r3.f3657a
            boolean r4 = r4.h()
            if (r4 != 0) goto L_0x01d7
            androidx.recyclerview.widget.RecyclerView$o r4 = r3.f3657a
            int r4 = r4.b()
            if (r4 < 0) goto L_0x01d7
            androidx.recyclerview.widget.RecyclerView$o r3 = r3.f3657a
            int r3 = r3.b()
            int r4 = r2.b()
            if (r3 >= r4) goto L_0x01d7
            int r3 = androidx.recyclerview.widget.RecyclerView.f.C(r1)
            r9.assignFromViewAndKeepVisibleRect(r1, r3)
            goto L_0x00bc
        L_0x01d7:
            boolean r1 = r0.f3538t
            boolean r3 = r0.f3541w
            if (r1 == r3) goto L_0x01de
            goto L_0x0190
        L_0x01de:
            boolean r1 = r9.f3891d
            if (r1 == 0) goto L_0x0210
            boolean r1 = r0.f3540v
            if (r1 == 0) goto L_0x01f6
            int r4 = r0.r()
            int r5 = r2.b()
            r3 = 0
            r1 = r18
            android.view.View r3 = r0.m0(r1, r2, r3, r4, r5)
            goto L_0x0227
        L_0x01f6:
            int r0 = r17.r()
            int r3 = r0 + -1
            int r5 = r19.b()
            r4 = -1
            r0 = r17
            r1 = r18
            r2 = r19
            android.view.View r3 = r0.m0(r1, r2, r3, r4, r5)
        L_0x020b:
            r1 = r18
            r2 = r19
            goto L_0x023d
        L_0x0210:
            boolean r1 = r0.f3540v
            if (r1 == 0) goto L_0x022a
            int r1 = r0.r()
            int r3 = r1 + -1
            int r5 = r19.b()
            r4 = -1
            r1 = r18
            r2 = r19
            android.view.View r3 = r0.m0(r1, r2, r3, r4, r5)
        L_0x0227:
            r0 = r17
            goto L_0x020b
        L_0x022a:
            int r4 = r17.r()
            int r5 = r19.b()
            r3 = 0
            r0 = r17
            r1 = r18
            r2 = r19
            android.view.View r3 = r0.m0(r1, r2, r3, r4, r5)
        L_0x023d:
            if (r3 == 0) goto L_0x0280
            int r4 = androidx.recyclerview.widget.RecyclerView.f.C(r3)
            r9.assignFromView(r3, r4)
            boolean r4 = r2.h
            if (r4 != 0) goto L_0x0290
            boolean r4 = r0.X()
            if (r4 == 0) goto L_0x0290
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.e(r3)
            androidx.recyclerview.widget.z r5 = r0.f3537s
            int r5 = r5.g()
            if (r4 >= r5) goto L_0x026c
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r3 = r4.b(r3)
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.k()
            if (r3 >= r4) goto L_0x0290
        L_0x026c:
            boolean r3 = r9.f3891d
            if (r3 == 0) goto L_0x0277
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r3 = r3.g()
            goto L_0x027d
        L_0x0277:
            androidx.recyclerview.widget.z r3 = r0.f3537s
            int r3 = r3.k()
        L_0x027d:
            r9.f3890c = r3
            goto L_0x0290
        L_0x0280:
            r9.a()
            boolean r3 = r0.f3541w
            if (r3 == 0) goto L_0x028d
            int r3 = r2.b()
            int r3 = r3 - r11
            goto L_0x028e
        L_0x028d:
            r3 = 0
        L_0x028e:
            r9.f3889b = r3
        L_0x0290:
            r9.f3892e = r11
        L_0x0292:
            androidx.recyclerview.widget.u r3 = r0.f3536r
            int r4 = r3.f3901j
            if (r4 < 0) goto L_0x029a
            r4 = 1
            goto L_0x029b
        L_0x029a:
            r4 = -1
        L_0x029b:
            r3.f3898f = r4
            int[] r3 = r0.f3534F
            r3[r7] = r7
            r3[r11] = r7
            r0.Y(r2, r3)
            r4 = r3[r7]
            int r4 = java.lang.Math.max(r7, r4)
            androidx.recyclerview.widget.z r5 = r0.f3537s
            int r5 = r5.k()
            int r5 = r5 + r4
            r3 = r3[r11]
            int r3 = java.lang.Math.max(r7, r3)
            androidx.recyclerview.widget.z r4 = r0.f3537s
            int r4 = r4.h()
            int r4 = r4 + r3
            boolean r3 = r2.h
            if (r3 == 0) goto L_0x02fc
            int r3 = r0.f3543y
            if (r3 == r6) goto L_0x02fc
            int r12 = r0.f3544z
            if (r12 == r10) goto L_0x02fc
            android.view.View r3 = r0.m(r3)
            if (r3 == 0) goto L_0x02fc
            boolean r10 = r0.f3540v
            if (r10 == 0) goto L_0x02e7
            androidx.recyclerview.widget.z r10 = r0.f3537s
            int r10 = r10.g()
            androidx.recyclerview.widget.z r12 = r0.f3537s
            int r3 = r12.b(r3)
            int r10 = r10 - r3
            int r3 = r0.f3544z
        L_0x02e5:
            int r10 = r10 - r3
            goto L_0x02f7
        L_0x02e7:
            androidx.recyclerview.widget.z r10 = r0.f3537s
            int r3 = r10.e(r3)
            androidx.recyclerview.widget.z r10 = r0.f3537s
            int r10 = r10.k()
            int r3 = r3 - r10
            int r10 = r0.f3544z
            goto L_0x02e5
        L_0x02f7:
            if (r10 <= 0) goto L_0x02fb
            int r5 = r5 + r10
            goto L_0x02fc
        L_0x02fb:
            int r4 = r4 - r10
        L_0x02fc:
            boolean r3 = r9.f3891d
            if (r3 == 0) goto L_0x0306
            boolean r3 = r0.f3540v
            if (r3 == 0) goto L_0x030a
        L_0x0304:
            r6 = 1
            goto L_0x030a
        L_0x0306:
            boolean r3 = r0.f3540v
            if (r3 == 0) goto L_0x0304
        L_0x030a:
            r0.t0(r1, r2, r9, r6)
            r17.detachAndScrapAttachedViews(r18)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            androidx.recyclerview.widget.z r6 = r0.f3537s
            int r6 = r6.i()
            if (r6 != 0) goto L_0x0324
            androidx.recyclerview.widget.z r6 = r0.f3537s
            int r6 = r6.f()
            if (r6 != 0) goto L_0x0324
            r6 = 1
            goto L_0x0325
        L_0x0324:
            r6 = 0
        L_0x0325:
            r3.f3903l = r6
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.getClass()
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.f3900i = r7
            boolean r3 = r9.f3891d
            if (r3 == 0) goto L_0x0379
            int r3 = r9.f3889b
            int r6 = r9.f3890c
            r0.A0(r3, r6)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.h = r5
            r0.f0(r1, r3, r2, r7)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            int r5 = r3.f3894b
            int r6 = r3.f3896d
            int r3 = r3.f3895c
            if (r3 <= 0) goto L_0x034d
            int r4 = r4 + r3
        L_0x034d:
            int r3 = r9.f3889b
            int r10 = r9.f3890c
            r0.z0(r3, r10)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.h = r4
            int r4 = r3.f3896d
            int r10 = r3.f3897e
            int r4 = r4 + r10
            r3.f3896d = r4
            r0.f0(r1, r3, r2, r7)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            int r4 = r3.f3894b
            int r3 = r3.f3895c
            if (r3 <= 0) goto L_0x03bd
            r0.A0(r6, r5)
            androidx.recyclerview.widget.u r5 = r0.f3536r
            r5.h = r3
            r0.f0(r1, r5, r2, r7)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            int r5 = r3.f3894b
            goto L_0x03bd
        L_0x0379:
            int r3 = r9.f3889b
            int r6 = r9.f3890c
            r0.z0(r3, r6)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.h = r4
            r0.f0(r1, r3, r2, r7)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            int r4 = r3.f3894b
            int r6 = r3.f3896d
            int r3 = r3.f3895c
            if (r3 <= 0) goto L_0x0392
            int r5 = r5 + r3
        L_0x0392:
            int r3 = r9.f3889b
            int r10 = r9.f3890c
            r0.A0(r3, r10)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.h = r5
            int r5 = r3.f3896d
            int r10 = r3.f3897e
            int r5 = r5 + r10
            r3.f3896d = r5
            r0.f0(r1, r3, r2, r7)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            int r5 = r3.f3894b
            int r3 = r3.f3895c
            if (r3 <= 0) goto L_0x03bd
            r0.z0(r6, r4)
            androidx.recyclerview.widget.u r4 = r0.f3536r
            r4.h = r3
            r0.f0(r1, r4, r2, r7)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            int r4 = r3.f3894b
        L_0x03bd:
            int r3 = r0.r()
            if (r3 <= 0) goto L_0x03e2
            boolean r3 = r0.f3540v
            boolean r6 = r0.f3541w
            r3 = r3 ^ r6
            if (r3 == 0) goto L_0x03d7
            int r3 = r0.n0(r4, r1, r2, r11)
            int r5 = r5 + r3
            int r4 = r4 + r3
            int r3 = r0.o0(r5, r1, r2, r7)
        L_0x03d4:
            int r5 = r5 + r3
            int r4 = r4 + r3
            goto L_0x03e2
        L_0x03d7:
            int r3 = r0.o0(r5, r1, r2, r11)
            int r5 = r5 + r3
            int r4 = r4 + r3
            int r3 = r0.n0(r4, r1, r2, r7)
            goto L_0x03d4
        L_0x03e2:
            boolean r3 = r2.f3695l
            if (r3 == 0) goto L_0x0479
            int r3 = r0.r()
            if (r3 == 0) goto L_0x0479
            boolean r3 = r2.h
            if (r3 != 0) goto L_0x0479
            boolean r3 = r0.X()
            if (r3 != 0) goto L_0x03f8
            goto L_0x0479
        L_0x03f8:
            java.util.List r3 = r1.f3666d
            int r6 = r3.size()
            android.view.View r10 = r0.q(r7)
            int r10 = androidx.recyclerview.widget.RecyclerView.f.C(r10)
            r12 = 0
            r13 = 0
            r14 = 0
        L_0x0409:
            if (r12 >= r6) goto L_0x043a
            java.lang.Object r15 = r3.get(r12)
            androidx.recyclerview.widget.RecyclerView$o r15 = (androidx.recyclerview.widget.RecyclerView.o) r15
            boolean r16 = r15.h()
            if (r16 == 0) goto L_0x0418
            goto L_0x0436
        L_0x0418:
            int r11 = r15.b()
            if (r11 >= r10) goto L_0x0420
            r11 = 1
            goto L_0x0421
        L_0x0420:
            r11 = 0
        L_0x0421:
            boolean r8 = r0.f3540v
            android.view.View r15 = r15.f3700a
            if (r11 == r8) goto L_0x042f
            androidx.recyclerview.widget.z r8 = r0.f3537s
            int r8 = r8.c(r15)
            int r13 = r13 + r8
            goto L_0x0436
        L_0x042f:
            androidx.recyclerview.widget.z r8 = r0.f3537s
            int r8 = r8.c(r15)
            int r14 = r14 + r8
        L_0x0436:
            int r12 = r12 + 1
            r11 = 1
            goto L_0x0409
        L_0x043a:
            androidx.recyclerview.widget.u r6 = r0.f3536r
            r6.f3902k = r3
            if (r13 <= 0) goto L_0x0459
            android.view.View r3 = r0.q0()
            int r3 = androidx.recyclerview.widget.RecyclerView.f.C(r3)
            r0.A0(r3, r5)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.h = r13
            r3.f3895c = r7
            r3.assignPositionFromScrapList()
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r0.f0(r1, r3, r2, r7)
        L_0x0459:
            if (r14 <= 0) goto L_0x0474
            android.view.View r3 = r0.p0()
            int r3 = androidx.recyclerview.widget.RecyclerView.f.C(r3)
            r0.z0(r3, r4)
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r3.h = r14
            r3.f3895c = r7
            r3.assignPositionFromScrapList()
            androidx.recyclerview.widget.u r3 = r0.f3536r
            r0.f0(r1, r3, r2, r7)
        L_0x0474:
            androidx.recyclerview.widget.u r1 = r0.f3536r
            r3 = 0
            r1.f3902k = r3
        L_0x0479:
            boolean r1 = r2.h
            if (r1 != 0) goto L_0x0483
            androidx.recyclerview.widget.z r1 = r0.f3537s
            r1.onLayoutComplete()
            goto L_0x0486
        L_0x0483:
            r9.b()
        L_0x0486:
            boolean r1 = r0.f3541w
            r0.f3538t = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$k, androidx.recyclerview.widget.RecyclerView$m):void");
    }

    public void onLayoutCompleted(RecyclerView.m mVar) {
        super.onLayoutCompleted(mVar);
        this.f3530B = null;
        this.f3543y = -1;
        this.f3544z = Integer.MIN_VALUE;
        this.f3531C.b();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof a) {
            this.f3530B = (a) parcelable;
            requestLayout();
        }
    }

    public final View p0() {
        int i2;
        if (this.f3540v) {
            i2 = 0;
        } else {
            i2 = r() - 1;
        }
        return q(i2);
    }

    public void prepareForDrop(View view, View view2, int i2, int i3) {
        char c3;
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        e0();
        w0();
        int C2 = RecyclerView.f.C(view);
        int C3 = RecyclerView.f.C(view2);
        if (C2 < C3) {
            c3 = 1;
        } else {
            c3 = 65535;
        }
        if (this.f3540v) {
            if (c3 == 1) {
                scrollToPositionWithOffset(C3, this.f3537s.g() - (this.f3537s.c(view) + this.f3537s.e(view2)));
                return;
            }
            scrollToPositionWithOffset(C3, this.f3537s.g() - this.f3537s.b(view2));
        } else if (c3 == 65535) {
            scrollToPositionWithOffset(C3, this.f3537s.e(view2));
        } else {
            scrollToPositionWithOffset(C3, this.f3537s.b(view2) - this.f3537s.c(view));
        }
    }

    public final View q0() {
        int i2;
        if (this.f3540v) {
            i2 = r() - 1;
        } else {
            i2 = 0;
        }
        return q(i2);
    }

    public final boolean r0() {
        if (x() == 1) {
            return true;
        }
        return false;
    }

    public void s0(RecyclerView.k kVar, RecyclerView.m mVar, C0330u uVar, i iVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        boolean z3;
        View a3 = uVar.a(kVar);
        if (a3 == null) {
            iVar.f5900b = true;
            return;
        }
        RecyclerView.g gVar = (RecyclerView.g) a3.getLayoutParams();
        if (uVar.f3902k == null) {
            boolean z4 = this.f3540v;
            if (uVar.f3898f == -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z4 == z3) {
                addView(a3);
            } else {
                addView(a3, 0);
            }
        } else {
            boolean z5 = this.f3540v;
            if (uVar.f3898f == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z5 == z2) {
                addDisappearingView(a3);
            } else {
                addDisappearingView(a3, 0);
            }
        }
        measureChildWithMargins(a3, 0, 0);
        iVar.f5899a = this.f3537s.c(a3);
        if (this.f3535q == 1) {
            if (r0()) {
                i7 = this.f3651o - A();
                i6 = i7 - this.f3537s.d(a3);
            } else {
                i6 = z();
                i7 = this.f3537s.d(a3) + i6;
            }
            if (uVar.f3898f == -1) {
                i9 = uVar.f3894b;
                i8 = i9 - iVar.f5899a;
            } else {
                i8 = uVar.f3894b;
                i9 = iVar.f5899a + i8;
            }
            int i10 = i6;
            i5 = i8;
            i4 = i10;
            i3 = i9;
            i2 = i7;
        } else {
            int B2 = B();
            int d3 = this.f3537s.d(a3) + B2;
            if (uVar.f3898f == -1) {
                int i11 = uVar.f3894b;
                i4 = i11 - iVar.f5899a;
                i2 = i11;
                i3 = d3;
            } else {
                int i12 = uVar.f3894b;
                i2 = iVar.f5899a + i12;
                i3 = d3;
                i4 = i12;
            }
            i5 = B2;
        }
        layoutDecoratedWithMargins(a3, i4, i5, i2, i3);
        if (gVar.f3657a.h() || gVar.f3657a.k()) {
            iVar.f5901c = true;
        }
        iVar.f5902d = a3.hasFocusable();
    }

    public void scrollToPosition(int i2) {
        this.f3543y = i2;
        this.f3544z = Integer.MIN_VALUE;
        a aVar = this.f3530B;
        if (aVar != null) {
            aVar.f3545a = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i2, int i3) {
        this.f3543y = i2;
        this.f3544z = i3;
        a aVar = this.f3530B;
        if (aVar != null) {
            aVar.f3545a = -1;
        }
        requestLayout();
    }

    public void setInitialPrefetchItemCount(int i2) {
        this.f3533E = i2;
    }

    public void setOrientation(int i2) {
        if (i2 == 0 || i2 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i2 != this.f3535q || this.f3537s == null) {
                C0335z a3 = C0335z.a(this, i2);
                this.f3537s = a3;
                this.f3531C.f3888a = a3;
                this.f3535q = i2;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(c.h(i2, "invalid orientation:"));
    }

    public void setRecycleChildrenOnDetach(boolean z2) {
        this.f3529A = z2;
    }

    public void setReverseLayout(boolean z2) {
        assertNotInLayoutOrScroll((String) null);
        if (z2 != this.f3539u) {
            this.f3539u = z2;
            requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z2) {
        this.f3542x = z2;
    }

    public void setStackFromEnd(boolean z2) {
        assertNotInLayoutOrScroll((String) null);
        if (this.f3541w != z2) {
            this.f3541w = z2;
            requestLayout();
        }
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.m mVar, int i2) {
        C0332w wVar = new C0332w(recyclerView.getContext());
        wVar.setTargetPosition(i2);
        startSmoothScroll(wVar);
    }

    public void t0(RecyclerView.k kVar, RecyclerView.m mVar, C0329t tVar, int i2) {
    }

    public final void u0(RecyclerView.k kVar, C0330u uVar) {
        if (uVar.f3893a && !uVar.f3903l) {
            int i2 = uVar.f3899g;
            int i3 = uVar.f3900i;
            if (uVar.f3898f == -1) {
                int r2 = r();
                if (i2 >= 0) {
                    int f2 = (this.f3537s.f() - i2) + i3;
                    if (this.f3540v) {
                        for (int i4 = 0; i4 < r2; i4++) {
                            View q2 = q(i4);
                            if (this.f3537s.e(q2) < f2 || this.f3537s.n(q2) < f2) {
                                v0(kVar, 0, i4);
                                return;
                            }
                        }
                        return;
                    }
                    int i5 = r2 - 1;
                    for (int i6 = i5; i6 >= 0; i6--) {
                        View q3 = q(i6);
                        if (this.f3537s.e(q3) < f2 || this.f3537s.n(q3) < f2) {
                            v0(kVar, i5, i6);
                            return;
                        }
                    }
                }
            } else if (i2 >= 0) {
                int i7 = i2 - i3;
                int r3 = r();
                if (this.f3540v) {
                    int i8 = r3 - 1;
                    for (int i9 = i8; i9 >= 0; i9--) {
                        View q4 = q(i9);
                        if (this.f3537s.b(q4) > i7 || this.f3537s.m(q4) > i7) {
                            v0(kVar, i8, i9);
                            return;
                        }
                    }
                    return;
                }
                for (int i10 = 0; i10 < r3; i10++) {
                    View q5 = q(i10);
                    if (this.f3537s.b(q5) > i7 || this.f3537s.m(q5) > i7) {
                        v0(kVar, 0, i10);
                        return;
                    }
                }
            }
        }
    }

    public final void v0(RecyclerView.k kVar, int i2, int i3) {
        if (i2 != i3) {
            if (i3 > i2) {
                for (int i4 = i3 - 1; i4 >= i2; i4--) {
                    removeAndRecycleViewAt(i4, kVar);
                }
                return;
            }
            while (i2 > i3) {
                removeAndRecycleViewAt(i2, kVar);
                i2--;
            }
        }
    }

    public final void w0() {
        if (this.f3535q == 1 || !r0()) {
            this.f3540v = this.f3539u;
        } else {
            this.f3540v = !this.f3539u;
        }
    }

    public final int x0(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        int i3;
        if (r() == 0 || i2 == 0) {
            return 0;
        }
        e0();
        this.f3536r.f3893a = true;
        if (i2 > 0) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        int abs = Math.abs(i2);
        y0(i3, abs, true, mVar);
        C0330u uVar = this.f3536r;
        int f02 = f0(kVar, uVar, mVar, false) + uVar.f3899g;
        if (f02 < 0) {
            return 0;
        }
        if (abs > f02) {
            i2 = i3 * f02;
        }
        this.f3537s.offsetChildren(-i2);
        this.f3536r.f3901j = i2;
        return i2;
    }

    public final void y0(int i2, int i3, boolean z2, RecyclerView.m mVar) {
        boolean z3;
        int i4;
        int i5;
        C0330u uVar = this.f3536r;
        boolean z4 = false;
        int i6 = 1;
        if (this.f3537s.i() == 0 && this.f3537s.f() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        uVar.f3903l = z3;
        this.f3536r.f3898f = i2;
        int[] iArr = this.f3534F;
        iArr[0] = 0;
        iArr[1] = 0;
        Y(mVar, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        if (i2 == 1) {
            z4 = true;
        }
        C0330u uVar2 = this.f3536r;
        if (z4) {
            i4 = max2;
        } else {
            i4 = max;
        }
        uVar2.h = i4;
        if (!z4) {
            max = max2;
        }
        uVar2.f3900i = max;
        if (z4) {
            uVar2.h = this.f3537s.h() + i4;
            View p02 = p0();
            C0330u uVar3 = this.f3536r;
            if (this.f3540v) {
                i6 = -1;
            }
            uVar3.f3897e = i6;
            int C2 = RecyclerView.f.C(p02);
            C0330u uVar4 = this.f3536r;
            uVar3.f3896d = C2 + uVar4.f3897e;
            uVar4.f3894b = this.f3537s.b(p02);
            i5 = this.f3537s.b(p02) - this.f3537s.g();
        } else {
            View q02 = q0();
            C0330u uVar5 = this.f3536r;
            uVar5.h = this.f3537s.k() + uVar5.h;
            C0330u uVar6 = this.f3536r;
            if (!this.f3540v) {
                i6 = -1;
            }
            uVar6.f3897e = i6;
            int C3 = RecyclerView.f.C(q02);
            C0330u uVar7 = this.f3536r;
            uVar6.f3896d = C3 + uVar7.f3897e;
            uVar7.f3894b = this.f3537s.e(q02);
            i5 = (-this.f3537s.e(q02)) + this.f3537s.k();
        }
        C0330u uVar8 = this.f3536r;
        uVar8.f3895c = i3;
        if (z2) {
            uVar8.f3895c = i3 - i5;
        }
        uVar8.f3899g = i5;
    }

    public final void z0(int i2, int i3) {
        int i4;
        this.f3536r.f3895c = this.f3537s.g() - i3;
        C0330u uVar = this.f3536r;
        if (this.f3540v) {
            i4 = -1;
        } else {
            i4 = 1;
        }
        uVar.f3897e = i4;
        uVar.f3896d = i2;
        uVar.f3898f = 1;
        uVar.f3894b = i3;
        uVar.f3899g = Integer.MIN_VALUE;
    }

    /* JADX WARNING: type inference failed for: r2v6, types: [java.lang.Object, m0.i] */
    public LinearLayoutManager(Context context, int i2, boolean z2) {
        this.f3535q = 1;
        this.f3539u = false;
        this.f3540v = false;
        this.f3541w = false;
        this.f3542x = true;
        this.f3543y = -1;
        this.f3544z = Integer.MIN_VALUE;
        this.f3530B = null;
        this.f3531C = new C0329t();
        this.f3532D = new Object();
        this.f3533E = 2;
        this.f3534F = new int[2];
        setOrientation(i2);
        setReverseLayout(z2);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, m0.i] */
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.f3535q = 1;
        this.f3539u = false;
        this.f3540v = false;
        this.f3541w = false;
        this.f3542x = true;
        this.f3543y = -1;
        this.f3544z = Integer.MIN_VALUE;
        this.f3530B = null;
        this.f3531C = new C0329t();
        this.f3532D = new Object();
        this.f3533E = 2;
        this.f3534F = new int[2];
        RecyclerView.f.a D2 = RecyclerView.f.D(context, attributeSet, i2, i3);
        setOrientation(D2.f3653a);
        setReverseLayout(D2.f3655c);
        setStackFromEnd(D2.f3656d);
    }
}
