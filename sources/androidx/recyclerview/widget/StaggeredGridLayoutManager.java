package androidx.recyclerview.widget;

import S.C0167x0;
import T.h;
import T.m;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import m0.o;
import m0.p;
import m0.q;

public class StaggeredGridLayoutManager extends RecyclerView.f implements Q {

    /* renamed from: A  reason: collision with root package name */
    public int f3724A = -1;

    /* renamed from: B  reason: collision with root package name */
    public int f3725B = Integer.MIN_VALUE;

    /* renamed from: C  reason: collision with root package name */
    public final Z f3726C = new Object();

    /* renamed from: D  reason: collision with root package name */
    public int f3727D = 2;

    /* renamed from: E  reason: collision with root package name */
    public boolean f3728E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f3729F;

    /* renamed from: G  reason: collision with root package name */
    public b f3730G;

    /* renamed from: H  reason: collision with root package name */
    public int f3731H;

    /* renamed from: I  reason: collision with root package name */
    public final Rect f3732I = new Rect();

    /* renamed from: J  reason: collision with root package name */
    public final p f3733J = new p(this);

    /* renamed from: K  reason: collision with root package name */
    public boolean f3734K = false;

    /* renamed from: L  reason: collision with root package name */
    public final boolean f3735L = true;

    /* renamed from: M  reason: collision with root package name */
    public int[] f3736M;
    public final o N = new o(this);

    /* renamed from: q  reason: collision with root package name */
    public int f3737q = -1;

    /* renamed from: r  reason: collision with root package name */
    public b0[] f3738r;

    /* renamed from: s  reason: collision with root package name */
    public C0335z f3739s;

    /* renamed from: t  reason: collision with root package name */
    public C0335z f3740t;

    /* renamed from: u  reason: collision with root package name */
    public int f3741u;

    /* renamed from: v  reason: collision with root package name */
    public int f3742v;

    /* renamed from: w  reason: collision with root package name */
    public final C0328s f3743w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f3744x = false;

    /* renamed from: y  reason: collision with root package name */
    public boolean f3745y = false;

    /* renamed from: z  reason: collision with root package name */
    public BitSet f3746z;

    public static class a extends RecyclerView.g {

        /* renamed from: e  reason: collision with root package name */
        public b0 f3747e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f3748f;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public void setFullSpan(boolean z2) {
            this.f3748f = z2;
        }

        public a(int i2, int i3) {
            super(i2, i3);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(RecyclerView.g gVar) {
            super(gVar);
        }
    }

    public static class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new Object();

        /* renamed from: a  reason: collision with root package name */
        public int f3749a;

        /* renamed from: b  reason: collision with root package name */
        public int f3750b;

        /* renamed from: c  reason: collision with root package name */
        public int f3751c;

        /* renamed from: d  reason: collision with root package name */
        public int[] f3752d;

        /* renamed from: e  reason: collision with root package name */
        public int f3753e;

        /* renamed from: f  reason: collision with root package name */
        public int[] f3754f;

        /* renamed from: g  reason: collision with root package name */
        public ArrayList f3755g;
        public boolean h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f3756i;

        /* renamed from: j  reason: collision with root package name */
        public boolean f3757j;

        public b() {
        }

