package androidx.recyclerview.widget;

import S.C0167x0;
import T.h;
import T.m;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.Arrays;
import m0.i;

public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: G  reason: collision with root package name */
    public boolean f3512G = false;

    /* renamed from: H  reason: collision with root package name */
    public int f3513H = -1;

    /* renamed from: I  reason: collision with root package name */
    public int[] f3514I;

    /* renamed from: J  reason: collision with root package name */
    public View[] f3515J;

    /* renamed from: K  reason: collision with root package name */
    public final SparseIntArray f3516K = new SparseIntArray();

    /* renamed from: L  reason: collision with root package name */
    public final SparseIntArray f3517L = new SparseIntArray();

    /* renamed from: M  reason: collision with root package name */
    public c f3518M = new a();
    public final Rect N = new Rect();

    /* renamed from: O  reason: collision with root package name */
    public boolean f3519O;

    public static final class a extends c {
        public final int e(int i2, int i3) {
            return i2 % i3;
        }
    }

    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public final SparseIntArray f3522a = new SparseIntArray();

        /* renamed from: b  reason: collision with root package name */
        public final SparseIntArray f3523b = new SparseIntArray();

        /* renamed from: c  reason: collision with root package name */
        public boolean f3524c = false;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3525d = false;

        public static int a(SparseIntArray sparseIntArray, int i2) {
            int size = sparseIntArray.size() - 1;
            int i3 = 0;
            while (i3 <= size) {
                int i4 = (i3 + size) >>> 1;
                if (sparseIntArray.keyAt(i4) < i2) {
                    i3 = i4 + 1;
                } else {
                    size = i4 - 1;
                }
            }
            int i5 = i3 - 1;
            if (i5 < 0 || i5 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i5);
        }

        public final int b(int i2, int i3) {
            if (!this.f3525d) {
                return d(i2, i3);
            }
            SparseIntArray sparseIntArray = this.f3523b;
            int i4 = sparseIntArray.get(i2, -1);
            if (i4 != -1) {
                return i4;
            }
            int d3 = d(i2, i3);
            sparseIntArray.put(i2, d3);
            return d3;
        }

        public final int c(int i2, int i3) {
            if (!this.f3524c) {
                return e(i2, i3);
            }
            SparseIntArray sparseIntArray = this.f3522a;
            int i4 = sparseIntArray.get(i2, -1);
            if (i4 != -1) {
                return i4;
            }
            int e2 = e(i2, i3);
            sparseIntArray.put(i2, e2);
            return e2;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
            r0 = r5.f3523b;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final int d(int r6, int r7) {
            /*
                r5 = this;
                boolean r0 = r5.f3525d
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L_0x0020
                android.util.SparseIntArray r0 = r5.f3523b
                int r3 = a(r0, r6)
                r4 = -1
                if (r3 == r4) goto L_0x0020
                int r0 = r0.get(r3)
                int r4 = r3 + 1
                int r3 = r5.c(r3, r7)
                int r3 = r3 + r1
                if (r3 != r7) goto L_0x0023
                int r0 = r0 + 1
                r3 = 0
                goto L_0x0023
            L_0x0020:
                r0 = 0
                r3 = 0
                r4 = 0
            L_0x0023:
                if (r4 >= r6) goto L_0x0035
                int r3 = r3 + 1
                if (r3 != r7) goto L_0x002d
                int r0 = r0 + 1
                r3 = 0
                goto L_0x0032
            L_0x002d:
                if (r3 <= r7) goto L_0x0032
                int r0 = r0 + 1
                r3 = 1
            L_0x0032:
                int r4 = r4 + 1
                goto L_0x0023
            L_0x0035:
                int r3 = r3 + r1
                if (r3 <= r7) goto L_0x0039
                int r0 = r0 + r1
            L_0x0039:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.d(int, int):int");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
            r2 = r4.f3522a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int e(int r5, int r6) {
            /*
                r4 = this;
                r0 = 1
                r1 = 0
                if (r0 != r6) goto L_0x0005
                goto L_0x002d
            L_0x0005:
                boolean r2 = r4.f3524c
                if (r2 == 0) goto L_0x0018
                android.util.SparseIntArray r2 = r4.f3522a
                int r3 = a(r2, r5)
                if (r3 < 0) goto L_0x0018
                int r2 = r2.get(r3)
                int r2 = r2 + r0
                int r3 = r3 + r0
                goto L_0x001a
            L_0x0018:
                r2 = 0
                r3 = 0
            L_0x001a:
                if (r3 >= r5) goto L_0x0028
                int r2 = r2 + 1
                if (r2 != r6) goto L_0x0022
                r2 = 0
                goto L_0x0025
            L_0x0022:
                if (r2 <= r6) goto L_0x0025
                r2 = 1
            L_0x0025:
                int r3 = r3 + 1
                goto L_0x001a
            L_0x0028:
                int r5 = r2 + 1
                if (r5 > r6) goto L_0x002d
                return r2
            L_0x002d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.e(int, int):int");
        }

        public void invalidateSpanGroupIndexCache() {
            this.f3523b.clear();
        }

        public void invalidateSpanIndexCache() {
            this.f3522a.clear();
        }

        public void setSpanGroupIndexCacheEnabled(boolean z2) {
            if (!z2) {
                this.f3523b.clear();
            }
            this.f3525d = z2;
        }

        public void setSpanIndexCacheEnabled(boolean z2) {
            if (!z2) {
                this.f3523b.clear();
            }
            this.f3524c = z2;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        setSpanCount(RecyclerView.f.D(context, attributeSet, i2, i3).f3654b);
    }

    public final void B0(int i2) {
        int i3;
        int[] iArr = this.f3514I;
        int i4 = this.f3513H;
        if (!(iArr != null && iArr.length == i4 + 1 && iArr[iArr.length - 1] == i2)) {
            iArr = new int[(i4 + 1)];
        }
        int i5 = 0;
        iArr[0] = 0;
        int i6 = i2 / i4;
        int i7 = i2 % i4;
        int i8 = 0;
        for (int i9 = 1; i9 <= i4; i9++) {
            i5 += i7;
            if (i5 <= 0 || i4 - i5 >= i7) {
                i3 = i6;
            } else {
                i3 = i6 + 1;
                i5 -= i4;
            }
            i8 += i3;
            iArr[i9] = i8;
        }
        this.f3514I = iArr;
    }

    public final int C0(RecyclerView.m mVar) {
        int i2;
        if (!(r() == 0 || mVar.b() == 0)) {
            e0();
            boolean z2 = this.f3542x;
            boolean z3 = !z2;
            View h02 = h0(z3);
            View g02 = g0(z3);
            if (!(h02 == null || g02 == null)) {
                int b3 = this.f3518M.b(RecyclerView.f.C(h02), this.f3513H);
                int b4 = this.f3518M.b(RecyclerView.f.C(g02), this.f3513H);
                int min = Math.min(b3, b4);
                int max = Math.max(b3, b4);
                int b5 = this.f3518M.b(mVar.b() - 1, this.f3513H) + 1;
                if (this.f3540v) {
                    i2 = Math.max(0, (b5 - max) - 1);
                } else {
                    i2 = Math.max(0, min);
                }
                if (!z2) {
                    return i2;
                }
                return Math.round((((float) i2) * (((float) Math.abs(this.f3537s.b(g02) - this.f3537s.e(h02))) / ((float) ((this.f3518M.b(RecyclerView.f.C(g02), this.f3513H) - this.f3518M.b(RecyclerView.f.C(h02), this.f3513H)) + 1)))) + ((float) (this.f3537s.k() - this.f3537s.e(h02))));
            }
        }
        return 0;
    }

    public final int D0(RecyclerView.m mVar) {
        if (r() == 0 || mVar.b() == 0) {
            return 0;
        }
        e0();
        View h02 = h0(!this.f3542x);
        View g02 = g0(!this.f3542x);
        if (h02 == null || g02 == null) {
            return 0;
        }
        if (!this.f3542x) {
            return this.f3518M.b(mVar.b() - 1, this.f3513H) + 1;
        }
        int b3 = this.f3537s.b(g02) - this.f3537s.e(h02);
        int b4 = this.f3518M.b(RecyclerView.f.C(h02), this.f3513H);
        return (int) ((((float) b3) / ((float) ((this.f3518M.b(RecyclerView.f.C(g02), this.f3513H) - b4) + 1))) * ((float) (this.f3518M.b(mVar.b() - 1, this.f3513H) + 1)));
    }

    public final int E(RecyclerView.k kVar, RecyclerView.m mVar) {
        if (this.f3535q == 0) {
            return this.f3513H;
        }
        if (mVar.b() < 1) {
            return 0;
        }
        return G0(mVar.b() - 1, kVar, mVar) + 1;
    }

    public final void E0() {
        View[] viewArr = this.f3515J;
        if (viewArr == null || viewArr.length != this.f3513H) {
            this.f3515J = new View[this.f3513H];
        }
    }

    public final int F0(int i2, int i3) {
        if (this.f3535q != 1 || !r0()) {
            int[] iArr = this.f3514I;
            return iArr[i3 + i2] - iArr[i2];
        }
        int[] iArr2 = this.f3514I;
        int i4 = this.f3513H;
        return iArr2[i4 - i2] - iArr2[(i4 - i2) - i3];
    }

    public final int G0(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (!mVar.h) {
            return this.f3518M.b(i2, this.f3513H);
        }
        int b3 = kVar.b(i2);
        if (b3 != -1) {
            return this.f3518M.b(b3, this.f3513H);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i2);
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00e0, code lost:
        if (r13 == r10) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0105, code lost:
        if (r13 == r9) goto L_0x0107;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001f, code lost:
        if (r0.f3638a.f3788c.contains(r3) != false) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View H(android.view.View r23, int r24, androidx.recyclerview.widget.RecyclerView.k r25, androidx.recyclerview.widget.RecyclerView.m r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r25
            r2 = r26
            androidx.recyclerview.widget.RecyclerView r3 = r0.f3639b
            r4 = 0
            if (r3 != 0) goto L_0x000e
            r5 = r23
            goto L_0x0021
        L_0x000e:
            r5 = r23
            android.view.View r3 = r3.y(r5)
            if (r3 != 0) goto L_0x0017
            goto L_0x0021
        L_0x0017:
            androidx.recyclerview.widget.d r6 = r0.f3638a
            java.util.ArrayList r6 = r6.f3788c
            boolean r6 = r6.contains(r3)
            if (r6 == 0) goto L_0x0022
        L_0x0021:
            r3 = r4
        L_0x0022:
            if (r3 != 0) goto L_0x0025
            goto L_0x0036
        L_0x0025:
            android.view.ViewGroup$LayoutParams r6 = r3.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r6 = (androidx.recyclerview.widget.GridLayoutManager.b) r6
            int r7 = r6.f3520e
            int r6 = r6.f3521f
            int r6 = r6 + r7
            android.view.View r5 = super.H(r23, r24, r25, r26)
            if (r5 != 0) goto L_0x0037
        L_0x0036:
            return r4
        L_0x0037:
            r5 = r24
            int r5 = r0.d0(r5)
            r9 = 1
            if (r5 != r9) goto L_0x0042
            r5 = 1
            goto L_0x0043
        L_0x0042:
            r5 = 0
        L_0x0043:
            boolean r10 = r0.f3540v
            r11 = -1
            if (r5 == r10) goto L_0x0050
            int r5 = r0.r()
            int r5 = r5 - r9
            r10 = -1
            r12 = -1
            goto L_0x0057
        L_0x0050:
            int r5 = r0.r()
            r10 = r5
            r5 = 0
            r12 = 1
        L_0x0057:
            int r13 = r0.f3535q
            if (r13 != r9) goto L_0x0063
            boolean r13 = r0.r0()
            if (r13 == 0) goto L_0x0063
            r13 = 1
            goto L_0x0064
        L_0x0063:
            r13 = 0
        L_0x0064:
            int r14 = r0.G0(r5, r1, r2)
            r16 = r4
            r11 = r5
            r8 = -1
            r9 = 0
            r15 = -1
            r5 = r16
            r4 = 0
        L_0x0071:
            r17 = r5
            if (r11 == r10) goto L_0x0140
            int r5 = r0.G0(r11, r1, r2)
            android.view.View r1 = r0.q(r11)
            if (r1 != r3) goto L_0x0081
            goto L_0x0140
        L_0x0081:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L_0x0095
            if (r5 == r14) goto L_0x0095
            if (r16 == 0) goto L_0x008d
            goto L_0x0140
        L_0x008d:
            r18 = r3
            r19 = r9
            r21 = r10
            goto L_0x0131
        L_0x0095:
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r5 = (androidx.recyclerview.widget.GridLayoutManager.b) r5
            int r2 = r5.f3520e
            r18 = r3
            int r3 = r5.f3521f
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00ad
            if (r2 != r7) goto L_0x00ad
            if (r3 != r6) goto L_0x00ad
            return r1
        L_0x00ad:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00b5
            if (r16 == 0) goto L_0x00bd
        L_0x00b5:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto L_0x00c2
            if (r17 != 0) goto L_0x00c2
        L_0x00bd:
            r19 = r9
            r21 = r10
            goto L_0x0107
        L_0x00c2:
            int r19 = java.lang.Math.max(r2, r7)
            int r20 = java.lang.Math.min(r3, r6)
            r21 = r10
            int r10 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00e6
            if (r10 <= r9) goto L_0x00d9
        L_0x00d6:
            r19 = r9
            goto L_0x0107
        L_0x00d9:
            if (r10 != r9) goto L_0x00e3
            if (r2 <= r15) goto L_0x00df
            r10 = 1
            goto L_0x00e0
        L_0x00df:
            r10 = 0
        L_0x00e0:
            if (r13 != r10) goto L_0x00e3
            goto L_0x00d6
        L_0x00e3:
            r19 = r9
            goto L_0x0131
        L_0x00e6:
            if (r16 != 0) goto L_0x00e3
            r19 = r9
            B0.g r9 = r0.f3640c
            boolean r9 = r9.n(r1)
            if (r9 == 0) goto L_0x00fb
            B0.g r9 = r0.f3641d
            boolean r9 = r9.n(r1)
            if (r9 == 0) goto L_0x00fb
            goto L_0x0131
        L_0x00fb:
            if (r10 <= r4) goto L_0x00fe
            goto L_0x0107
        L_0x00fe:
            if (r10 != r4) goto L_0x0131
            if (r2 <= r8) goto L_0x0104
            r9 = 1
            goto L_0x0105
        L_0x0104:
            r9 = 0
        L_0x0105:
            if (r13 != r9) goto L_0x0131
        L_0x0107:
            boolean r9 = r1.hasFocusable()
            if (r9 == 0) goto L_0x011f
            int r5 = r5.f3520e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r9 = r3 - r2
            r16 = r1
            r15 = r5
            r5 = r17
            goto L_0x0135
        L_0x011f:
            int r4 = r5.f3520e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r2 = r3 - r2
            r5 = r1
            r8 = r4
            r9 = r19
            r4 = r2
            goto L_0x0135
        L_0x0131:
            r5 = r17
            r9 = r19
        L_0x0135:
            int r11 = r11 + r12
            r1 = r25
            r2 = r26
            r3 = r18
            r10 = r21
            goto L_0x0071
        L_0x0140:
            if (r16 == 0) goto L_0x0143
            return r16
        L_0x0143:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.H(android.view.View, int, androidx.recyclerview.widget.RecyclerView$k, androidx.recyclerview.widget.RecyclerView$m):android.view.View");
    }

    public final int H0(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (!mVar.h) {
            return this.f3518M.c(i2, this.f3513H);
        }
        int i3 = this.f3517L.get(i2, -1);
        if (i3 != -1) {
            return i3;
        }
        int b3 = kVar.b(i2);
        if (b3 != -1) {
            return this.f3518M.c(b3, this.f3513H);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i2);
        return 0;
    }

    public final int I0(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (!mVar.h) {
            this.f3518M.getClass();
            return 1;
        }
        int i3 = this.f3516K.get(i2, -1);
        if (i3 != -1) {
            return i3;
        }
        if (kVar.b(i2) == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i2);
            return 1;
        }
        this.f3518M.getClass();
        return 1;
    }

    public final void J0(View view, int i2, boolean z2) {
        int i3;
        int i4;
        boolean z3;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f3658b;
        int i5 = rect.top + rect.bottom + bVar.topMargin + bVar.bottomMargin;
        int i6 = rect.left + rect.right + bVar.leftMargin + bVar.rightMargin;
        int F02 = F0(bVar.f3520e, bVar.f3521f);
        if (this.f3535q == 1) {
            i3 = RecyclerView.f.s(false, F02, i2, i6, bVar.width);
            i4 = RecyclerView.f.s(true, this.f3537s.l(), this.f3650n, i5, bVar.height);
        } else {
            int s2 = RecyclerView.f.s(false, F02, i2, i5, bVar.height);
            int s3 = RecyclerView.f.s(true, this.f3537s.l(), this.f3649m, i6, bVar.width);
            i4 = s2;
            i3 = s3;
        }
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        if (z2) {
            z3 = W(view, i3, i4, gVar);
        } else {
            z3 = U(view, i3, i4, gVar);
        }
        if (z3) {
            view.measure(i3, i4);
        }
    }

    public final void K0() {
        int y2;
        int B2;
        if (this.f3535q == 1) {
            y2 = this.f3651o - A();
            B2 = z();
        } else {
            y2 = this.f3652p - y();
            B2 = B();
        }
        B0(y2 - B2);
    }

    public final int O(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        K0();
        E0();
        return super.O(i2, kVar, mVar);
    }

    public final int P(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        K0();
        E0();
        return super.P(i2, kVar, mVar);
    }

    public final boolean X() {
        if (this.f3530B != null || this.f3512G) {
            return false;
        }
        return true;
    }

    public final void Z(RecyclerView.m mVar, C0330u uVar, L l2) {
        int i2 = this.f3513H;
        for (int i3 = 0; i3 < this.f3513H && (r3 = uVar.f3896d) >= 0 && r3 < mVar.b() && i2 > 0; i3++) {
            ((C0327q) l2).addPosition(uVar.f3896d, Math.max(0, uVar.f3899g));
            this.f3518M.getClass();
            i2--;
            uVar.f3896d += uVar.f3897e;
        }
    }

    public final boolean e(RecyclerView.g gVar) {
        return gVar instanceof b;
    }

    public final int h(RecyclerView.m mVar) {
        if (this.f3519O) {
            return C0(mVar);
        }
        return b0(mVar);
    }

    public final int i(RecyclerView.m mVar) {
        if (this.f3519O) {
            return D0(mVar);
        }
        return c0(mVar);
    }

    public final int k(RecyclerView.m mVar) {
        if (this.f3519O) {
            return C0(mVar);
        }
        return b0(mVar);
    }

    public final int l(RecyclerView.m mVar) {
        if (this.f3519O) {
            return D0(mVar);
        }
        return c0(mVar);
    }

    public final View m0(RecyclerView.k kVar, RecyclerView.m mVar, int i2, int i3, int i4) {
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
            if (C2 >= 0 && C2 < i4 && H0(C2, kVar, mVar) == 0) {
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

    public final RecyclerView.g n() {
        if (this.f3535q == 0) {
            return new b(-2, -1);
        }
        return new b(-1, -2);
    }

    public final RecyclerView.g o(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.k kVar, RecyclerView.m mVar, View view, h hVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            I(view, hVar);
            return;
        }
        b bVar = (b) layoutParams;
        int G02 = G0(bVar.f3657a.b(), kVar, mVar);
        if (this.f3535q == 0) {
            hVar.setCollectionItemInfo(m.a(false, bVar.f3520e, bVar.f3521f, G02, 1));
        } else {
            hVar.setCollectionItemInfo(m.a(false, G02, 1, bVar.f3520e, bVar.f3521f));
        }
    }

    public void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        this.f3518M.invalidateSpanIndexCache();
        this.f3518M.invalidateSpanGroupIndexCache();
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        this.f3518M.invalidateSpanIndexCache();
        this.f3518M.invalidateSpanGroupIndexCache();
    }

    public void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        this.f3518M.invalidateSpanIndexCache();
        this.f3518M.invalidateSpanGroupIndexCache();
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        this.f3518M.invalidateSpanIndexCache();
        this.f3518M.invalidateSpanGroupIndexCache();
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        this.f3518M.invalidateSpanIndexCache();
        this.f3518M.invalidateSpanGroupIndexCache();
    }

    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.m mVar) {
        boolean z2 = mVar.h;
        SparseIntArray sparseIntArray = this.f3517L;
        SparseIntArray sparseIntArray2 = this.f3516K;
        if (z2) {
            int r2 = r();
            for (int i2 = 0; i2 < r2; i2++) {
                b bVar = (b) q(i2).getLayoutParams();
                int b3 = bVar.f3657a.b();
                sparseIntArray2.put(b3, bVar.f3521f);
                sparseIntArray.put(b3, bVar.f3520e);
            }
        }
        super.onLayoutChildren(kVar, mVar);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    public void onLayoutCompleted(RecyclerView.m mVar) {
        super.onLayoutCompleted(mVar);
        this.f3512G = false;
    }

    public final RecyclerView.g p(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new b(layoutParams);
    }

    public final void s0(RecyclerView.k kVar, RecyclerView.m mVar, C0330u uVar, i iVar) {
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        View a3;
        RecyclerView.k kVar2 = kVar;
        RecyclerView.m mVar2 = mVar;
        C0330u uVar2 = uVar;
        i iVar2 = iVar;
        int j2 = this.f3537s.j();
        if (j2 != 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (r() > 0) {
            i2 = this.f3514I[this.f3513H];
        } else {
            i2 = 0;
        }
        if (z2) {
            K0();
        }
        if (uVar2.f3897e == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i12 = this.f3513H;
        if (!z3) {
            i12 = H0(uVar2.f3896d, kVar2, mVar2) + I0(uVar2.f3896d, kVar2, mVar2);
        }
        int i13 = 0;
        while (i13 < this.f3513H && (r14 = uVar2.f3896d) >= 0 && r14 < mVar2.b() && i12 > 0) {
            int i14 = uVar2.f3896d;
            int I02 = I0(i14, kVar2, mVar2);
            if (I02 <= this.f3513H) {
                i12 -= I02;
                if (i12 < 0 || (a3 = uVar2.a(kVar2)) == null) {
                    break;
                }
                this.f3515J[i13] = a3;
                i13++;
            } else {
                throw new IllegalArgumentException("Item at position " + i14 + " requires " + I02 + " spans but GridLayoutManager has only " + this.f3513H + " spans.");
            }
        }
        if (i13 == 0) {
            iVar2.f5900b = true;
            return;
        }
        if (z3) {
            i4 = i13;
            i5 = 0;
            i3 = 1;
        } else {
            i5 = i13 - 1;
            i4 = -1;
            i3 = -1;
        }
        int i15 = 0;
        while (i5 != i4) {
            View view = this.f3515J[i5];
            b bVar = (b) view.getLayoutParams();
            int I03 = I0(RecyclerView.f.C(view), kVar2, mVar2);
            bVar.f3521f = I03;
            bVar.f3520e = i15;
            i15 += I03;
            i5 += i3;
        }
        float f2 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i13; i17++) {
            View view2 = this.f3515J[i17];
            if (uVar2.f3902k != null) {
                z4 = false;
                if (z3) {
                    addDisappearingView(view2);
                } else {
                    addDisappearingView(view2, 0);
                }
            } else if (z3) {
                addView(view2);
                z4 = false;
            } else {
                z4 = false;
                addView(view2, 0);
            }
            calculateItemDecorationsForChild(view2, this.N);
            J0(view2, j2, z4);
            int c3 = this.f3537s.c(view2);
            if (c3 > i16) {
                i16 = c3;
            }
            float d3 = (((float) this.f3537s.d(view2)) * 1.0f) / ((float) ((b) view2.getLayoutParams()).f3521f);
            if (d3 > f2) {
                f2 = d3;
            }
        }
        if (z2) {
            B0(Math.max(Math.round(f2 * ((float) this.f3513H)), i2));
            i16 = 0;
            for (int i18 = 0; i18 < i13; i18++) {
                View view3 = this.f3515J[i18];
                J0(view3, 1073741824, true);
                int c4 = this.f3537s.c(view3);
                if (c4 > i16) {
                    i16 = c4;
                }
            }
        }
        for (int i19 = 0; i19 < i13; i19++) {
            View view4 = this.f3515J[i19];
            if (this.f3537s.c(view4) != i16) {
                b bVar2 = (b) view4.getLayoutParams();
                Rect rect = bVar2.f3658b;
                int i20 = rect.top + rect.bottom + bVar2.topMargin + bVar2.bottomMargin;
                int i21 = rect.left + rect.right + bVar2.leftMargin + bVar2.rightMargin;
                int F02 = F0(bVar2.f3520e, bVar2.f3521f);
                if (this.f3535q == 1) {
                    i11 = RecyclerView.f.s(false, F02, 1073741824, i21, bVar2.width);
                    i10 = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    i10 = RecyclerView.f.s(false, F02, 1073741824, i20, bVar2.height);
                    i11 = makeMeasureSpec;
                }
                if (W(view4, i11, i10, (RecyclerView.g) view4.getLayoutParams())) {
                    view4.measure(i11, i10);
                }
            }
        }
        iVar2.f5899a = i16;
        if (this.f3535q == 1) {
            if (uVar2.f3898f == -1) {
                int i22 = uVar2.f3894b;
                int i23 = i22;
                i6 = i22 - i16;
                i9 = i23;
            } else {
                i6 = uVar2.f3894b;
                i9 = i6 + i16;
            }
            i8 = 0;
            i7 = 0;
        } else {
            if (uVar2.f3898f == -1) {
                int i24 = uVar2.f3894b;
                i8 = i24 - i16;
                i7 = i24;
            } else {
                int i25 = uVar2.f3894b;
                i7 = i25 + i16;
                i8 = i25;
            }
            i9 = 0;
            i6 = 0;
        }
        for (int i26 = 0; i26 < i13; i26++) {
            View view5 = this.f3515J[i26];
            b bVar3 = (b) view5.getLayoutParams();
            if (this.f3535q != 1) {
                i6 = B() + this.f3514I[bVar3.f3520e];
                i9 = this.f3537s.d(view5) + i6;
            } else if (r0()) {
                i7 = this.f3514I[this.f3513H - bVar3.f3520e] + z();
                i8 = i7 - this.f3537s.d(view5);
            } else {
                i8 = z() + this.f3514I[bVar3.f3520e];
                i7 = this.f3537s.d(view5) + i8;
            }
            int i27 = i9;
            View view6 = view5;
            int i28 = i7;
            int i29 = i6;
            layoutDecoratedWithMargins(view6, i8, i29, i28, i27);
            i6 = i29;
            i7 = i28;
            View view7 = view6;
            i9 = i27;
            if (bVar3.f3657a.h() || bVar3.f3657a.k()) {
                iVar2.f5901c = true;
            }
            iVar2.f5902d = view7.hasFocusable() | iVar2.f5902d;
        }
        Arrays.fill(this.f3515J, (Object) null);
    }

    public void setMeasuredDimension(Rect rect, int i2, int i3) {
        int i4;
        int i5;
        if (this.f3514I == null) {
            super.setMeasuredDimension(rect, i2, i3);
        }
        int A2 = A() + z();
        int y2 = y() + B();
        if (this.f3535q == 1) {
            int height = rect.height() + y2;
            RecyclerView recyclerView = this.f3639b;
            Method method = C0167x0.f1675a;
            i5 = RecyclerView.f.f(i3, height, recyclerView.getMinimumHeight());
            int[] iArr = this.f3514I;
            i4 = RecyclerView.f.f(i2, iArr[iArr.length - 1] + A2, this.f3639b.getMinimumWidth());
        } else {
            int width = rect.width() + A2;
            RecyclerView recyclerView2 = this.f3639b;
            Method method2 = C0167x0.f1675a;
            i4 = RecyclerView.f.f(i2, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f3514I;
            i5 = RecyclerView.f.f(i3, iArr2[iArr2.length - 1] + y2, this.f3639b.getMinimumHeight());
        }
        setMeasuredDimension(i4, i5);
    }

    public void setSpanCount(int i2) {
        if (i2 != this.f3513H) {
            this.f3512G = true;
            if (i2 >= 1) {
                this.f3513H = i2;
                this.f3518M.invalidateSpanIndexCache();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException(I.c.h(i2, "Span count should be at least 1. Provided "));
        }
    }

    public void setSpanSizeLookup(c cVar) {
        this.f3518M = cVar;
    }

    public void setStackFromEnd(boolean z2) {
        if (!z2) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public void setUsingSpansToEstimateScrollbarDimensions(boolean z2) {
        this.f3519O = z2;
    }

    public final int t(RecyclerView.k kVar, RecyclerView.m mVar) {
        if (this.f3535q == 1) {
            return this.f3513H;
        }
        if (mVar.b() < 1) {
            return 0;
        }
        return G0(mVar.b() - 1, kVar, mVar) + 1;
    }

    public final void t0(RecyclerView.k kVar, RecyclerView.m mVar, C0329t tVar, int i2) {
        boolean z2;
        K0();
        if (mVar.b() > 0 && !mVar.h) {
            if (i2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int H02 = H0(tVar.f3889b, kVar, mVar);
            if (z2) {
                while (H02 > 0) {
                    int i3 = tVar.f3889b;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    tVar.f3889b = i4;
                    H02 = H0(i4, kVar, mVar);
                }
            } else {
                int b3 = mVar.b() - 1;
                int i5 = tVar.f3889b;
                while (i5 < b3) {
                    int i6 = i5 + 1;
                    int H03 = H0(i6, kVar, mVar);
                    if (H03 <= H02) {
                        break;
                    }
                    i5 = i6;
                    H02 = H03;
                }
                tVar.f3889b = i5;
            }
        }
        E0();
    }

    public static class b extends RecyclerView.g {

        /* renamed from: e  reason: collision with root package name */
        public int f3520e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f3521f = 0;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public b(int i2, int i3) {
            super(i2, i3);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(RecyclerView.g gVar) {
            super(gVar);
        }
    }

    public GridLayoutManager(Context context, int i2) {
        super(context);
        setSpanCount(i2);
    }

    public GridLayoutManager(Context context, int i2, int i3, boolean z2) {
        super(context, i3, z2);
        setSpanCount(i2);
    }
}