        public final int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f3749a);
            parcel.writeInt(this.f3750b);
            parcel.writeInt(this.f3751c);
            if (this.f3751c > 0) {
                parcel.writeIntArray(this.f3752d);
            }
            parcel.writeInt(this.f3753e);
            if (this.f3753e > 0) {
                parcel.writeIntArray(this.f3754f);
            }
            parcel.writeInt(this.h ? 1 : 0);
            parcel.writeInt(this.f3756i ? 1 : 0);
            parcel.writeInt(this.f3757j ? 1 : 0);
            parcel.writeList(this.f3755g);
        }

        public b(b bVar) {
            this.f3751c = bVar.f3751c;
            this.f3749a = bVar.f3749a;
            this.f3750b = bVar.f3750b;
            this.f3752d = bVar.f3752d;
            this.f3753e = bVar.f3753e;
            this.f3754f = bVar.f3754f;
            this.h = bVar.h;
            this.f3756i = bVar.f3756i;
            this.f3757j = bVar.f3757j;
            this.f3755g = bVar.f3755g;
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.recyclerview.widget.Z, java.lang.Object] */
    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        RecyclerView.f.a D2 = RecyclerView.f.D(context, attributeSet, i2, i3);
        setOrientation(D2.f3653a);
        setSpanCount(D2.f3654b);
        setReverseLayout(D2.f3655c);
        this.f3743w = new C0328s();
        this.f3739s = C0335z.a(this, this.f3741u);
        this.f3740t = C0335z.a(this, 1 - this.f3741u);
    }

    public static int B0(int i2, int i3, int i4) {
        int mode;
        if ((i3 != 0 || i4 != 0) && ((mode = View.MeasureSpec.getMode(i2)) == Integer.MIN_VALUE || mode == 1073741824)) {
            return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - i3) - i4), mode);
        }
        return i2;
    }

    public final void A0(b0 b0Var, int i2, int i3) {
        int i4 = b0Var.f3779d;
        int i5 = b0Var.f3780e;
        if (i2 == -1) {
            int i6 = b0Var.f3777b;
            if (i6 == Integer.MIN_VALUE) {
                b0Var.c();
                i6 = b0Var.f3777b;
            }
            if (i6 + i4 <= i3) {
                this.f3746z.set(i5, false);
                return;
            }
            return;
        }
        int i7 = b0Var.f3778c;
        if (i7 == Integer.MIN_VALUE) {
            b0Var.b();
            i7 = b0Var.f3778c;
        }
        if (i7 - i4 >= i3) {
            this.f3746z.set(i5, false);
        }
    }

    public final int E(RecyclerView.k kVar, RecyclerView.m mVar) {
        if (this.f3741u == 0) {
            return this.f3737q;
        }
        return super.E(kVar, mVar);
    }

    public final boolean F() {
        if (this.f3727D != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0050, code lost:
        if (r9.f3741u == 1) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0056, code lost:
        if (r9.f3741u == 0) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0062, code lost:
        if (n0() == false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x006e, code lost:
        if (n0() == false) goto L_0x0052;
     */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View H(android.view.View r10, int r11, androidx.recyclerview.widget.RecyclerView.k r12, androidx.recyclerview.widget.RecyclerView.m r13) {
        /*
            r9 = this;
            int r0 = r9.r()
            r1 = 0
            if (r0 != 0) goto L_0x0009
            goto L_0x0162
        L_0x0009:
            androidx.recyclerview.widget.RecyclerView r0 = r9.f3639b
            if (r0 != 0) goto L_0x000e
            goto L_0x001f
        L_0x000e:
            android.view.View r10 = r0.y(r10)
            if (r10 != 0) goto L_0x0015
            goto L_0x001f
        L_0x0015:
            androidx.recyclerview.widget.d r0 = r9.f3638a
            java.util.ArrayList r0 = r0.f3788c
            boolean r0 = r0.contains(r10)
            if (r0 == 0) goto L_0x0020
        L_0x001f:
            r10 = r1
        L_0x0020:
            if (r10 != 0) goto L_0x0024
            goto L_0x0162
        L_0x0024:
            r9.v0()
            r0 = 1
            r2 = -1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 == r0) goto L_0x0065
            r4 = 2
            if (r11 == r4) goto L_0x0059
            r4 = 17
            if (r11 == r4) goto L_0x0054
            r4 = 33
            if (r11 == r4) goto L_0x004e
            r4 = 66
            if (r11 == r4) goto L_0x0049
            r4 = 130(0x82, float:1.82E-43)
            if (r11 == r4) goto L_0x0043
        L_0x0040:
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0071
        L_0x0043:
            int r11 = r9.f3741u
            if (r11 != r0) goto L_0x0040
        L_0x0047:
            r11 = 1
            goto L_0x0071
        L_0x0049:
            int r11 = r9.f3741u
            if (r11 != 0) goto L_0x0040
            goto L_0x0047
        L_0x004e:
            int r11 = r9.f3741u
            if (r11 != r0) goto L_0x0040
        L_0x0052:
            r11 = -1
            goto L_0x0071
        L_0x0054:
            int r11 = r9.f3741u
            if (r11 != 0) goto L_0x0040
        L_0x0058:
            goto L_0x0052
        L_0x0059:
            int r11 = r9.f3741u
            if (r11 != r0) goto L_0x005e
            goto L_0x0047
        L_0x005e:
            boolean r11 = r9.n0()
            if (r11 == 0) goto L_0x0047
            goto L_0x0052
        L_0x0065:
            int r11 = r9.f3741u
            if (r11 != r0) goto L_0x006a
            goto L_0x0058
        L_0x006a:
            boolean r11 = r9.n0()
            if (r11 == 0) goto L_0x0052
            goto L_0x0047
        L_0x0071:
            if (r11 != r3) goto L_0x0075
            goto L_0x0162
        L_0x0075:
            android.view.ViewGroup$LayoutParams r3 = r10.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r3
            boolean r4 = r3.f3748f
            androidx.recyclerview.widget.b0 r3 = r3.f3747e
            if (r11 != r0) goto L_0x0086
            int r5 = r9.i0()
            goto L_0x008a
        L_0x0086:
            int r5 = r9.h0()
        L_0x008a:
            r9.z0(r5, r13)
            r9.x0(r11)
            androidx.recyclerview.widget.s r6 = r9.f3743w
            int r7 = r6.f3883d
            int r7 = r7 + r5
            r6.f3882c = r7
            androidx.recyclerview.widget.z r7 = r9.f3739s
            int r7 = r7.l()
            float r7 = (float) r7
            r8 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r7 = r7 * r8
            int r7 = (int) r7
            r6.f3881b = r7
            r6.h = r0
            r7 = 0
            r6.f3880a = r7
            r9.c0(r12, r6, r13)
            boolean r12 = r9.f3745y
            r9.f3728E = r12
            if (r4 != 0) goto L_0x00bd
            android.view.View r12 = r3.i(r5, r11)
            if (r12 == 0) goto L_0x00bd
            if (r12 == r10) goto L_0x00bd
            return r12
        L_0x00bd:
            boolean r12 = r9.q0(r11)
            if (r12 == 0) goto L_0x00d8
            int r12 = r9.f3737q
            int r12 = r12 - r0
        L_0x00c6:
            if (r12 < 0) goto L_0x00ed
            androidx.recyclerview.widget.b0[] r13 = r9.f3738r
            r13 = r13[r12]
            android.view.View r13 = r13.i(r5, r11)
            if (r13 == 0) goto L_0x00d5
            if (r13 == r10) goto L_0x00d5
            return r13
        L_0x00d5:
            int r12 = r12 + -1
            goto L_0x00c6
        L_0x00d8:
            r12 = 0
        L_0x00d9:
            int r13 = r9.f3737q
            if (r12 >= r13) goto L_0x00ed
            androidx.recyclerview.widget.b0[] r13 = r9.f3738r
            r13 = r13[r12]
            android.view.View r13 = r13.i(r5, r11)
            if (r13 == 0) goto L_0x00ea
            if (r13 == r10) goto L_0x00ea
            return r13
        L_0x00ea:
            int r12 = r12 + 1
            goto L_0x00d9
        L_0x00ed:
            boolean r12 = r9.f3744x
            r12 = r12 ^ r0
            if (r11 != r2) goto L_0x00f4
            r13 = 1
            goto L_0x00f5
        L_0x00f4:
            r13 = 0
        L_0x00f5:
            if (r12 != r13) goto L_0x00f9
            r12 = 1
            goto L_0x00fa
        L_0x00f9:
            r12 = 0
        L_0x00fa:
            if (r4 != 0) goto L_0x0110
            if (r12 == 0) goto L_0x0103
            int r13 = r3.e()
            goto L_0x0107
        L_0x0103:
            int r13 = r3.f()
        L_0x0107:
            android.view.View r13 = r9.m(r13)
            if (r13 == 0) goto L_0x0110
            if (r13 == r10) goto L_0x0110
            return r13
        L_0x0110:
            boolean r11 = r9.q0(r11)
            if (r11 == 0) goto L_0x013f
            int r11 = r9.f3737q
            int r11 = r11 - r0
        L_0x0119:
            if (r11 < 0) goto L_0x0162
            int r13 = r3.f3780e
            if (r11 != r13) goto L_0x0120
            goto L_0x013c
        L_0x0120:
            if (r12 == 0) goto L_0x012b
            androidx.recyclerview.widget.b0[] r13 = r9.f3738r
            r13 = r13[r11]
            int r13 = r13.e()
            goto L_0x0133
        L_0x012b:
            androidx.recyclerview.widget.b0[] r13 = r9.f3738r
            r13 = r13[r11]
            int r13 = r13.f()
        L_0x0133:
            android.view.View r13 = r9.m(r13)
            if (r13 == 0) goto L_0x013c
            if (r13 == r10) goto L_0x013c
            return r13
        L_0x013c:
            int r11 = r11 + -1
            goto L_0x0119
        L_0x013f:
            int r11 = r9.f3737q
            if (r7 >= r11) goto L_0x0162
            if (r12 == 0) goto L_0x014e
            androidx.recyclerview.widget.b0[] r11 = r9.f3738r
            r11 = r11[r7]
            int r11 = r11.e()
            goto L_0x0156
        L_0x014e:
            androidx.recyclerview.widget.b0[] r11 = r9.f3738r
            r11 = r11[r7]
            int r11 = r11.f()
        L_0x0156:
            android.view.View r11 = r9.m(r11)
            if (r11 == 0) goto L_0x015f
            if (r11 == r10) goto L_0x015f
            return r11
        L_0x015f:
            int r7 = r7 + 1
            goto L_0x013f
        L_0x0162:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.H(android.view.View, int, androidx.recyclerview.widget.RecyclerView$k, androidx.recyclerview.widget.RecyclerView$m):android.view.View");
    }

    public final Parcelable J() {
        int i2;
        View view;
        int i3;
        int k2;
        int[] iArr;
        b bVar = this.f3730G;
        if (bVar != null) {
            return new b(bVar);
        }
        b bVar2 = new b();
        bVar2.h = this.f3744x;
        bVar2.f3756i = this.f3728E;
        bVar2.f3757j = this.f3729F;
        Z z2 = this.f3726C;
        if (z2 == null || (iArr = z2.f3768a) == null) {
            bVar2.f3753e = 0;
        } else {
            bVar2.f3754f = iArr;
            bVar2.f3753e = iArr.length;
            bVar2.f3755g = z2.f3769b;
        }
        int i4 = -1;
        if (r() > 0) {
            if (this.f3728E) {
                i2 = i0();
            } else {
                i2 = h0();
            }
            bVar2.f3749a = i2;
            if (this.f3745y) {
                view = d0(true);
            } else {
                view = e0(true);
            }
            if (view != null) {
                i4 = RecyclerView.f.C(view);
            }
            bVar2.f3750b = i4;
            int i5 = this.f3737q;
            bVar2.f3751c = i5;
            bVar2.f3752d = new int[i5];
            for (int i6 = 0; i6 < this.f3737q; i6++) {
                if (this.f3728E) {
                    i3 = this.f3738r[i6].h(Integer.MIN_VALUE);
                    if (i3 != Integer.MIN_VALUE) {
                        k2 = this.f3739s.g();
                    } else {
                        bVar2.f3752d[i6] = i3;
                    }
                } else {
                    i3 = this.f3738r[i6].j(Integer.MIN_VALUE);
                    if (i3 != Integer.MIN_VALUE) {
                        k2 = this.f3739s.k();
                    } else {
                        bVar2.f3752d[i6] = i3;
                    }
                }
                i3 -= k2;
                bVar2.f3752d[i6] = i3;
            }
            return bVar2;
        }
        bVar2.f3749a = -1;
        bVar2.f3750b = -1;
        bVar2.f3751c = 0;
        return bVar2;
    }

    public final int O(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        return w0(i2, kVar, mVar);
    }

    public final int P(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        return w0(i2, kVar, mVar);
    }

    public final boolean X() {
        if (this.f3730G == null) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        int i2;
        int i3;
        int i4;
        if (!(r() == 0 || this.f3727D == 0 || !this.f3644g)) {
            if (this.f3745y) {
                i3 = i0();
                i2 = h0();
            } else {
                i3 = h0();
                i2 = i0();
            }
            Z z2 = this.f3726C;
            if (i3 == 0 && m0() != null) {
                int[] iArr = z2.f3768a;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                z2.f3769b = null;
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            } else if (this.f3734K) {
                if (this.f3745y) {
                    i4 = -1;
                } else {
                    i4 = 1;
                }
                int i5 = i2 + 1;
                q c3 = z2.c(i3, i5, i4);
                if (c3 == null) {
                    this.f3734K = false;
                    z2.b(i5);
                    return false;
                }
                q c4 = z2.c(i3, c3.f5912a, i4 * -1);
                if (c4 == null) {
                    z2.b(c3.f5912a);
                } else {
                    z2.b(c4.f5912a + 1);
                }
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            }
        }
        return false;
    }

    public final int Z(RecyclerView.m mVar) {
        if (r() == 0) {
            return 0;
        }
        C0335z zVar = this.f3739s;
        boolean z2 = !this.f3735L;
        return U.a(mVar, zVar, e0(z2), d0(z2), this, this.f3735L);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (r4 != r3.f3745y) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000a, code lost:
        if (r3.f3745y != false) goto L_0x000c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.PointF a(int r4) {
        /*
            r3 = this;
            int r0 = r3.r()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto L_0x000e
            boolean r4 = r3.f3745y
            if (r4 == 0) goto L_0x001b
        L_0x000c:
            r1 = 1
            goto L_0x001b
        L_0x000e:
            int r0 = r3.h0()
            if (r4 >= r0) goto L_0x0016
            r4 = 1
            goto L_0x0017
        L_0x0016:
            r4 = 0
        L_0x0017:
            boolean r0 = r3.f3745y
            if (r4 == r0) goto L_0x000c
        L_0x001b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L_0x0024
            r4 = 0
            return r4
        L_0x0024:
            int r0 = r3.f3741u
            r2 = 0
            if (r0 != 0) goto L_0x002f
            float r0 = (float) r1
            r4.x = r0
            r4.y = r2
            return r4
        L_0x002f:
            r4.x = r2
            float r0 = (float) r1
            r4.y = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(int):android.graphics.PointF");
    }

    public final int a0(RecyclerView.m mVar) {
        if (r() == 0) {
            return 0;
        }
        C0335z zVar = this.f3739s;
        boolean z2 = !this.f3735L;
        return U.b(mVar, zVar, e0(z2), d0(z2), this, this.f3735L, this.f3745y);
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (this.f3730G == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final int b0(RecyclerView.m mVar) {
        if (r() == 0) {
            return 0;
        }
        C0335z zVar = this.f3739s;
        boolean z2 = !this.f3735L;
        return U.c(mVar, zVar, e0(z2), d0(z2), this, this.f3735L);
    }

    public final boolean c() {
        if (this.f3741u == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r6v17, types: [m0.q, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v19, types: [m0.q, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0384  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c0(androidx.recyclerview.widget.RecyclerView.k r23, androidx.recyclerview.widget.C0328s r24, androidx.recyclerview.widget.RecyclerView.m r25) {
        /*
            r22 = this;
            r0 = r22
            r6 = r23
            r7 = r24
            java.util.BitSet r1 = r0.f3746z
            int r2 = r0.f3737q
            r8 = 0
            r9 = 1
            r1.set(r8, r2, r9)
            androidx.recyclerview.widget.s r10 = r0.f3743w
            boolean r1 = r10.f3887i
            if (r1 == 0) goto L_0x0020
            int r1 = r7.f3884e
            if (r1 != r9) goto L_0x001d
            r13 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x0031
        L_0x001d:
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0031
        L_0x0020:
            int r1 = r7.f3884e
            if (r1 != r9) goto L_0x002b
            int r1 = r7.f3886g
            int r2 = r7.f3881b
            int r1 = r1 + r2
        L_0x0029:
            r13 = r1
            goto L_0x0031
        L_0x002b:
            int r1 = r7.f3885f
            int r2 = r7.f3881b
            int r1 = r1 - r2
            goto L_0x0029
        L_0x0031:
            int r1 = r7.f3884e
            r0.y0(r1, r13)
            boolean r1 = r0.f3745y
            if (r1 == 0) goto L_0x0042
            androidx.recyclerview.widget.z r1 = r0.f3739s
            int r1 = r1.g()
        L_0x0040:
            r14 = r1
            goto L_0x0049
        L_0x0042:
            androidx.recyclerview.widget.z r1 = r0.f3739s
            int r1 = r1.k()
            goto L_0x0040
        L_0x0049:
            r1 = 0
        L_0x004a:
            int r2 = r7.f3882c
            if (r2 < 0) goto L_0x0056
            int r3 = r25.b()
            if (r2 >= r3) goto L_0x0056
            r2 = 1
            goto L_0x0057
        L_0x0056:
            r2 = 0
        L_0x0057:
            r3 = -1
            if (r2 == 0) goto L_0x0382
            boolean r2 = r10.f3887i
            if (r2 != 0) goto L_0x0066
            java.util.BitSet r2 = r0.f3746z
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0382
        L_0x0066:
            int r1 = r7.f3882c
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            androidx.recyclerview.widget.RecyclerView$o r1 = r6.i(r4, r1)
            android.view.View r1 = r1.f3700a
            int r2 = r7.f3882c
            int r4 = r7.f3883d
            int r2 = r2 + r4
            r7.f3882c = r2
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            r15 = r2
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r15 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r15
            androidx.recyclerview.widget.RecyclerView$o r2 = r15.f3657a
            int r2 = r2.b()
            androidx.recyclerview.widget.Z r4 = r0.f3726C
            int[] r5 = r4.f3768a
            if (r5 == 0) goto L_0x0094
            int r11 = r5.length
            if (r2 < r11) goto L_0x0091
            goto L_0x0094
        L_0x0091:
            r5 = r5[r2]
            goto L_0x0095
        L_0x0094:
            r5 = -1
        L_0x0095:
            if (r5 != r3) goto L_0x0099
            r11 = 1
            goto L_0x009a
        L_0x0099:
            r11 = 0
        L_0x009a:
            if (r11 == 0) goto L_0x0108
            boolean r5 = r15.f3748f
            if (r5 == 0) goto L_0x00a5
            androidx.recyclerview.widget.b0[] r5 = r0.f3738r
            r5 = r5[r8]
            goto L_0x00fd
        L_0x00a5:
            int r5 = r7.f3884e
            boolean r5 = r0.q0(r5)
            if (r5 == 0) goto L_0x00b4
            int r5 = r0.f3737q
            int r5 = r5 - r9
            r12 = -1
            r16 = -1
            goto L_0x00ba
        L_0x00b4:
            int r5 = r0.f3737q
            r12 = r5
            r5 = 0
            r16 = 1
        L_0x00ba:
            int r3 = r7.f3884e
            r17 = 0
            if (r3 != r9) goto L_0x00e1
            androidx.recyclerview.widget.z r3 = r0.f3739s
            int r3 = r3.k()
            r8 = 2147483647(0x7fffffff, float:NaN)
        L_0x00c9:
            if (r5 == r12) goto L_0x00de
            androidx.recyclerview.widget.b0[] r9 = r0.f3738r
            r9 = r9[r5]
            r20 = r5
            int r5 = r9.h(r3)
            if (r5 >= r8) goto L_0x00da
            r8 = r5
            r17 = r9
        L_0x00da:
            int r5 = r20 + r16
            r9 = 1
            goto L_0x00c9
        L_0x00de:
            r5 = r17
            goto L_0x00fd
        L_0x00e1:
            androidx.recyclerview.widget.z r3 = r0.f3739s
            int r3 = r3.g()
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x00e9:
            if (r5 == r12) goto L_0x00de
            androidx.recyclerview.widget.b0[] r9 = r0.f3738r
            r9 = r9[r5]
            r20 = r5
            int r5 = r9.j(r3)
            if (r5 <= r8) goto L_0x00fa
            r8 = r5
            r17 = r9
        L_0x00fa:
            int r5 = r20 + r16
            goto L_0x00e9
        L_0x00fd:
            r4.a(r2)
            int[] r3 = r4.f3768a
            int r8 = r5.f3780e
            r3[r2] = r8
        L_0x0106:
            r8 = r5
            goto L_0x010d
        L_0x0108:
            androidx.recyclerview.widget.b0[] r3 = r0.f3738r
            r5 = r3[r5]
            goto L_0x0106
        L_0x010d:
            r15.f3747e = r8
            int r3 = r7.f3884e
            r5 = 1
            if (r3 != r5) goto L_0x0118
            r0.addView(r1)
            goto L_0x011c
        L_0x0118:
            r3 = 0
            r0.addView(r1, r3)
        L_0x011c:
            boolean r3 = r15.f3748f
            if (r3 == 0) goto L_0x015c
            int r3 = r0.f3741u
            if (r3 != r5) goto L_0x0141
            int r3 = r0.f3731H
            int r9 = r0.f3652p
            int r12 = r0.f3650n
            int r16 = r0.B()
            int r17 = r0.y()
            r20 = r11
            int r11 = r17 + r16
            int r6 = r15.height
            int r6 = androidx.recyclerview.widget.RecyclerView.f.s(r5, r9, r12, r11, r6)
            r0.o0(r1, r3, r6)
        L_0x013f:
            r12 = 1
            goto L_0x01a7
        L_0x0141:
            r20 = r11
            int r3 = r0.f3651o
            int r6 = r0.f3649m
            int r9 = r0.z()
            int r11 = r0.A()
            int r11 = r11 + r9
            int r9 = r15.width
            int r3 = androidx.recyclerview.widget.RecyclerView.f.s(r5, r3, r6, r11, r9)
            int r6 = r0.f3731H
            r0.o0(r1, r3, r6)
            goto L_0x013f
        L_0x015c:
            r20 = r11
            int r3 = r0.f3741u
            if (r3 != r5) goto L_0x0185
            int r3 = r0.f3742v
            int r5 = r0.f3649m
            int r6 = r15.width
            r9 = 0
            int r3 = androidx.recyclerview.widget.RecyclerView.f.s(r9, r3, r5, r9, r6)
            int r5 = r0.f3652p
            int r6 = r0.f3650n
            int r9 = r0.B()
            int r11 = r0.y()
            int r11 = r11 + r9
            int r9 = r15.height
            r12 = 1
            int r5 = androidx.recyclerview.widget.RecyclerView.f.s(r12, r5, r6, r11, r9)
            r0.o0(r1, r3, r5)
            goto L_0x01a7
        L_0x0185:
            r12 = 1
            int r3 = r0.f3651o
            int r5 = r0.f3649m
            int r6 = r0.z()
            int r9 = r0.A()
            int r9 = r9 + r6
            int r6 = r15.width
            int r3 = androidx.recyclerview.widget.RecyclerView.f.s(r12, r3, r5, r9, r6)
            int r5 = r0.f3742v
            int r6 = r0.f3650n
            int r9 = r15.height
            r11 = 0
            int r5 = androidx.recyclerview.widget.RecyclerView.f.s(r11, r5, r6, r11, r9)
            r0.o0(r1, r3, r5)
        L_0x01a7:
            int r3 = r7.f3884e
            if (r3 != r12) goto L_0x01ef
            boolean r3 = r15.f3748f
            if (r3 == 0) goto L_0x01b4
            int r3 = r0.j0(r14)
            goto L_0x01b8
        L_0x01b4:
            int r3 = r8.h(r14)
        L_0x01b8:
            androidx.recyclerview.widget.z r5 = r0.f3739s
            int r5 = r5.c(r1)
            int r5 = r5 + r3
            if (r20 == 0) goto L_0x0234
            boolean r6 = r15.f3748f
            if (r6 == 0) goto L_0x0234
            m0.q r6 = new m0.q
            r6.<init>()
            int r9 = r0.f3737q
            int[] r9 = new int[r9]
            r6.f5914c = r9
            r9 = 0
        L_0x01d1:
            int r11 = r0.f3737q
            if (r9 >= r11) goto L_0x01e6
            int[] r11 = r6.f5914c
            androidx.recyclerview.widget.b0[] r12 = r0.f3738r
            r12 = r12[r9]
            int r12 = r12.h(r3)
            int r12 = r3 - r12
            r11[r9] = r12
            int r9 = r9 + 1
            goto L_0x01d1
        L_0x01e6:
            r9 = -1
            r6.f5913b = r9
            r6.f5912a = r2
            r4.addFullSpanItem(r6)
            goto L_0x0234
        L_0x01ef:
            boolean r3 = r15.f3748f
            if (r3 == 0) goto L_0x01f9
            int r3 = r0.k0(r14)
        L_0x01f7:
            r5 = r3
            goto L_0x01fe
        L_0x01f9:
            int r3 = r8.j(r14)
            goto L_0x01f7
        L_0x01fe:
            androidx.recyclerview.widget.z r3 = r0.f3739s
            int r3 = r3.c(r1)
            int r3 = r5 - r3
            if (r20 == 0) goto L_0x0234
            boolean r6 = r15.f3748f
            if (r6 == 0) goto L_0x0234
            m0.q r6 = new m0.q
            r6.<init>()
            int r9 = r0.f3737q
            int[] r9 = new int[r9]
            r6.f5914c = r9
            r9 = 0
        L_0x0218:
            int r11 = r0.f3737q
            if (r9 >= r11) goto L_0x022c
            int[] r11 = r6.f5914c
            androidx.recyclerview.widget.b0[] r12 = r0.f3738r
            r12 = r12[r9]
            int r12 = r12.j(r5)
            int r12 = r12 - r5
            r11[r9] = r12
            int r9 = r9 + 1
            goto L_0x0218
        L_0x022c:
            r12 = 1
            r6.f5913b = r12
            r6.f5912a = r2
            r4.addFullSpanItem(r6)
        L_0x0234:
            boolean r6 = r15.f3748f
            if (r6 == 0) goto L_0x02a3
            int r6 = r7.f3883d
            r9 = -1
            if (r6 != r9) goto L_0x02a3
            if (r20 == 0) goto L_0x0245
            r12 = 1
            r0.f3734K = r12
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x02a6
        L_0x0245:
            r12 = 1
            int r6 = r7.f3884e
            if (r6 != r12) goto L_0x0272
            androidx.recyclerview.widget.b0[] r6 = r0.f3738r
            r18 = 0
            r6 = r6[r18]
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            int r6 = r6.h(r9)
            r11 = 1
        L_0x0257:
            int r12 = r0.f3737q
            if (r11 >= r12) goto L_0x026c
            androidx.recyclerview.widget.b0[] r12 = r0.f3738r
            r12 = r12[r11]
            int r12 = r12.h(r9)
            if (r12 == r6) goto L_0x0269
            r19 = 0
        L_0x0267:
            r12 = 1
            goto L_0x026f
        L_0x0269:
            int r11 = r11 + 1
            goto L_0x0257
        L_0x026c:
            r19 = 1
            goto L_0x0267
        L_0x026f:
            r6 = r19 ^ 1
            goto L_0x0296
        L_0x0272:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            androidx.recyclerview.widget.b0[] r6 = r0.f3738r
            r18 = 0
            r6 = r6[r18]
            int r6 = r6.j(r9)
            r11 = 1
        L_0x027f:
            int r12 = r0.f3737q
            if (r11 >= r12) goto L_0x0293
            androidx.recyclerview.widget.b0[] r12 = r0.f3738r
            r12 = r12[r11]
            int r12 = r12.j(r9)
            if (r12 == r6) goto L_0x0290
            r19 = 0
            goto L_0x0267
        L_0x0290:
            int r11 = r11 + 1
            goto L_0x027f
        L_0x0293:
            r19 = 1
            goto L_0x0267
        L_0x0296:
            if (r6 == 0) goto L_0x02a6
            m0.q r2 = r4.d(r2)
            if (r2 == 0) goto L_0x02a0
            r2.f5915d = r12
        L_0x02a0:
            r0.f3734K = r12
            goto L_0x02a6
        L_0x02a3:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r12 = 1
        L_0x02a6:
            int r2 = r7.f3884e
            if (r2 != r12) goto L_0x02c3
            boolean r2 = r15.f3748f
            if (r2 == 0) goto L_0x02bd
            int r2 = r0.f3737q
            int r2 = r2 - r12
        L_0x02b1:
            if (r2 < 0) goto L_0x02de
            androidx.recyclerview.widget.b0[] r4 = r0.f3738r
            r4 = r4[r2]
            r4.a(r1)
            int r2 = r2 + -1
            goto L_0x02b1
        L_0x02bd:
            androidx.recyclerview.widget.b0 r2 = r15.f3747e
            r2.a(r1)
            goto L_0x02de
        L_0x02c3:
            boolean r2 = r15.f3748f
            if (r2 == 0) goto L_0x02d9
            int r2 = r0.f3737q
            r19 = 1
            int r2 = r2 + -1
        L_0x02cd:
            if (r2 < 0) goto L_0x02de
            androidx.recyclerview.widget.b0[] r4 = r0.f3738r
            r4 = r4[r2]
            r4.m(r1)
            int r2 = r2 + -1
            goto L_0x02cd
        L_0x02d9:
            androidx.recyclerview.widget.b0 r2 = r15.f3747e
            r2.m(r1)
        L_0x02de:
            boolean r2 = r0.n0()
            if (r2 == 0) goto L_0x0313
            int r2 = r0.f3741u
            r12 = 1
            if (r2 != r12) goto L_0x0313
            boolean r2 = r15.f3748f
            if (r2 == 0) goto L_0x02f4
            androidx.recyclerview.widget.z r2 = r0.f3740t
            int r2 = r2.g()
            goto L_0x0305
        L_0x02f4:
            androidx.recyclerview.widget.z r2 = r0.f3740t
            int r2 = r2.g()
            int r4 = r0.f3737q
            int r4 = r4 - r12
            int r6 = r8.f3780e
            int r4 = r4 - r6
            int r6 = r0.f3742v
            int r4 = r4 * r6
            int r2 = r2 - r4
        L_0x0305:
            androidx.recyclerview.widget.z r4 = r0.f3740t
            int r4 = r4.c(r1)
            int r4 = r2 - r4
        L_0x030d:
            r21 = r4
            r4 = r2
            r2 = r21
            goto L_0x0334
        L_0x0313:
            boolean r2 = r15.f3748f
            if (r2 == 0) goto L_0x031f
            androidx.recyclerview.widget.z r2 = r0.f3740t
            int r2 = r2.k()
            r4 = r2
            goto L_0x032c
        L_0x031f:
            int r2 = r8.f3780e
            int r4 = r0.f3742v
            int r2 = r2 * r4
            androidx.recyclerview.widget.z r4 = r0.f3740t
            int r4 = r4.k()
            int r4 = r4 + r2
        L_0x032c:
            androidx.recyclerview.widget.z r2 = r0.f3740t
            int r2 = r2.c(r1)
            int r2 = r2 + r4
            goto L_0x030d
        L_0x0334:
            int r6 = r0.f3741u
            r12 = 1
            if (r6 != r12) goto L_0x033f
            r0.layoutDecoratedWithMargins(r1, r2, r3, r4, r5)
            r0 = r22
            goto L_0x034c
        L_0x033f:
            r21 = r3
            r3 = r2
            r2 = r21
            r21 = r5
            r5 = r4
            r4 = r21
            r0.layoutDecoratedWithMargins(r1, r2, r3, r4, r5)
        L_0x034c:
            boolean r2 = r15.f3748f
            if (r2 == 0) goto L_0x0358
            int r2 = r10.f3884e
            r0.y0(r2, r13)
        L_0x0355:
            r6 = r23
            goto L_0x035e
        L_0x0358:
            int r2 = r10.f3884e
            r0.A0(r8, r2, r13)
            goto L_0x0355
        L_0x035e:
            r0.s0(r6, r10)
            boolean r2 = r10.h
            if (r2 == 0) goto L_0x037d
            boolean r1 = r1.hasFocusable()
            if (r1 == 0) goto L_0x037d
            boolean r1 = r15.f3748f
            if (r1 == 0) goto L_0x0375
            java.util.BitSet r1 = r0.f3746z
            r1.clear()
            goto L_0x037d
        L_0x0375:
            java.util.BitSet r1 = r0.f3746z
            int r2 = r8.f3780e
            r3 = 0
            r1.set(r2, r3)
        L_0x037d:
            r1 = 1
            r8 = 0
            r9 = 1
            goto L_0x004a
        L_0x0382:
            if (r1 != 0) goto L_0x0387
            r0.s0(r6, r10)
        L_0x0387:
            int r1 = r10.f3884e
            r9 = -1
            if (r1 != r9) goto L_0x039e
            androidx.recyclerview.widget.z r1 = r0.f3739s
            int r1 = r1.k()
            int r1 = r0.k0(r1)
            androidx.recyclerview.widget.z r2 = r0.f3739s
            int r2 = r2.k()
            int r2 = r2 - r1
            goto L_0x03b0
        L_0x039e:
            androidx.recyclerview.widget.z r1 = r0.f3739s
            int r1 = r1.g()
            int r1 = r0.j0(r1)
            androidx.recyclerview.widget.z r2 = r0.f3739s
            int r2 = r2.g()
            int r2 = r1 - r2
        L_0x03b0:
            if (r2 <= 0) goto L_0x03b9
            int r1 = r7.f3881b
            int r1 = java.lang.Math.min(r1, r2)
            return r1
        L_0x03b9:
            r18 = 0
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.c0(androidx.recyclerview.widget.RecyclerView$k, androidx.recyclerview.widget.s, androidx.recyclerview.widget.RecyclerView$m):int");
    }

    public void collectAdjacentPrefetchPositions(int i2, int i3, RecyclerView.m mVar, L l2) {
        C0328s sVar;
        int h;
        int i4;
        if (this.f3741u != 0) {
            i2 = i3;
        }
        if (r() != 0 && i2 != 0) {
            r0(i2, mVar);
            int[] iArr = this.f3736M;
            if (iArr == null || iArr.length < this.f3737q) {
                this.f3736M = new int[this.f3737q];
            }
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int i8 = this.f3737q;
                sVar = this.f3743w;
                if (i6 >= i8) {
                    break;
                }
                if (sVar.f3883d == -1) {
                    h = sVar.f3885f;
                    i4 = this.f3738r[i6].j(h);
                } else {
                    h = this.f3738r[i6].h(sVar.f3886g);
                    i4 = sVar.f3886g;
                }
                int i9 = h - i4;
                if (i9 >= 0) {
                    this.f3736M[i7] = i9;
                    i7++;
                }
                i6++;
            }
            Arrays.sort(this.f3736M, 0, i7);
            while (i5 < i7) {
                int i10 = sVar.f3882c;
                if (i10 >= 0 && i10 < mVar.b()) {
                    ((C0327q) l2).addPosition(sVar.f3882c, this.f3736M[i5]);
                    sVar.f3882c += sVar.f3883d;
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean d() {
        if (this.f3741u == 1) {
            return true;
        }
        return false;
    }

    public final View d0(boolean z2) {
        int k2 = this.f3739s.k();
        int g2 = this.f3739s.g();
        View view = null;
        for (int r2 = r() - 1; r2 >= 0; r2--) {
            View q2 = q(r2);
            int e2 = this.f3739s.e(q2);
            int b3 = this.f3739s.b(q2);
            if (b3 > k2 && e2 < g2) {
                if (b3 <= g2 || !z2) {
                    return q2;
                }
                if (view == null) {
                    view = q2;
                }
            }
        }
        return view;
    }

    public final boolean e(RecyclerView.g gVar) {
        return gVar instanceof a;
    }

    public final View e0(boolean z2) {
        int k2 = this.f3739s.k();
        int g2 = this.f3739s.g();
        int r2 = r();
        View view = null;
        for (int i2 = 0; i2 < r2; i2++) {
            View q2 = q(i2);
            int e2 = this.f3739s.e(q2);
            if (this.f3739s.b(q2) > k2 && e2 < g2) {
                if (e2 >= k2 || !z2) {
                    return q2;
                }
                if (view == null) {
                    view = q2;
                }
            }
        }
        return view;
    }

    public final void f0(RecyclerView.k kVar, RecyclerView.m mVar, boolean z2) {
        int g2;
        int j02 = j0(Integer.MIN_VALUE);
        if (j02 != Integer.MIN_VALUE && (g2 = this.f3739s.g() - j02) > 0) {
            int i2 = g2 - (-w0(-g2, kVar, mVar));
            if (z2 && i2 > 0) {
                this.f3739s.offsetChildren(i2);
            }
        }
    }

    public final int g(RecyclerView.m mVar) {
        return Z(mVar);
    }

    public final void g0(RecyclerView.k kVar, RecyclerView.m mVar, boolean z2) {
        int k2;
        int k02 = k0(Integer.MAX_VALUE);
        if (k02 != Integer.MAX_VALUE && (k2 = k02 - this.f3739s.k()) > 0) {
            int w02 = k2 - w0(k2, kVar, mVar);
            if (z2 && w02 > 0) {
                this.f3739s.offsetChildren(-w02);
            }
        }
    }

    public final int h(RecyclerView.m mVar) {
        return a0(mVar);
    }

    public final int h0() {
        if (r() == 0) {
            return 0;
        }
        return RecyclerView.f.C(q(0));
    }

    public final int i(RecyclerView.m mVar) {
        return b0(mVar);
    }

    public final int i0() {
        int r2 = r();
        if (r2 == 0) {
            return 0;
        }
        return RecyclerView.f.C(q(r2 - 1));
    }

    public void invalidateSpanAssignments() {
        Z z2 = this.f3726C;
        int[] iArr = z2.f3768a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        z2.f3769b = null;
        requestLayout();
    }

    public final int j(RecyclerView.m mVar) {
        return Z(mVar);
    }

    public final int j0(int i2) {
        int h = this.f3738r[0].h(i2);
        for (int i3 = 1; i3 < this.f3737q; i3++) {
            int h2 = this.f3738r[i3].h(i2);
            if (h2 > h) {
                h = h2;
            }
        }
        return h;
    }

    public final int k(RecyclerView.m mVar) {
        return a0(mVar);
    }

    public final int k0(int i2) {
        int j2 = this.f3738r[0].j(i2);
        for (int i3 = 1; i3 < this.f3737q; i3++) {
            int j3 = this.f3738r[i3].j(i2);
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    public final int l(RecyclerView.m mVar) {
        return b0(mVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l0(int r8, int r9, int r10) {
        /*
            r7 = this;
            boolean r0 = r7.f3745y
            if (r0 == 0) goto L_0x0009
            int r0 = r7.i0()
            goto L_0x000d
        L_0x0009:
            int r0 = r7.h0()
        L_0x000d:
            r1 = 8
            if (r10 != r1) goto L_0x001b
            if (r8 >= r9) goto L_0x0017
            int r2 = r9 + 1
        L_0x0015:
            r3 = r8
            goto L_0x001e
        L_0x0017:
            int r2 = r8 + 1
            r3 = r9
            goto L_0x001e
        L_0x001b:
            int r2 = r8 + r9
            goto L_0x0015
        L_0x001e:
            androidx.recyclerview.widget.Z r4 = r7.f3726C
            r4.e(r3)
            r5 = 1
            if (r10 == r5) goto L_0x0037
            r6 = 2
            if (r10 == r6) goto L_0x0033
            if (r10 == r1) goto L_0x002c
            goto L_0x003a
        L_0x002c:
            r4.g(r8, r5)
            r4.f(r9, r5)
            goto L_0x003a
        L_0x0033:
            r4.g(r8, r9)
            goto L_0x003a
        L_0x0037:
            r4.f(r8, r9)
        L_0x003a:
            if (r2 > r0) goto L_0x003d
            goto L_0x004f
        L_0x003d:
            boolean r8 = r7.f3745y
            if (r8 == 0) goto L_0x0046
            int r8 = r7.h0()
            goto L_0x004a
        L_0x0046:
            int r8 = r7.i0()
        L_0x004a:
            if (r3 > r8) goto L_0x004f
            r7.requestLayout()
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.l0(int, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00c1, code lost:
        if (r10 == r11) goto L_0x00d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00d3, code lost:
        if (r10 == r11) goto L_0x00d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d7, code lost:
        r10 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00f5 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View m0() {
        /*
            r12 = this;
            int r0 = r12.r()
            int r1 = r0 + -1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f3737q
            r2.<init>(r3)
            int r3 = r12.f3737q
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.f3741u
            r6 = -1
            if (r3 != r5) goto L_0x0021
            boolean r3 = r12.n0()
            if (r3 == 0) goto L_0x0021
            r3 = 1
            goto L_0x0022
        L_0x0021:
            r3 = -1
        L_0x0022:
            boolean r7 = r12.f3745y
            if (r7 == 0) goto L_0x0028
            r0 = -1
            goto L_0x0029
        L_0x0028:
            r1 = 0
        L_0x0029:
            if (r1 >= r0) goto L_0x002c
            r6 = 1
        L_0x002c:
            if (r1 == r0) goto L_0x00f9
            android.view.View r7 = r12.q(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r8
            androidx.recyclerview.widget.b0 r9 = r8.f3747e
            int r9 = r9.f3780e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L_0x00a1
            androidx.recyclerview.widget.b0 r9 = r8.f3747e
            boolean r10 = r12.f3745y
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 == 0) goto L_0x0073
            int r10 = r9.f3778c
            if (r10 == r11) goto L_0x004f
            goto L_0x0054
        L_0x004f:
            r9.b()
            int r10 = r9.f3778c
        L_0x0054:
            androidx.recyclerview.widget.z r11 = r12.f3739s
            int r11 = r11.g()
            if (r10 >= r11) goto L_0x0096
            java.util.ArrayList r9 = r9.f3776a
            int r10 = r9.size()
            int r10 = r10 - r5
            java.lang.Object r9 = r9.get(r10)
            android.view.View r9 = (android.view.View) r9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r9
            boolean r9 = r9.f3748f
        L_0x0071:
            r9 = r9 ^ r5
            goto L_0x0097
        L_0x0073:
            int r10 = r9.f3777b
            if (r10 == r11) goto L_0x0078
            goto L_0x007d
        L_0x0078:
            r9.c()
            int r10 = r9.f3777b
        L_0x007d:
            androidx.recyclerview.widget.z r11 = r12.f3739s
            int r11 = r11.k()
            if (r10 <= r11) goto L_0x0096
            java.util.ArrayList r9 = r9.f3776a
            java.lang.Object r9 = r9.get(r4)
            android.view.View r9 = (android.view.View) r9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r9
            boolean r9 = r9.f3748f
            goto L_0x0071
        L_0x0096:
            r9 = 0
        L_0x0097:
            if (r9 == 0) goto L_0x009a
            goto L_0x00f5
        L_0x009a:
            androidx.recyclerview.widget.b0 r9 = r8.f3747e
            int r9 = r9.f3780e
            r2.clear(r9)
        L_0x00a1:
            boolean r9 = r8.f3748f
            if (r9 == 0) goto L_0x00a6
            goto L_0x00f6
        L_0x00a6:
            int r9 = r1 + r6
            if (r9 == r0) goto L_0x00f6
            android.view.View r9 = r12.q(r9)
            boolean r10 = r12.f3745y
            if (r10 == 0) goto L_0x00c4
            androidx.recyclerview.widget.z r10 = r12.f3739s
            int r10 = r10.b(r7)
            androidx.recyclerview.widget.z r11 = r12.f3739s
            int r11 = r11.b(r9)
            if (r10 >= r11) goto L_0x00c1
            goto L_0x00f5
        L_0x00c1:
            if (r10 != r11) goto L_0x00d7
            goto L_0x00d5
        L_0x00c4:
            androidx.recyclerview.widget.z r10 = r12.f3739s
            int r10 = r10.e(r7)
            androidx.recyclerview.widget.z r11 = r12.f3739s
            int r11 = r11.e(r9)
            if (r10 <= r11) goto L_0x00d3
            goto L_0x00f5
        L_0x00d3:
            if (r10 != r11) goto L_0x00d7
        L_0x00d5:
            r10 = 1
            goto L_0x00d8
        L_0x00d7:
            r10 = 0
        L_0x00d8:
            if (r10 == 0) goto L_0x00f6
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r9
            androidx.recyclerview.widget.b0 r8 = r8.f3747e
            int r8 = r8.f3780e
            androidx.recyclerview.widget.b0 r9 = r9.f3747e
            int r9 = r9.f3780e
            int r8 = r8 - r9
            if (r8 >= 0) goto L_0x00ed
            r8 = 1
            goto L_0x00ee
        L_0x00ed:
            r8 = 0
        L_0x00ee:
            if (r3 >= 0) goto L_0x00f2
            r9 = 1
            goto L_0x00f3
        L_0x00f2:
            r9 = 0
        L_0x00f3:
            if (r8 == r9) goto L_0x00f6
        L_0x00f5:
            return r7
        L_0x00f6:
            int r1 = r1 + r6
            goto L_0x002c
        L_0x00f9:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m0():android.view.View");
    }

    public final RecyclerView.g n() {
        if (this.f3741u == 0) {
            return new a(-2, -1);
        }
        return new a(-1, -2);
    }

    public final boolean n0() {
        if (x() == 1) {
            return true;
        }
        return false;
    }

    public final RecyclerView.g o(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    public final void o0(View view, int i2, int i3) {
        Rect rect = this.f3732I;
        calculateItemDecorationsForChild(view, rect);
        a aVar = (a) view.getLayoutParams();
        int B02 = B0(i2, aVar.leftMargin + rect.left, aVar.rightMargin + rect.right);
        int B03 = B0(i3, aVar.topMargin + rect.top, aVar.bottomMargin + rect.bottom);
        if (U(view, B02, B03, aVar)) {
            view.measure(B02, B03);
        }
    }

    public void offsetChildrenHorizontal(int i2) {
        super.offsetChildrenHorizontal(i2);
        for (int i3 = 0; i3 < this.f3737q; i3++) {
            b0 b0Var = this.f3738r[i3];
            int i4 = b0Var.f3777b;
            if (i4 != Integer.MIN_VALUE) {
                b0Var.f3777b = i4 + i2;
            }
            int i5 = b0Var.f3778c;
            if (i5 != Integer.MIN_VALUE) {
                b0Var.f3778c = i5 + i2;
            }
        }
    }

    public void offsetChildrenVertical(int i2) {
        super.offsetChildrenVertical(i2);
        for (int i3 = 0; i3 < this.f3737q; i3++) {
            b0 b0Var = this.f3738r[i3];
            int i4 = b0Var.f3777b;
            if (i4 != Integer.MIN_VALUE) {
                b0Var.f3777b = i4 + i2;
            }
            int i5 = b0Var.f3778c;
            if (i5 != Integer.MIN_VALUE) {
                b0Var.f3778c = i5 + i2;
            }
        }
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.k kVar) {
        super.onDetachedFromWindow(recyclerView, kVar);
        RecyclerView recyclerView2 = this.f3639b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.N);
        }
        for (int i2 = 0; i2 < this.f3737q; i2++) {
            this.f3738r[i2].d();
        }
        recyclerView.requestLayout();
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (r() > 0) {
            View e02 = e0(false);
            View d02 = d0(false);
            if (e02 != null && d02 != null) {
                int C2 = RecyclerView.f.C(e02);
                int C3 = RecyclerView.f.C(d02);
                if (C2 < C3) {
                    accessibilityEvent.setFromIndex(C2);
                    accessibilityEvent.setToIndex(C3);
                    return;
                }
                accessibilityEvent.setFromIndex(C3);
                accessibilityEvent.setToIndex(C2);
            }
        }
    }

    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.k kVar, RecyclerView.m mVar, View view, h hVar) {
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof a)) {
            I(view, hVar);
            return;
        }
        a aVar = (a) layoutParams;
        int i4 = 1;
        if (this.f3741u == 0) {
            b0 b0Var = aVar.f3747e;
            if (b0Var == null) {
                i3 = -1;
            } else {
                i3 = b0Var.f3780e;
            }
            if (aVar.f3748f) {
                i4 = this.f3737q;
            }
            hVar.setCollectionItemInfo(m.a(false, i3, i4, -1, -1));
            return;
        }
        b0 b0Var2 = aVar.f3747e;
        if (b0Var2 == null) {
            i2 = -1;
        } else {
            i2 = b0Var2.f3780e;
        }
        if (aVar.f3748f) {
            i4 = this.f3737q;
        }
        hVar.setCollectionItemInfo(m.a(false, -1, -1, i2, i4));
    }

    public void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        l0(i2, i3, 1);
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        Z z2 = this.f3726C;
        int[] iArr = z2.f3768a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        z2.f3769b = null;
        requestLayout();
    }

    public void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        l0(i2, i3, 8);
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        l0(i2, i3, 2);
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        l0(i2, i3, 4);
    }

    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.m mVar) {
        p0(kVar, mVar, true);
    }

    public void onLayoutCompleted(RecyclerView.m mVar) {
        super.onLayoutCompleted(mVar);
        this.f3724A = -1;
        this.f3725B = Integer.MIN_VALUE;
        this.f3730G = null;
        this.f3733J.a();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof b) {
            this.f3730G = (b) parcelable;
            requestLayout();
        }
    }

    public void onScrollStateChanged(int i2) {
        if (i2 == 0) {
            Y();
        }
    }

    public final RecyclerView.g p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new a(layoutParams);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0427, code lost:
        if (Y() != false) goto L_0x042b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0189, code lost:
        if (r0.f3745y != false) goto L_0x019b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0197, code lost:
        if (r12 != r0.f3745y) goto L_0x0199;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x019b, code lost:
        r12 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p0(androidx.recyclerview.widget.RecyclerView.k r17, androidx.recyclerview.widget.RecyclerView.m r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r3 = r0.f3730G
            r4 = -1
            m0.p r5 = r0.f3733J
            if (r3 != 0) goto L_0x0011
            int r3 = r0.f3724A
            if (r3 == r4) goto L_0x001e
        L_0x0011:
            int r3 = r2.b()
            if (r3 != 0) goto L_0x001e
            r16.removeAndRecycleAllViews(r17)
            r5.a()
            return
        L_0x001e:
            boolean r3 = r5.f5909e
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L_0x002f
            int r3 = r0.f3724A
            if (r3 != r4) goto L_0x002f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r3 = r0.f3730G
            if (r3 == 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r3 = 0
            goto L_0x0030
        L_0x002f:
            r3 = 1
        L_0x0030:
            androidx.recyclerview.widget.Z r8 = r0.f3726C
            r9 = 0
            androidx.recyclerview.widget.StaggeredGridLayoutManager r10 = r5.f5911g
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == 0) goto L_0x0211
            r5.a()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r12 = r0.f3730G
            if (r12 == 0) goto L_0x00b4
            int r13 = r12.f3751c
            if (r13 <= 0) goto L_0x0088
            int r14 = r0.f3737q
            if (r13 != r14) goto L_0x007a
            r12 = 0
        L_0x0049:
            int r13 = r0.f3737q
            if (r12 >= r13) goto L_0x0088
            androidx.recyclerview.widget.b0[] r13 = r0.f3738r
            r13 = r13[r12]
            r13.d()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r13 = r0.f3730G
            int[] r14 = r13.f3752d
            r14 = r14[r12]
            if (r14 == r11) goto L_0x006f
            boolean r13 = r13.f3756i
            if (r13 == 0) goto L_0x0068
            androidx.recyclerview.widget.z r13 = r0.f3739s
            int r13 = r13.g()
        L_0x0066:
            int r14 = r14 + r13
            goto L_0x006f
        L_0x0068:
            androidx.recyclerview.widget.z r13 = r0.f3739s
            int r13 = r13.k()
            goto L_0x0066
        L_0x006f:
            androidx.recyclerview.widget.b0[] r13 = r0.f3738r
            r13 = r13[r12]
            r13.f3777b = r14
            r13.f3778c = r14
            int r12 = r12 + 1
            goto L_0x0049
        L_0x007a:
            r12.f3752d = r9
            r12.f3751c = r6
            r12.f3753e = r6
            r12.f3754f = r9
            r12.f3755g = r9
            int r13 = r12.f3750b
            r12.f3749a = r13
        L_0x0088:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r12 = r0.f3730G
            boolean r13 = r12.f3757j
            r0.f3729F = r13
            boolean r12 = r12.h
            r0.setReverseLayout(r12)
            r0.v0()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r12 = r0.f3730G
            int r13 = r12.f3749a
            if (r13 == r4) goto L_0x00a3
            r0.f3724A = r13
            boolean r13 = r12.f3756i
            r5.f5907c = r13
            goto L_0x00a7
        L_0x00a3:
            boolean r13 = r0.f3745y
            r5.f5907c = r13
        L_0x00a7:
            int r13 = r12.f3753e
            if (r13 <= r7) goto L_0x00bb
            int[] r13 = r12.f3754f
            r8.f3768a = r13
            java.util.ArrayList r12 = r12.f3755g
            r8.f3769b = r12
            goto L_0x00bb
        L_0x00b4:
            r0.v0()
            boolean r12 = r0.f3745y
            r5.f5907c = r12
        L_0x00bb:
            boolean r12 = r2.h
            if (r12 != 0) goto L_0x01ce
            int r12 = r0.f3724A
            if (r12 != r4) goto L_0x00c5
            goto L_0x01ce
        L_0x00c5:
            if (r12 < 0) goto L_0x01ca
            int r13 = r2.b()
            if (r12 < r13) goto L_0x00cf
            goto L_0x01ca
        L_0x00cf:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r12 = r0.f3730G
            if (r12 == 0) goto L_0x00e4
            int r13 = r12.f3749a
            if (r13 == r4) goto L_0x00e4
            int r12 = r12.f3751c
            if (r12 >= r7) goto L_0x00dc
            goto L_0x00e4
        L_0x00dc:
            r5.f5906b = r11
            int r12 = r0.f3724A
            r5.f5905a = r12
            goto L_0x020f
        L_0x00e4:
            int r12 = r0.f3724A
            android.view.View r12 = r0.m(r12)
            if (r12 == 0) goto L_0x0179
            boolean r13 = r0.f3745y
            if (r13 == 0) goto L_0x00f5
            int r13 = r0.i0()
            goto L_0x00f9
        L_0x00f5:
            int r13 = r0.h0()
        L_0x00f9:
            r5.f5905a = r13
            int r13 = r0.f3725B
            if (r13 == r11) goto L_0x012b
            boolean r13 = r5.f5907c
            if (r13 == 0) goto L_0x0117
            androidx.recyclerview.widget.z r13 = r0.f3739s
            int r13 = r13.g()
            int r14 = r0.f3725B
            int r13 = r13 - r14
            androidx.recyclerview.widget.z r14 = r0.f3739s
            int r12 = r14.b(r12)
            int r13 = r13 - r12
            r5.f5906b = r13
            goto L_0x020f
        L_0x0117:
            androidx.recyclerview.widget.z r13 = r0.f3739s
            int r13 = r13.k()
            int r14 = r0.f3725B
            int r13 = r13 + r14
            androidx.recyclerview.widget.z r14 = r0.f3739s
            int r12 = r14.e(r12)
            int r13 = r13 - r12
            r5.f5906b = r13
            goto L_0x020f
        L_0x012b:
            androidx.recyclerview.widget.z r13 = r0.f3739s
            int r13 = r13.c(r12)
            androidx.recyclerview.widget.z r14 = r0.f3739s
            int r14 = r14.l()
            if (r13 <= r14) goto L_0x014e
            boolean r12 = r5.f5907c
            if (r12 == 0) goto L_0x0144
            androidx.recyclerview.widget.z r12 = r0.f3739s
            int r12 = r12.g()
            goto L_0x014a
        L_0x0144:
            androidx.recyclerview.widget.z r12 = r0.f3739s
            int r12 = r12.k()
        L_0x014a:
            r5.f5906b = r12
            goto L_0x020f
        L_0x014e:
            androidx.recyclerview.widget.z r13 = r0.f3739s
            int r13 = r13.e(r12)
            androidx.recyclerview.widget.z r14 = r0.f3739s
            int r14 = r14.k()
            int r13 = r13 - r14
            if (r13 >= 0) goto L_0x0162
            int r12 = -r13
            r5.f5906b = r12
            goto L_0x020f
        L_0x0162:
            androidx.recyclerview.widget.z r13 = r0.f3739s
            int r13 = r13.g()
            androidx.recyclerview.widget.z r14 = r0.f3739s
            int r12 = r14.b(r12)
            int r13 = r13 - r12
            if (r13 >= 0) goto L_0x0175
            r5.f5906b = r13
            goto L_0x020f
        L_0x0175:
            r5.f5906b = r11
            goto L_0x020f
        L_0x0179:
            int r12 = r0.f3724A
            r5.f5905a = r12
            int r13 = r0.f3725B
            if (r13 != r11) goto L_0x01b0
            int r13 = r0.r()
            if (r13 != 0) goto L_0x018c
            boolean r12 = r0.f3745y
            if (r12 == 0) goto L_0x0199
            goto L_0x019b
        L_0x018c:
            int r13 = r0.h0()
            if (r12 >= r13) goto L_0x0194
            r12 = 1
            goto L_0x0195
        L_0x0194:
            r12 = 0
        L_0x0195:
            boolean r13 = r0.f3745y
            if (r12 == r13) goto L_0x019b
        L_0x0199:
            r12 = 0
            goto L_0x019c
        L_0x019b:
            r12 = 1
        L_0x019c:
            r5.f5907c = r12
            if (r12 == 0) goto L_0x01a7
            androidx.recyclerview.widget.z r12 = r10.f3739s
            int r12 = r12.g()
            goto L_0x01ad
        L_0x01a7:
            androidx.recyclerview.widget.z r12 = r10.f3739s
            int r12 = r12.k()
        L_0x01ad:
            r5.f5906b = r12
            goto L_0x01c7
        L_0x01b0:
            boolean r12 = r5.f5907c
            if (r12 == 0) goto L_0x01be
            androidx.recyclerview.widget.z r12 = r10.f3739s
            int r12 = r12.g()
            int r12 = r12 - r13
            r5.f5906b = r12
            goto L_0x01c7
        L_0x01be:
            androidx.recyclerview.widget.z r12 = r10.f3739s
            int r12 = r12.k()
            int r12 = r12 + r13
            r5.f5906b = r12
        L_0x01c7:
            r5.f5908d = r7
            goto L_0x020f
        L_0x01ca:
            r0.f3724A = r4
            r0.f3725B = r11
        L_0x01ce:
            boolean r12 = r0.f3728E
            if (r12 == 0) goto L_0x01ef
            int r12 = r2.b()
            int r13 = r0.r()
            int r13 = r13 - r7
        L_0x01db:
            if (r13 < 0) goto L_0x01ed
            android.view.View r14 = r0.q(r13)
            int r14 = androidx.recyclerview.widget.RecyclerView.f.C(r14)
            if (r14 < 0) goto L_0x01ea
            if (r14 >= r12) goto L_0x01ea
            goto L_0x020b
        L_0x01ea:
            int r13 = r13 + -1
            goto L_0x01db
        L_0x01ed:
            r14 = 0
            goto L_0x020b
        L_0x01ef:
            int r12 = r2.b()
            int r13 = r0.r()
            r14 = 0
        L_0x01f8:
            if (r14 >= r13) goto L_0x01ed
            android.view.View r15 = r0.q(r14)
            int r15 = androidx.recyclerview.widget.RecyclerView.f.C(r15)
            if (r15 < 0) goto L_0x0208
            if (r15 >= r12) goto L_0x0208
            r14 = r15
            goto L_0x020b
        L_0x0208:
            int r14 = r14 + 1
            goto L_0x01f8
        L_0x020b:
            r5.f5905a = r14
            r5.f5906b = r11
        L_0x020f:
            r5.f5909e = r7
        L_0x0211:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r12 = r0.f3730G
            if (r12 != 0) goto L_0x0232
            int r12 = r0.f3724A
            if (r12 != r4) goto L_0x0232
            boolean r12 = r5.f5907c
            boolean r13 = r0.f3728E
            if (r12 != r13) goto L_0x0227
            boolean r12 = r0.n0()
            boolean r13 = r0.f3729F
            if (r12 == r13) goto L_0x0232
        L_0x0227:
            int[] r12 = r8.f3768a
            if (r12 == 0) goto L_0x022e
            java.util.Arrays.fill(r12, r4)
        L_0x022e:
            r8.f3769b = r9
            r5.f5908d = r7
        L_0x0232:
            int r8 = r0.r()
            if (r8 <= 0) goto L_0x02dd
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r8 = r0.f3730G
            if (r8 == 0) goto L_0x0240
            int r8 = r8.f3751c
            if (r8 >= r7) goto L_0x02dd
        L_0x0240:
            boolean r8 = r5.f5908d
            if (r8 == 0) goto L_0x025f
            r3 = 0
        L_0x0245:
            int r8 = r0.f3737q
            if (r3 >= r8) goto L_0x02dd
            androidx.recyclerview.widget.b0[] r8 = r0.f3738r
            r8 = r8[r3]
            r8.d()
            int r8 = r5.f5906b
            if (r8 == r11) goto L_0x025c
            androidx.recyclerview.widget.b0[] r9 = r0.f3738r
            r9 = r9[r3]
            r9.f3777b = r8
            r9.f3778c = r8
        L_0x025c:
            int r3 = r3 + 1
            goto L_0x0245
        L_0x025f:
            if (r3 != 0) goto L_0x027d
            int[] r3 = r5.f5910f
            if (r3 != 0) goto L_0x0266
            goto L_0x027d
        L_0x0266:
            r3 = 0
        L_0x0267:
            int r8 = r0.f3737q
            if (r3 >= r8) goto L_0x02dd
            androidx.recyclerview.widget.b0[] r8 = r0.f3738r
            r8 = r8[r3]
            r8.d()
            int[] r9 = r5.f5910f
            r9 = r9[r3]
            r8.f3777b = r9
            r8.f3778c = r9
            int r3 = r3 + 1
            goto L_0x0267
        L_0x027d:
            r3 = 0
        L_0x027e:
            int r8 = r0.f3737q
            if (r3 >= r8) goto L_0x02bc
            androidx.recyclerview.widget.b0[] r8 = r0.f3738r
            r8 = r8[r3]
            boolean r9 = r0.f3745y
            int r12 = r5.f5906b
            if (r9 == 0) goto L_0x0291
            int r13 = r8.h(r11)
            goto L_0x0295
        L_0x0291:
            int r13 = r8.j(r11)
        L_0x0295:
            r8.d()
            if (r13 != r11) goto L_0x029b
            goto L_0x02b9
        L_0x029b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager r14 = r8.f3781f
            if (r9 == 0) goto L_0x02a7
            androidx.recyclerview.widget.z r15 = r14.f3739s
            int r15 = r15.g()
            if (r13 < r15) goto L_0x02b9
        L_0x02a7:
            if (r9 != 0) goto L_0x02b2
            androidx.recyclerview.widget.z r9 = r14.f3739s
            int r9 = r9.k()
            if (r13 <= r9) goto L_0x02b2
            goto L_0x02b9
        L_0x02b2:
            if (r12 == r11) goto L_0x02b5
            int r13 = r13 + r12
        L_0x02b5:
            r8.f3778c = r13
            r8.f3777b = r13
        L_0x02b9:
            int r3 = r3 + 1
            goto L_0x027e
        L_0x02bc:
            androidx.recyclerview.widget.b0[] r3 = r0.f3738r
            int r8 = r3.length
            int[] r9 = r5.f5910f
            if (r9 == 0) goto L_0x02c6
            int r9 = r9.length
            if (r9 >= r8) goto L_0x02cd
        L_0x02c6:
            androidx.recyclerview.widget.b0[] r9 = r10.f3738r
            int r9 = r9.length
            int[] r9 = new int[r9]
            r5.f5910f = r9
        L_0x02cd:
            r9 = 0
        L_0x02ce:
            if (r9 >= r8) goto L_0x02dd
            int[] r10 = r5.f5910f
            r12 = r3[r9]
            int r12 = r12.j(r11)
            r10[r9] = r12
            int r9 = r9 + 1
            goto L_0x02ce
        L_0x02dd:
            r16.detachAndScrapAttachedViews(r17)
            androidx.recyclerview.widget.s r3 = r0.f3743w
            r3.f3880a = r6
            r0.f3734K = r6
            androidx.recyclerview.widget.z r8 = r0.f3740t
            int r8 = r8.l()
            int r9 = r0.f3737q
            int r9 = r8 / r9
            r0.f3742v = r9
            androidx.recyclerview.widget.z r9 = r0.f3740t
            int r9 = r9.i()
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r9)
            r0.f3731H = r8
            int r8 = r5.f5905a
            r0.z0(r8, r2)
            boolean r8 = r5.f5907c
            if (r8 == 0) goto L_0x031b
            r0.x0(r4)
            r0.c0(r1, r3, r2)
            r0.x0(r7)
            int r4 = r5.f5905a
            int r8 = r3.f3883d
            int r4 = r4 + r8
            r3.f3882c = r4
            r0.c0(r1, r3, r2)
            goto L_0x032e
        L_0x031b:
            r0.x0(r7)
            r0.c0(r1, r3, r2)
            r0.x0(r4)
            int r4 = r5.f5905a
            int r8 = r3.f3883d
            int r4 = r4 + r8
            r3.f3882c = r4
            r0.c0(r1, r3, r2)
        L_0x032e:
            androidx.recyclerview.widget.z r3 = r0.f3740t
            int r3 = r3.i()
            r4 = 1073741824(0x40000000, float:2.0)
            if (r3 != r4) goto L_0x033a
            goto L_0x03e9
        L_0x033a:
            int r3 = r0.r()
            r4 = 0
            r8 = 0
        L_0x0340:
            if (r8 >= r3) goto L_0x036b
            android.view.View r9 = r0.q(r8)
            androidx.recyclerview.widget.z r10 = r0.f3740t
            int r10 = r10.c(r9)
            float r10 = (float) r10
            int r12 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r12 >= 0) goto L_0x0352
            goto L_0x0368
        L_0x0352:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r9
            boolean r9 = r9.f3748f
            if (r9 == 0) goto L_0x0364
            r9 = 1065353216(0x3f800000, float:1.0)
            float r10 = r10 * r9
            int r9 = r0.f3737q
            float r9 = (float) r9
            float r10 = r10 / r9
        L_0x0364:
            float r4 = java.lang.Math.max(r4, r10)
        L_0x0368:
            int r8 = r8 + 1
            goto L_0x0340
        L_0x036b:
            int r8 = r0.f3742v
            int r9 = r0.f3737q
            float r9 = (float) r9
            float r4 = r4 * r9
            int r4 = java.lang.Math.round(r4)
            androidx.recyclerview.widget.z r9 = r0.f3740t
            int r9 = r9.i()
            if (r9 != r11) goto L_0x0388
            androidx.recyclerview.widget.z r9 = r0.f3740t
            int r9 = r9.l()
            int r4 = java.lang.Math.min(r4, r9)
        L_0x0388:
            int r9 = r0.f3737q
            int r9 = r4 / r9
            r0.f3742v = r9
            androidx.recyclerview.widget.z r9 = r0.f3740t
            int r9 = r9.i()
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r9)
            r0.f3731H = r4
            int r4 = r0.f3742v
            if (r4 != r8) goto L_0x039f
            goto L_0x03e9
        L_0x039f:
            r4 = 0
        L_0x03a0:
            if (r4 >= r3) goto L_0x03e9
            android.view.View r9 = r0.q(r4)
            android.view.ViewGroup$LayoutParams r10 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$a r10 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.a) r10
            boolean r11 = r10.f3748f
            if (r11 == 0) goto L_0x03b1
            goto L_0x03e6
        L_0x03b1:
            boolean r11 = r0.n0()
            if (r11 == 0) goto L_0x03cf
            int r11 = r0.f3741u
            if (r11 != r7) goto L_0x03cf
            int r11 = r0.f3737q
            int r11 = r11 - r7
            androidx.recyclerview.widget.b0 r10 = r10.f3747e
            int r10 = r10.f3780e
            int r11 = r11 - r10
            int r10 = -r11
            int r11 = r0.f3742v
            int r11 = r11 * r10
            int r10 = r10 * r8
            int r11 = r11 - r10
            r9.offsetLeftAndRight(r11)
            goto L_0x03e6
        L_0x03cf:
            androidx.recyclerview.widget.b0 r10 = r10.f3747e
            int r10 = r10.f3780e
            int r11 = r0.f3742v
            int r11 = r11 * r10
            int r10 = r10 * r8
            int r12 = r0.f3741u
            if (r12 != r7) goto L_0x03e2
            int r11 = r11 - r10
            r9.offsetLeftAndRight(r11)
            goto L_0x03e6
        L_0x03e2:
            int r11 = r11 - r10
            r9.offsetTopAndBottom(r11)
        L_0x03e6:
            int r4 = r4 + 1
            goto L_0x03a0
        L_0x03e9:
            int r3 = r0.r()
            if (r3 <= 0) goto L_0x0400
            boolean r3 = r0.f3745y
            if (r3 == 0) goto L_0x03fa
            r0.f0(r1, r2, r7)
            r0.g0(r1, r2, r6)
            goto L_0x0400
        L_0x03fa:
            r0.g0(r1, r2, r7)
            r0.f0(r1, r2, r6)
        L_0x0400:
            if (r19 == 0) goto L_0x042a
            boolean r3 = r2.h
            if (r3 != 0) goto L_0x042a
            int r3 = r0.f3727D
            if (r3 == 0) goto L_0x042a
            int r3 = r0.r()
            if (r3 <= 0) goto L_0x042a
            boolean r3 = r0.f3734K
            if (r3 != 0) goto L_0x041a
            android.view.View r3 = r0.m0()
            if (r3 == 0) goto L_0x042a
        L_0x041a:
            androidx.recyclerview.widget.RecyclerView r3 = r0.f3639b
            if (r3 == 0) goto L_0x0423
            m0.o r4 = r0.N
            r3.removeCallbacks(r4)
        L_0x0423:
            boolean r3 = r0.Y()
            if (r3 == 0) goto L_0x042a
            goto L_0x042b
        L_0x042a:
            r7 = 0
        L_0x042b:
            boolean r3 = r2.h
            if (r3 == 0) goto L_0x0432
            r5.a()
        L_0x0432:
            boolean r3 = r5.f5907c
            r0.f3728E = r3
            boolean r3 = r0.n0()
            r0.f3729F = r3
            if (r7 == 0) goto L_0x0444
            r5.a()
            r0.p0(r1, r2, r6)
        L_0x0444:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.p0(androidx.recyclerview.widget.RecyclerView$k, androidx.recyclerview.widget.RecyclerView$m, boolean):void");
    }

    public final boolean q0(int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        if (this.f3741u == 0) {
            if (i2 == -1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 != this.f3745y) {
                return true;
            }
            return false;
        }
        if (i2 == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 == this.f3745y) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 == n0()) {
            return true;
        }
        return false;
    }

    public final void r0(int i2, RecyclerView.m mVar) {
        int i3;
        int i4;
        if (i2 > 0) {
            i4 = i0();
            i3 = 1;
        } else {
            i4 = h0();
            i3 = -1;
        }
        C0328s sVar = this.f3743w;
        sVar.f3880a = true;
        z0(i4, mVar);
        x0(i3);
        sVar.f3882c = i4 + sVar.f3883d;
        sVar.f3881b = Math.abs(i2);
    }

    public final void s0(RecyclerView.k kVar, C0328s sVar) {
        int i2;
        int i3;
        if (sVar.f3880a && !sVar.f3887i) {
            if (sVar.f3881b != 0) {
                int i4 = 1;
                if (sVar.f3884e == -1) {
                    int i5 = sVar.f3885f;
                    int j2 = this.f3738r[0].j(i5);
                    while (i4 < this.f3737q) {
                        int j3 = this.f3738r[i4].j(i5);
                        if (j3 > j2) {
                            j2 = j3;
                        }
                        i4++;
                    }
                    int i6 = i5 - j2;
                    if (i6 < 0) {
                        i3 = sVar.f3886g;
                    } else {
                        i3 = sVar.f3886g - Math.min(i6, sVar.f3881b);
                    }
                    t0(i3, kVar);
                    return;
                }
                int i7 = sVar.f3886g;
                int h = this.f3738r[0].h(i7);
                while (i4 < this.f3737q) {
                    int h2 = this.f3738r[i4].h(i7);
                    if (h2 < h) {
                        h = h2;
                    }
                    i4++;
                }
                int i8 = h - sVar.f3886g;
                if (i8 < 0) {
                    i2 = sVar.f3885f;
                } else {
                    i2 = Math.min(i8, sVar.f3881b) + sVar.f3885f;
                }
                u0(i2, kVar);
            } else if (sVar.f3884e == -1) {
                t0(sVar.f3886g, kVar);
            } else {
                u0(sVar.f3885f, kVar);
            }
        }
    }

    public void scrollToPosition(int i2) {
        b bVar = this.f3730G;
        if (!(bVar == null || bVar.f3749a == i2)) {
            bVar.f3752d = null;
            bVar.f3751c = 0;
            bVar.f3749a = -1;
            bVar.f3750b = -1;
        }
        this.f3724A = i2;
        this.f3725B = Integer.MIN_VALUE;
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i2, int i3) {
        b bVar = this.f3730G;
        if (bVar != null) {
            bVar.f3752d = null;
            bVar.f3751c = 0;
            bVar.f3749a = -1;
            bVar.f3750b = -1;
        }
        this.f3724A = i2;
        this.f3725B = i3;
        requestLayout();
    }

    public void setGapStrategy(int i2) {
        assertNotInLayoutOrScroll((String) null);
        if (i2 != this.f3727D) {
            if (i2 == 0 || i2 == 2) {
                this.f3727D = i2;
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
    }

    public void setMeasuredDimension(Rect rect, int i2, int i3) {
        int i4;
        int i5;
        int A2 = A() + z();
        int y2 = y() + B();
        if (this.f3741u == 1) {
            int height = rect.height() + y2;
            RecyclerView recyclerView = this.f3639b;
            Method method = C0167x0.f1675a;
            i5 = RecyclerView.f.f(i3, height, recyclerView.getMinimumHeight());
            i4 = RecyclerView.f.f(i2, (this.f3742v * this.f3737q) + A2, this.f3639b.getMinimumWidth());
        } else {
            int width = rect.width() + A2;
            RecyclerView recyclerView2 = this.f3639b;
            Method method2 = C0167x0.f1675a;
            i4 = RecyclerView.f.f(i2, width, recyclerView2.getMinimumWidth());
            i5 = RecyclerView.f.f(i3, (this.f3742v * this.f3737q) + y2, this.f3639b.getMinimumHeight());
        }
        setMeasuredDimension(i4, i5);
    }

    public void setOrientation(int i2) {
        if (i2 == 0 || i2 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i2 != this.f3741u) {
                this.f3741u = i2;
                C0335z zVar = this.f3739s;
                this.f3739s = this.f3740t;
                this.f3740t = zVar;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    public void setReverseLayout(boolean z2) {
        assertNotInLayoutOrScroll((String) null);
        b bVar = this.f3730G;
        if (!(bVar == null || bVar.h == z2)) {
            bVar.h = z2;
        }
        this.f3744x = z2;
        requestLayout();
    }

    public void setSpanCount(int i2) {
        assertNotInLayoutOrScroll((String) null);
        if (i2 != this.f3737q) {
            invalidateSpanAssignments();
            this.f3737q = i2;
            this.f3746z = new BitSet(this.f3737q);
            this.f3738r = new b0[this.f3737q];
            for (int i3 = 0; i3 < this.f3737q; i3++) {
                this.f3738r[i3] = new b0(this, i3);
            }
            requestLayout();
        }
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.m mVar, int i2) {
        C0332w wVar = new C0332w(recyclerView.getContext());
        wVar.setTargetPosition(i2);
        startSmoothScroll(wVar);
    }

    public final int t(RecyclerView.k kVar, RecyclerView.m mVar) {
        if (this.f3741u == 1) {
            return this.f3737q;
        }
        return super.t(kVar, mVar);
    }

    public final void t0(int i2, RecyclerView.k kVar) {
        int r2 = r() - 1;
        while (r2 >= 0) {
            View q2 = q(r2);
            if (this.f3739s.e(q2) >= i2 && this.f3739s.n(q2) >= i2) {
                a aVar = (a) q2.getLayoutParams();
                if (aVar.f3748f) {
                    int i3 = 0;
                    while (i3 < this.f3737q) {
                        if (this.f3738r[i3].f3776a.size() != 1) {
                            i3++;
                        } else {
                            return;
                        }
                    }
                    for (int i4 = 0; i4 < this.f3737q; i4++) {
                        this.f3738r[i4].k();
                    }
                } else if (aVar.f3747e.f3776a.size() != 1) {
                    aVar.f3747e.k();
                } else {
                    return;
                }
                removeAndRecycleView(q2, kVar);
                r2--;
            } else {
                return;
            }
        }
    }

    public final void u0(int i2, RecyclerView.k kVar) {
        while (r() > 0) {
            View q2 = q(0);
            if (this.f3739s.b(q2) <= i2 && this.f3739s.m(q2) <= i2) {
                a aVar = (a) q2.getLayoutParams();
                if (aVar.f3748f) {
                    int i3 = 0;
                    while (i3 < this.f3737q) {
                        if (this.f3738r[i3].f3776a.size() != 1) {
                            i3++;
                        } else {
                            return;
                        }
                    }
                    for (int i4 = 0; i4 < this.f3737q; i4++) {
                        this.f3738r[i4].l();
                    }
                } else if (aVar.f3747e.f3776a.size() != 1) {
                    aVar.f3747e.l();
                } else {
                    return;
                }
                removeAndRecycleView(q2, kVar);
            } else {
                return;
            }
        }
    }

    public final void v0() {
        if (this.f3741u == 1 || !n0()) {
            this.f3745y = this.f3744x;
        } else {
            this.f3745y = !this.f3744x;
        }
    }

    public final int w0(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (r() == 0 || i2 == 0) {
            return 0;
        }
        r0(i2, mVar);
        C0328s sVar = this.f3743w;
        int c02 = c0(kVar, sVar, mVar);
        if (sVar.f3881b >= c02) {
            if (i2 < 0) {
                i2 = -c02;
            } else {
                i2 = c02;
            }
        }
        this.f3739s.offsetChildren(-i2);
        this.f3728E = this.f3745y;
        sVar.f3881b = 0;
        s0(kVar, sVar);
        return i2;
    }

    public final void x0(int i2) {
        boolean z2;
        C0328s sVar = this.f3743w;
        sVar.f3884e = i2;
        boolean z3 = this.f3745y;
        int i3 = 1;
        if (i2 == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z3 != z2) {
            i3 = -1;
        }
        sVar.f3883d = i3;
    }

    public final void y0(int i2, int i3) {
        for (int i4 = 0; i4 < this.f3737q; i4++) {
            if (!this.f3738r[i4].f3776a.isEmpty()) {
                A0(this.f3738r[i4], i2, i3);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z0(int r5, androidx.recyclerview.widget.RecyclerView.m r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.s r0 = r4.f3743w
            r1 = 0
            r0.f3881b = r1
            r0.f3882c = r5
            androidx.recyclerview.widget.RecyclerView$l r2 = r4.f3642e
            r3 = 1
            if (r2 == 0) goto L_0x0012
            boolean r2 = r2.f3675e
            if (r2 == 0) goto L_0x0012
            r2 = 1
            goto L_0x0013
        L_0x0012:
            r2 = 0
        L_0x0013:
            if (r2 == 0) goto L_0x0034
            int r6 = r6.f3685a
            r2 = -1
            if (r6 == r2) goto L_0x0034
            boolean r2 = r4.f3745y
            if (r6 >= r5) goto L_0x0020
            r5 = 1
            goto L_0x0021
        L_0x0020:
            r5 = 0
        L_0x0021:
            if (r2 != r5) goto L_0x002b
            androidx.recyclerview.widget.z r5 = r4.f3739s
            int r5 = r5.l()
        L_0x0029:
            r6 = 0
            goto L_0x0036
        L_0x002b:
            androidx.recyclerview.widget.z r5 = r4.f3739s
            int r5 = r5.l()
            r6 = r5
            r5 = 0
            goto L_0x0036
        L_0x0034:
            r5 = 0
            goto L_0x0029
        L_0x0036:
            androidx.recyclerview.widget.RecyclerView r2 = r4.f3639b
            if (r2 == 0) goto L_0x0051
            boolean r2 = r2.f3594g
            if (r2 == 0) goto L_0x0051
            androidx.recyclerview.widget.z r2 = r4.f3739s
            int r2 = r2.k()
            int r2 = r2 - r6
            r0.f3885f = r2
            androidx.recyclerview.widget.z r6 = r4.f3739s
            int r6 = r6.g()
            int r6 = r6 + r5
            r0.f3886g = r6
            goto L_0x005d
        L_0x0051:
            androidx.recyclerview.widget.z r2 = r4.f3739s
            int r2 = r2.f()
            int r2 = r2 + r5
            r0.f3886g = r2
            int r5 = -r6
            r0.f3885f = r5
        L_0x005d:
            r0.h = r1
            r0.f3880a = r3
            androidx.recyclerview.widget.z r5 = r4.f3739s
            int r5 = r5.i()
            if (r5 != 0) goto L_0x0072
            androidx.recyclerview.widget.z r5 = r4.f3739s
            int r5 = r5.f()
            if (r5 != 0) goto L_0x0072
            r1 = 1
        L_0x0072:
            r0.f3887i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.z0(int, androidx.recyclerview.widget.RecyclerView$m):void");
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.recyclerview.widget.Z, java.lang.Object] */
    public StaggeredGridLayoutManager(int i2, int i3) {
        this.f3741u = i3;
        setSpanCount(i2);
        this.f3743w = new C0328s();
        this.f3739s = C0335z.a(this, this.f3741u);
        this.f3740t = C0335z.a(this, 1 - this.f3741u);
    }
}
