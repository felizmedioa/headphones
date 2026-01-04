package com.google.android.material.carousel;

import B0.g;
import I.c;
import W0.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.Q;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import d1.C0393b;
import d1.C0394c;
import d1.C0395d;
import d1.C0396e;
import d1.C0397f;
import d1.C0398g;
import d1.C0399h;
import d1.C0400i;
import d1.k;
import d1.l;
import d1.m;
import d1.n;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class CarouselLayoutManager extends RecyclerView.f implements Q {

    /* renamed from: A  reason: collision with root package name */
    public C0399h f4513A;

    /* renamed from: B  reason: collision with root package name */
    public final View.OnLayoutChangeListener f4514B;

    /* renamed from: C  reason: collision with root package name */
    public int f4515C;

    /* renamed from: D  reason: collision with root package name */
    public int f4516D;

    /* renamed from: E  reason: collision with root package name */
    public int f4517E;

    /* renamed from: q  reason: collision with root package name */
    public int f4518q;

    /* renamed from: r  reason: collision with root package name */
    public int f4519r;

    /* renamed from: s  reason: collision with root package name */
    public int f4520s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f4521t;

    /* renamed from: u  reason: collision with root package name */
    public final C0396e f4522u;

    /* renamed from: v  reason: collision with root package name */
    public C0400i f4523v;

    /* renamed from: w  reason: collision with root package name */
    public m f4524w;

    /* renamed from: x  reason: collision with root package name */
    public l f4525x;

    /* renamed from: y  reason: collision with root package name */
    public int f4526y;

    /* renamed from: z  reason: collision with root package name */
    public HashMap f4527z;

    public CarouselLayoutManager() {
        this(new n());
    }

    public static g k0(List list, float f2, boolean z2) {
        float f3;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        float f6 = Float.MAX_VALUE;
        float f7 = -3.4028235E38f;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < list.size(); i6++) {
            k kVar = (k) list.get(i6);
            if (z2) {
                f3 = kVar.f5028b;
            } else {
                f3 = kVar.f5027a;
            }
            float abs = Math.abs(f3 - f2);
            if (f3 <= f2 && abs <= f4) {
                i2 = i6;
                f4 = abs;
            }
            if (f3 > f2 && abs <= f5) {
                i4 = i6;
                f5 = abs;
            }
            if (f3 <= f6) {
                i3 = i6;
                f6 = f3;
            }
            if (f3 > f7) {
                i5 = i6;
                f7 = f3;
            }
        }
        if (i2 == -1) {
            i2 = i3;
        }
        if (i4 == -1) {
            i4 = i5;
        }
        return new g((k) list.get(i2), (k) list.get(i4));
    }

    public final boolean F() {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003b, code lost:
        if (r8 == 1) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (m0() != false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0049, code lost:
        if (r8 == 1) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0052, code lost:
        if (m0() != false) goto L_0x003d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View H(android.view.View r5, int r6, androidx.recyclerview.widget.RecyclerView.k r7, androidx.recyclerview.widget.RecyclerView.m r8) {
        /*
            r4 = this;
            int r8 = r4.r()
            if (r8 != 0) goto L_0x0008
            goto L_0x009d
        L_0x0008:
            d1.h r8 = r4.f4513A
            int r8 = r8.f5016a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = -1
            r2 = 1
            if (r6 == r2) goto L_0x0047
            r3 = 2
            if (r6 == r3) goto L_0x003d
            r3 = 17
            if (r6 == r3) goto L_0x004c
            r3 = 33
            if (r6 == r3) goto L_0x0049
            r3 = 66
            if (r6 == r3) goto L_0x003f
            r3 = 130(0x82, float:1.82E-43)
            if (r6 == r3) goto L_0x003b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown focus request:"
            r8.<init>(r3)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            java.lang.String r8 = "CarouselLayoutManager"
            android.util.Log.d(r8, r6)
        L_0x0038:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0055
        L_0x003b:
            if (r8 != r2) goto L_0x0038
        L_0x003d:
            r6 = 1
            goto L_0x0055
        L_0x003f:
            if (r8 != 0) goto L_0x0038
            boolean r6 = r4.m0()
            if (r6 == 0) goto L_0x003d
        L_0x0047:
            r6 = -1
            goto L_0x0055
        L_0x0049:
            if (r8 != r2) goto L_0x0038
            goto L_0x0047
        L_0x004c:
            if (r8 != 0) goto L_0x0038
            boolean r6 = r4.m0()
            if (r6 == 0) goto L_0x0047
            goto L_0x003d
        L_0x0055:
            if (r6 != r0) goto L_0x0058
            goto L_0x009d
        L_0x0058:
            r8 = 0
            if (r6 != r1) goto L_0x0092
            int r5 = androidx.recyclerview.widget.RecyclerView.f.C(r5)
            if (r5 != 0) goto L_0x0062
            goto L_0x009d
        L_0x0062:
            android.view.View r5 = r4.q(r8)
            int r5 = androidx.recyclerview.widget.RecyclerView.f.C(r5)
            int r5 = r5 - r2
            if (r5 < 0) goto L_0x0081
            int r6 = r4.w()
            if (r5 < r6) goto L_0x0074
            goto L_0x0081
        L_0x0074:
            float r6 = r4.d0(r5)
            d1.d r5 = r4.p0(r7, r6, r5)
            android.view.View r6 = r5.f5009a
            r4.Y(r6, r8, r5)
        L_0x0081:
            boolean r5 = r4.m0()
            if (r5 == 0) goto L_0x008d
            int r5 = r4.r()
            int r8 = r5 + -1
        L_0x008d:
            android.view.View r5 = r4.q(r8)
            return r5
        L_0x0092:
            int r5 = androidx.recyclerview.widget.RecyclerView.f.C(r5)
            int r6 = r4.w()
            int r6 = r6 - r2
            if (r5 != r6) goto L_0x009f
        L_0x009d:
            r5 = 0
            return r5
        L_0x009f:
            int r5 = r4.r()
            int r5 = r5 - r2
            android.view.View r5 = r4.q(r5)
            int r5 = androidx.recyclerview.widget.RecyclerView.f.C(r5)
            int r5 = r5 + r2
            if (r5 < 0) goto L_0x00c3
            int r6 = r4.w()
            if (r5 < r6) goto L_0x00b6
            goto L_0x00c3
        L_0x00b6:
            float r6 = r4.d0(r5)
            d1.d r5 = r4.p0(r7, r6, r5)
            android.view.View r6 = r5.f5009a
            r4.Y(r6, r1, r5)
        L_0x00c3:
            boolean r5 = r4.m0()
            if (r5 == 0) goto L_0x00ca
            goto L_0x00d0
        L_0x00ca:
            int r5 = r4.r()
            int r8 = r5 + -1
        L_0x00d0:
            android.view.View r5 = r4.q(r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.H(android.view.View, int, androidx.recyclerview.widget.RecyclerView$k, androidx.recyclerview.widget.RecyclerView$m):android.view.View");
    }

    public final boolean M(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z3) {
        int j02;
        if (this.f4524w == null || (j02 = j0(RecyclerView.f.C(view), h0(RecyclerView.f.C(view)))) == 0) {
            return false;
        }
        int i2 = this.f4518q;
        int i3 = this.f4519r;
        int i4 = this.f4520s;
        int i5 = i2 + j02;
        if (i5 < i3) {
            j02 = i3 - i2;
        } else if (i5 > i4) {
            j02 = i4 - i2;
        }
        int j03 = j0(RecyclerView.f.C(view), this.f4524w.b((float) (i2 + j02), (float) i3, (float) i4));
        if (l0()) {
            recyclerView.scrollBy(j03, 0);
            return true;
        }
        recyclerView.scrollBy(0, j03);
        return true;
    }

    public final int O(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (l0()) {
            return s0(i2, kVar, mVar);
        }
        return 0;
    }

    public final int P(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        if (d()) {
            return s0(i2, kVar, mVar);
        }
        return 0;
    }

    public final void Y(View view, int i2, C0395d dVar) {
        float f2 = this.f4525x.f5034a / 2.0f;
        addView(view, i2);
        float f3 = dVar.f5010b;
        this.f4513A.layoutDecoratedWithMargins(view, (int) (f3 - f2), (int) (f3 + f2));
    }

    public final float Z(float f2, float f3) {
        if (m0()) {
            return f2 - f3;
        }
        return f2 + f3;
    }

    public final PointF a(int i2) {
        if (this.f4524w == null) {
            return null;
        }
        int i02 = i0(i2, h0(i2)) - this.f4518q;
        if (l0()) {
            return new PointF((float) i02, 0.0f);
        }
        return new PointF(0.0f, (float) i02);
    }

    public final void a0(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        float d02 = d0(i2);
        while (i2 < mVar.b()) {
            C0395d p02 = p0(kVar, d02, i2);
            float f2 = p02.f5010b;
            g gVar = p02.f5011c;
            if (!n0(f2, gVar)) {
                d02 = Z(d02, this.f4525x.f5034a);
                if (!o0(f2, gVar)) {
                    Y(p02.f5009a, -1, p02);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b0(int i2, RecyclerView.k kVar) {
        float d02 = d0(i2);
        while (i2 >= 0) {
            C0395d p02 = p0(kVar, d02, i2);
            g gVar = p02.f5011c;
            float f2 = p02.f5010b;
            if (!o0(f2, gVar)) {
                float f3 = this.f4525x.f5034a;
                if (m0()) {
                    d02 += f3;
                } else {
                    d02 -= f3;
                }
                if (!n0(f2, gVar)) {
                    Y(p02.f5009a, 0, p02);
                }
                i2--;
            } else {
                return;
            }
        }
    }

    public final boolean c() {
        return l0();
    }

    public final float c0(View view, float f2, g gVar) {
        k kVar = (k) gVar.f262b;
        float f3 = kVar.f5028b;
        k kVar2 = (k) gVar.f263c;
        float f4 = kVar2.f5028b;
        float f5 = kVar.f5027a;
        float f6 = kVar2.f5027a;
        float b3 = a.b(f3, f4, f5, f6, f2);
        if (kVar2 != this.f4525x.b() && kVar != this.f4525x.d()) {
            return b3;
        }
        return (((1.0f - kVar2.f5029c) + (this.f4513A.a((RecyclerView.g) view.getLayoutParams()) / this.f4525x.f5034a)) * (f2 - f6)) + b3;
    }

    public final boolean d() {
        return !l0();
    }

    public final float d0(int i2) {
        return Z((float) (this.f4513A.f() - this.f4518q), this.f4525x.f5034a * ((float) i2));
    }

    public final void e0(RecyclerView.k kVar, RecyclerView.m mVar) {
        while (r() > 0) {
            View q2 = q(0);
            float g02 = g0(q2);
            if (!o0(g02, k0(this.f4525x.f5035b, g02, true))) {
                break;
            }
            removeAndRecycleView(q2, kVar);
        }
        while (r() - 1 >= 0) {
            View q3 = q(r() - 1);
            float g03 = g0(q3);
            if (!n0(g03, k0(this.f4525x.f5035b, g03, true))) {
                break;
            }
            removeAndRecycleView(q3, kVar);
        }
        if (r() == 0) {
            b0(this.f4526y - 1, kVar);
            a0(this.f4526y, kVar, mVar);
        } else {
            int C2 = RecyclerView.f.C(q(0));
            int C3 = RecyclerView.f.C(q(r() - 1));
            b0(C2 - 1, kVar);
            a0(C3 + 1, kVar, mVar);
        }
        u0();
    }

    public final int f0() {
        if (l0()) {
            return this.f3651o;
        }
        return this.f3652p;
    }

    public final int g(RecyclerView.m mVar) {
        if (r() == 0 || this.f4524w == null || w() <= 1) {
            return 0;
        }
        return (int) (((float) this.f3651o) * (this.f4524w.f5038a.f5034a / ((float) i(mVar))));
    }

    public final float g0(View view) {
        int centerY;
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        if (l0()) {
            centerY = rect.centerX();
        } else {
            centerY = rect.centerY();
        }
        return (float) centerY;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        float f2;
        super.getDecoratedBoundsWithMargins(view, rect);
        float centerY = (float) rect.centerY();
        if (l0()) {
            centerY = (float) rect.centerX();
        }
        g k02 = k0(this.f4525x.f5035b, centerY, true);
        k kVar = (k) k02.f262b;
        float f3 = kVar.f5030d;
        k kVar2 = (k) k02.f263c;
        float b3 = a.b(f3, kVar2.f5030d, kVar.f5028b, kVar2.f5028b, centerY);
        float f4 = 0.0f;
        if (l0()) {
            f2 = (((float) rect.width()) - b3) / 2.0f;
        } else {
            f2 = 0.0f;
        }
        if (!l0()) {
            f4 = (((float) rect.height()) - b3) / 2.0f;
        }
        rect.set((int) (((float) rect.left) + f2), (int) (((float) rect.top) + f4), (int) (((float) rect.right) - f2), (int) (((float) rect.bottom) - f4));
    }

    public final int h(RecyclerView.m mVar) {
        return this.f4518q;
    }

    public final l h0(int i2) {
        l lVar;
        HashMap hashMap = this.f4527z;
        if (hashMap == null || (lVar = (l) hashMap.get(Integer.valueOf(d.k(i2, 0, Math.max(0, w() - 1))))) == null) {
            return this.f4524w.f5038a;
        }
        return lVar;
    }

    public final int i(RecyclerView.m mVar) {
        return this.f4520s - this.f4519r;
    }

    public final int i0(int i2, l lVar) {
        if (m0()) {
            float f2 = lVar.f5034a;
            return (int) (((((float) f0()) - lVar.c().f5027a) - (((float) i2) * f2)) - (f2 / 2.0f));
        }
        return (int) ((lVar.f5034a / 2.0f) + ((((float) i2) * lVar.f5034a) - lVar.a().f5027a));
    }

    public final int j(RecyclerView.m mVar) {
        if (r() == 0 || this.f4524w == null || w() <= 1) {
            return 0;
        }
        return (int) (((float) this.f3652p) * (this.f4524w.f5038a.f5034a / ((float) l(mVar))));
    }

    public final int j0(int i2, l lVar) {
        int i3;
        int i4 = Integer.MAX_VALUE;
        for (k kVar : lVar.f5035b.subList(lVar.f5036c, lVar.f5037d + 1)) {
            float f2 = lVar.f5034a;
            float f3 = (f2 / 2.0f) + (((float) i2) * f2);
            if (m0()) {
                i3 = (int) ((((float) f0()) - kVar.f5027a) - f3);
            } else {
                i3 = (int) (f3 - kVar.f5027a);
            }
            int i5 = i3 - this.f4518q;
            if (Math.abs(i4) > Math.abs(i5)) {
                i4 = i5;
            }
        }
        return i4;
    }

    public final int k(RecyclerView.m mVar) {
        return this.f4518q;
    }

    public final int l(RecyclerView.m mVar) {
        return this.f4520s - this.f4519r;
    }

    public final boolean l0() {
        if (this.f4513A.f5016a == 0) {
            return true;
        }
        return false;
    }

    public final boolean m0() {
        if (!l0() || x() != 1) {
            return false;
        }
        return true;
    }

    public void measureChildWithMargins(View view, int i2, int i3) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final RecyclerView.g n() {
        return new RecyclerView.g(-2, -2);
    }

    public final boolean n0(float f2, g gVar) {
        float f3;
        k kVar = (k) gVar.f262b;
        float f4 = kVar.f5030d;
        k kVar2 = (k) gVar.f263c;
        float b3 = a.b(f4, kVar2.f5030d, kVar.f5028b, kVar2.f5028b, f2) / 2.0f;
        if (m0()) {
            f3 = f2 + b3;
        } else {
            f3 = f2 - b3;
        }
        if (m0()) {
            if (f3 < 0.0f) {
                return true;
            }
            return false;
        } else if (f3 > ((float) f0())) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean o0(float f2, g gVar) {
        k kVar = (k) gVar.f262b;
        float f3 = kVar.f5030d;
        k kVar2 = (k) gVar.f263c;
        float Z2 = Z(f2, a.b(f3, kVar2.f5030d, kVar.f5028b, kVar2.f5028b, f2) / 2.0f);
        if (m0()) {
            if (Z2 > ((float) f0())) {
                return true;
            }
            return false;
        } else if (Z2 < 0.0f) {
            return true;
        } else {
            return false;
        }
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        C0400i iVar = this.f4523v;
        Context context = recyclerView.getContext();
        float f2 = iVar.f5017a;
        if (f2 <= 0.0f) {
            f2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        iVar.f5017a = f2;
        float f3 = iVar.f5018b;
        if (f3 <= 0.0f) {
            f3 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        iVar.f5018b = f3;
        r0();
        recyclerView.addOnLayoutChangeListener(this.f4514B);
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.k kVar) {
        super.onDetachedFromWindow(recyclerView, kVar);
        recyclerView.removeOnLayoutChangeListener(this.f4514B);
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (r() > 0) {
            accessibilityEvent.setFromIndex(RecyclerView.f.C(q(0)));
            accessibilityEvent.setToIndex(RecyclerView.f.C(q(r() - 1)));
        }
    }

    public void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsAdded(recyclerView, i2, i3);
        int w2 = w();
        int i4 = this.f4515C;
        if (w2 != i4 && this.f4524w != null) {
            if (this.f4523v.c(this, i4)) {
                r0();
            }
            this.f4515C = w2;
        }
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsRemoved(recyclerView, i2, i3);
        int w2 = w();
        int i4 = this.f4515C;
        if (w2 != i4 && this.f4524w != null) {
            if (this.f4523v.c(this, i4)) {
                r0();
            }
            this.f4515C = w2;
        }
    }

    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.m mVar) {
        boolean z2;
        l lVar;
        k kVar2;
        float f2;
        l lVar2;
        k kVar3;
        float f3;
        float f4;
        int i2;
        int i3;
        int i4;
        float f5;
        int i5;
        int i6;
        int i7;
        if (mVar.b() <= 0 || ((float) f0()) <= 0.0f) {
            removeAndRecycleAllViews(kVar);
            this.f4526y = 0;
            return;
        }
        boolean m02 = m0();
        if (this.f4524w == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            q0(kVar);
        }
        m mVar2 = this.f4524w;
        boolean m03 = m0();
        if (m03) {
            lVar = mVar2.a();
        } else {
            lVar = mVar2.c();
        }
        if (m03) {
            kVar2 = lVar.c();
        } else {
            kVar2 = lVar.a();
        }
        float f6 = kVar2.f5027a;
        float f7 = lVar.f5034a / 2.0f;
        if (m0()) {
            f2 = f6 + f7;
        } else {
            f2 = f6 - f7;
        }
        int f8 = (int) (((float) this.f4513A.f()) - f2);
        m mVar3 = this.f4524w;
        boolean m04 = m0();
        if (m04) {
            lVar2 = mVar3.c();
        } else {
            lVar2 = mVar3.a();
        }
        if (m04) {
            kVar3 = lVar2.a();
        } else {
            kVar3 = lVar2.c();
        }
        float b3 = ((float) (mVar.b() - 1)) * lVar2.f5034a;
        if (m04) {
            f3 = -1.0f;
        } else {
            f3 = 1.0f;
        }
        float f9 = b3 * f3;
        if (m04) {
            f4 = -kVar3.f5033g;
        } else {
            f4 = kVar3.h;
        }
        int f10 = (int) ((f9 - (kVar3.f5027a - ((float) this.f4513A.f()))) + (((float) this.f4513A.c()) - kVar3.f5027a) + f4);
        if (m04) {
            i2 = Math.min(0, f10);
        } else {
            i2 = Math.max(0, f10);
        }
        if (m02) {
            i3 = i2;
        } else {
            i3 = f8;
        }
        this.f4519r = i3;
        if (m02) {
            i2 = f8;
        }
        this.f4520s = i2;
        if (z2) {
            this.f4518q = f8;
            m mVar4 = this.f4524w;
            int w2 = w();
            int i8 = this.f4519r;
            int i9 = this.f4520s;
            boolean m05 = m0();
            l lVar3 = mVar4.f5038a;
            HashMap hashMap = new HashMap();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = -1;
                f5 = lVar3.f5034a;
                if (i10 >= w2) {
                    break;
                }
                if (m05) {
                    i7 = (w2 - i10) - 1;
                } else {
                    i7 = i10;
                }
                float f11 = ((float) i7) * f5;
                if (!m05) {
                    i12 = 1;
                }
                float f12 = f11 * ((float) i12);
                float f13 = ((float) i9) - mVar4.f5044g;
                List list = mVar4.f5040c;
                if (f12 > f13 || i10 >= w2 - list.size()) {
                    hashMap.put(Integer.valueOf(i7), (l) list.get(d.k(i11, 0, list.size() - 1)));
                    i11++;
                }
                i10++;
            }
            int i13 = 0;
            for (int i14 = w2 - 1; i14 >= 0; i14--) {
                if (m05) {
                    i5 = (w2 - i14) - 1;
                } else {
                    i5 = i14;
                }
                float f14 = ((float) i5) * f5;
                if (m05) {
                    i6 = -1;
                } else {
                    i6 = 1;
                }
                float f15 = f14 * ((float) i6);
                float f16 = ((float) i8) + mVar4.f5043f;
                List list2 = mVar4.f5039b;
                if (f15 < f16 || i14 < list2.size()) {
                    hashMap.put(Integer.valueOf(i5), (l) list2.get(d.k(i13, 0, list2.size() - 1)));
                    i13++;
                }
            }
            this.f4527z = hashMap;
            int i15 = this.f4516D;
            if (i15 != -1) {
                this.f4518q = i0(i15, h0(i15));
            }
        }
        int i16 = this.f4518q;
        int i17 = this.f4519r;
        int i18 = this.f4520s;
        if (i16 < i17) {
            i4 = i17 - i16;
        } else if (i16 > i18) {
            i4 = i18 - i16;
        } else {
            i4 = 0;
        }
        this.f4518q = i4 + i16;
        this.f4526y = d.k(this.f4526y, 0, mVar.b());
        t0(this.f4524w);
        detachAndScrapAttachedViews(kVar);
        e0(kVar, mVar);
        this.f4515C = w();
    }

    public void onLayoutCompleted(RecyclerView.m mVar) {
        super.onLayoutCompleted(mVar);
        if (r() == 0) {
            this.f4526y = 0;
        } else {
            this.f4526y = RecyclerView.f.C(q(0));
        }
        u0();
    }

    public final C0395d p0(RecyclerView.k kVar, float f2, int i2) {
        View view = kVar.i(Long.MAX_VALUE, i2).f3700a;
        measureChildWithMargins(view, 0, 0);
        float Z2 = Z(f2, this.f4525x.f5034a / 2.0f);
        g k02 = k0(this.f4525x.f5035b, Z2, false);
        return new C0395d(view, Z2, c0(view, Z2, k02), k02);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0294, code lost:
        if (r3 == r5) goto L_0x029a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0260  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0249 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x023b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q0(androidx.recyclerview.widget.RecyclerView.k r30) {
        /*
            r29 = this;
            r0 = r29
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3 = 0
            r4 = r30
            androidx.recyclerview.widget.RecyclerView$o r1 = r4.i(r1, r3)
            android.view.View r1 = r1.f3700a
            r0.measureChildWithMargins(r1, r3, r3)
            d1.i r2 = r0.f4523v
            d1.l r1 = r2.b(r0, r1)
            boolean r2 = r0.m0()
            r4 = 1
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 == 0) goto L_0x006f
            int r2 = r0.f0()
            float r2 = (float) r2
            d1.j r6 = new d1.j
            float r7 = r1.f5034a
            r6.<init>(r7, r2)
            d1.k r7 = r1.d()
            float r7 = r7.f5028b
            float r2 = r2 - r7
            d1.k r7 = r1.d()
            float r7 = r7.f5030d
            float r7 = r7 / r5
            float r2 = r2 - r7
            java.util.List r12 = r1.f5035b
            int r7 = r12.size()
            int r7 = r7 - r4
            r13 = r7
        L_0x0045:
            if (r13 < 0) goto L_0x006b
            java.lang.Object r7 = r12.get(r13)
            r14 = r7
            d1.k r14 = (d1.k) r14
            float r9 = r14.f5030d
            float r7 = r9 / r5
            float r7 = r7 + r2
            int r8 = r1.f5036c
            if (r13 < r8) goto L_0x005d
            int r8 = r1.f5037d
            if (r13 > r8) goto L_0x005d
            r10 = 1
            goto L_0x005e
        L_0x005d:
            r10 = 0
        L_0x005e:
            float r8 = r14.f5029c
            boolean r11 = r14.f5031e
            r6.a(r7, r8, r9, r10, r11)
            float r7 = r14.f5030d
            float r2 = r2 + r7
            int r13 = r13 + -1
            goto L_0x0045
        L_0x006b:
            d1.l r1 = r6.d()
        L_0x006f:
            r6 = r1
            int r1 = r0.r()
            if (r1 <= 0) goto L_0x0091
            android.view.View r1 = r0.q(r3)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$g r1 = (androidx.recyclerview.widget.RecyclerView.g) r1
            d1.h r2 = r0.f4513A
            int r2 = r2.f5016a
            if (r2 != 0) goto L_0x008c
            int r2 = r1.leftMargin
            int r1 = r1.rightMargin
        L_0x008a:
            int r2 = r2 + r1
            goto L_0x0092
        L_0x008c:
            int r2 = r1.topMargin
            int r1 = r1.bottomMargin
            goto L_0x008a
        L_0x0091:
            r2 = 0
        L_0x0092:
            float r1 = (float) r2
            androidx.recyclerview.widget.RecyclerView r2 = r0.f3639b
            if (r2 == 0) goto L_0x009d
            boolean r2 = r2.f3594g
            if (r2 == 0) goto L_0x009d
            r2 = 0
            goto L_0x00b1
        L_0x009d:
            d1.i r2 = r0.f4523v
            r2.getClass()
            d1.h r2 = r0.f4513A
            int r2 = r2.f5016a
            if (r2 != r4) goto L_0x00ad
            int r2 = r0.B()
            goto L_0x00b1
        L_0x00ad:
            int r2 = r0.z()
        L_0x00b1:
            float r2 = (float) r2
            androidx.recyclerview.widget.RecyclerView r7 = r0.f3639b
            if (r7 == 0) goto L_0x00bc
            boolean r7 = r7.f3594g
            if (r7 == 0) goto L_0x00bc
            r7 = 0
            goto L_0x00d0
        L_0x00bc:
            d1.i r7 = r0.f4523v
            r7.getClass()
            d1.h r7 = r0.f4513A
            int r7 = r7.f5016a
            if (r7 != r4) goto L_0x00cc
            int r7 = r0.y()
            goto L_0x00d0
        L_0x00cc:
            int r7 = r0.A()
        L_0x00d0:
            float r13 = (float) r7
            d1.m r14 = new d1.m
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r15.add(r6)
            r7 = 0
        L_0x00dc:
            java.util.List r8 = r6.f5035b
            int r9 = r8.size()
            if (r7 >= r9) goto L_0x00f2
            java.lang.Object r9 = r8.get(r7)
            d1.k r9 = (d1.k) r9
            boolean r9 = r9.f5031e
            if (r9 != 0) goto L_0x00ef
            goto L_0x00f3
        L_0x00ef:
            int r7 = r7 + 1
            goto L_0x00dc
        L_0x00f2:
            r7 = -1
        L_0x00f3:
            boolean r9 = r0.l0()
            if (r9 == 0) goto L_0x00fe
            int r9 = r0.f3651o
        L_0x00fb:
            float r9 = (float) r9
            r12 = r9
            goto L_0x0101
        L_0x00fe:
            int r9 = r0.f3652p
            goto L_0x00fb
        L_0x0101:
            d1.k r9 = r6.a()
            float r9 = r9.f5028b
            d1.k r11 = r6.a()
            float r11 = r11.f5030d
            float r11 = r11 / r5
            float r9 = r9 - r11
            r23 = 0
            r24 = 0
            int r11 = r6.f5037d
            r30 = 1073741824(0x40000000, float:2.0)
            int r5 = r6.f5036c
            int r9 = (r9 > r24 ? 1 : (r9 == r24 ? 0 : -1))
            if (r9 < 0) goto L_0x013b
            d1.k r9 = r6.a()
        L_0x0121:
            int r4 = r8.size()
            if (r3 >= r4) goto L_0x0135
            java.lang.Object r4 = r8.get(r3)
            d1.k r4 = (d1.k) r4
            boolean r10 = r4.f5031e
            if (r10 != 0) goto L_0x0132
            goto L_0x0137
        L_0x0132:
            int r3 = r3 + 1
            goto L_0x0121
        L_0x0135:
            r4 = r23
        L_0x0137:
            if (r9 != r4) goto L_0x013b
            r3 = -1
            goto L_0x013e
        L_0x013b:
            r3 = -1
            if (r7 != r3) goto L_0x0153
        L_0x013e:
            int r4 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r4 <= 0) goto L_0x0150
            r4 = 1
            d1.l r2 = d1.m.f(r6, r2, r12, r4, r1)
            r15.add(r2)
            r28 = r5
            r26 = r11
            goto L_0x0228
        L_0x0150:
            r26 = r11
            goto L_0x0189
        L_0x0153:
            int r4 = r5 - r7
            d1.k r9 = r6.b()
            float r9 = r9.f5028b
            d1.k r10 = r6.b()
            float r10 = r10.f5030d
            float r10 = r10 / r30
            float r9 = r9 - r10
            if (r4 > 0) goto L_0x018d
            d1.k r10 = r6.a()
            float r10 = r10.f5032f
            int r10 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1))
            if (r10 <= 0) goto L_0x018d
            d1.k r2 = r6.a()
            float r2 = r2.f5032f
            float r9 = r9 + r2
            r7 = 0
            int r10 = r6.f5036c
            r2 = r8
            r8 = 0
            r4 = r11
            int r11 = r6.f5037d
            r26 = r4
            d1.l r4 = d1.m.e(r6, r7, r8, r9, r10, r11, r12)
            r15.add(r4)
            r8 = r2
        L_0x0189:
            r28 = r5
            goto L_0x0228
        L_0x018d:
            r26 = r11
            r22 = r12
            r10 = 0
            r11 = 0
        L_0x0193:
            if (r10 >= r4) goto L_0x0189
            int r12 = r15.size()
            r25 = 1
            int r12 = r12 + -1
            java.lang.Object r12 = r15.get(r12)
            d1.l r12 = (d1.l) r12
            int r3 = r7 + r10
            int r16 = r8.size()
            int r16 = r16 + -1
            java.lang.Object r17 = r8.get(r3)
            r18 = r3
            r3 = r17
            d1.k r3 = (d1.k) r3
            float r3 = r3.f5032f
            float r11 = r11 + r3
            int r3 = r18 + -1
            if (r3 < 0) goto L_0x01f2
            java.lang.Object r3 = r8.get(r3)
            d1.k r3 = (d1.k) r3
            float r3 = r3.f5029c
            r16 = r3
            int r3 = r12.f5037d
            r27 = r4
        L_0x01ca:
            java.util.List r4 = r12.f5035b
            r28 = r5
            int r5 = r4.size()
            if (r3 >= r5) goto L_0x01e7
            java.lang.Object r4 = r4.get(r3)
            d1.k r4 = (d1.k) r4
            float r4 = r4.f5029c
            int r4 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x01e2
            r4 = 1
            goto L_0x01ed
        L_0x01e2:
            int r3 = r3 + 1
            r5 = r28
            goto L_0x01ca
        L_0x01e7:
            int r3 = r4.size()
            r4 = 1
            int r3 = r3 - r4
        L_0x01ed:
            int r16 = r3 + -1
        L_0x01ef:
            r18 = r16
            goto L_0x01f8
        L_0x01f2:
            r27 = r4
            r28 = r5
            r4 = 1
            goto L_0x01ef
        L_0x01f8:
            int r5 = r28 - r10
            int r20 = r5 + -1
            int r3 = r26 - r10
            int r21 = r3 + -1
            float r19 = r9 + r11
            r17 = r7
            r16 = r12
            d1.l r3 = d1.m.e(r16, r17, r18, r19, r20, r21, r22)
            r12 = r22
            int r5 = r27 + -1
            if (r10 != r5) goto L_0x0218
            int r5 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r5 <= 0) goto L_0x0218
            d1.l r3 = d1.m.f(r3, r2, r12, r4, r1)
        L_0x0218:
            r15.add(r3)
            int r10 = r10 + 1
            r22 = r12
            r7 = r17
            r4 = r27
            r5 = r28
            r3 = -1
            goto L_0x0193
        L_0x0228:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r6)
            int r3 = r8.size()
            r25 = 1
            int r3 = r3 + -1
            r10 = r3
        L_0x0239:
            if (r10 < 0) goto L_0x0249
            java.lang.Object r3 = r8.get(r10)
            d1.k r3 = (d1.k) r3
            boolean r3 = r3.f5031e
            if (r3 != 0) goto L_0x0246
            goto L_0x024a
        L_0x0246:
            int r10 = r10 + -1
            goto L_0x0239
        L_0x0249:
            r10 = -1
        L_0x024a:
            boolean r3 = r0.l0()
            if (r3 == 0) goto L_0x0255
            int r3 = r0.f3651o
        L_0x0252:
            float r3 = (float) r3
            r12 = r3
            goto L_0x0258
        L_0x0255:
            int r3 = r0.f3652p
            goto L_0x0252
        L_0x0258:
            int r3 = r0.f3652p
            boolean r4 = r0.l0()
            if (r4 == 0) goto L_0x0262
            int r3 = r0.f3651o
        L_0x0262:
            d1.k r4 = r6.c()
            float r4 = r4.f5028b
            d1.k r5 = r6.c()
            float r5 = r5.f5030d
            float r5 = r5 / r30
            float r5 = r5 + r4
            float r3 = (float) r3
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x0297
            d1.k r3 = r6.c()
            int r4 = r8.size()
            r25 = 1
            int r4 = r4 + -1
        L_0x0282:
            if (r4 < 0) goto L_0x0292
            java.lang.Object r5 = r8.get(r4)
            d1.k r5 = (d1.k) r5
            boolean r7 = r5.f5031e
            if (r7 != 0) goto L_0x028f
            goto L_0x0294
        L_0x028f:
            int r4 = r4 + -1
            goto L_0x0282
        L_0x0292:
            r5 = r23
        L_0x0294:
            if (r3 != r5) goto L_0x0297
            goto L_0x029a
        L_0x0297:
            r3 = -1
            if (r10 != r3) goto L_0x02a8
        L_0x029a:
            int r3 = (r13 > r24 ? 1 : (r13 == r24 ? 0 : -1))
            if (r3 <= 0) goto L_0x0367
            r3 = 0
            d1.l r1 = d1.m.f(r6, r13, r12, r3, r1)
            r2.add(r1)
            goto L_0x0367
        L_0x02a8:
            int r3 = r10 - r26
            d1.k r4 = r6.b()
            float r4 = r4.f5028b
            d1.k r5 = r6.b()
            float r5 = r5.f5030d
            float r5 = r5 / r30
            float r4 = r4 - r5
            if (r3 > 0) goto L_0x02dc
            d1.k r5 = r6.c()
            float r5 = r5.f5032f
            int r5 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r5 <= 0) goto L_0x02dc
            d1.k r1 = r6.c()
            float r1 = r1.f5032f
            float r9 = r4 - r1
            r7 = 0
            int r10 = r6.f5036c
            r8 = 0
            int r11 = r6.f5037d
            d1.l r1 = d1.m.e(r6, r7, r8, r9, r10, r11, r12)
            r2.add(r1)
            goto L_0x0367
        L_0x02dc:
            r22 = r12
            r5 = 0
            r7 = 0
        L_0x02e0:
            if (r5 >= r3) goto L_0x0367
            int r9 = r2.size()
            r25 = 1
            int r9 = r9 + -1
            java.lang.Object r9 = r2.get(r9)
            d1.l r9 = (d1.l) r9
            int r11 = r10 - r5
            java.lang.Object r12 = r8.get(r11)
            d1.k r12 = (d1.k) r12
            float r12 = r12.f5032f
            float r7 = r7 + r12
            int r11 = r11 + 1
            int r12 = r8.size()
            if (r11 >= r12) goto L_0x0333
            java.lang.Object r11 = r8.get(r11)
            d1.k r11 = (d1.k) r11
            float r11 = r11.f5029c
            int r12 = r9.f5036c
            int r12 = r12 + -1
        L_0x030f:
            if (r12 < 0) goto L_0x032a
            r30 = r3
            java.util.List r3 = r9.f5035b
            java.lang.Object r3 = r3.get(r12)
            d1.k r3 = (d1.k) r3
            float r3 = r3.f5029c
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0325
            r3 = r12
        L_0x0322:
            r25 = 1
            goto L_0x032e
        L_0x0325:
            int r12 = r12 + -1
            r3 = r30
            goto L_0x030f
        L_0x032a:
            r30 = r3
            r3 = 0
            goto L_0x0322
        L_0x032e:
            int r3 = r3 + 1
            r18 = r3
            goto L_0x0337
        L_0x0333:
            r30 = r3
            r18 = 0
        L_0x0337:
            int r3 = r28 + r5
            int r20 = r3 + 1
            int r11 = r26 + r5
            int r21 = r11 + 1
            float r19 = r4 - r7
            r16 = r9
            r17 = r10
            d1.l r3 = d1.m.e(r16, r17, r18, r19, r20, r21, r22)
            r12 = r22
            int r9 = r30 + -1
            if (r5 != r9) goto L_0x0359
            int r9 = (r13 > r24 ? 1 : (r13 == r24 ? 0 : -1))
            if (r9 <= 0) goto L_0x0359
            r9 = 0
            d1.l r3 = d1.m.f(r3, r13, r12, r9, r1)
            goto L_0x035a
        L_0x0359:
            r9 = 0
        L_0x035a:
            r2.add(r3)
            int r5 = r5 + 1
            r3 = r30
            r22 = r12
            r10 = r17
            goto L_0x02e0
        L_0x0367:
            r14.<init>(r6, r15, r2)
            r0.f4524w = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.q0(androidx.recyclerview.widget.RecyclerView$k):void");
    }

    public final void r0() {
        this.f4524w = null;
        requestLayout();
    }

    public final int s0(int i2, RecyclerView.k kVar, RecyclerView.m mVar) {
        float f2;
        if (r() == 0 || i2 == 0) {
            return 0;
        }
        if (this.f4524w == null) {
            q0(kVar);
        }
        int i3 = this.f4518q;
        int i4 = this.f4519r;
        int i5 = this.f4520s;
        int i6 = i3 + i2;
        if (i6 < i4) {
            i2 = i4 - i3;
        } else if (i6 > i5) {
            i2 = i5 - i3;
        }
        this.f4518q = i3 + i2;
        t0(this.f4524w);
        float f3 = this.f4525x.f5034a / 2.0f;
        float d02 = d0(RecyclerView.f.C(q(0)));
        Rect rect = new Rect();
        if (m0()) {
            f2 = this.f4525x.c().f5028b;
        } else {
            f2 = this.f4525x.a().f5028b;
        }
        float f4 = Float.MAX_VALUE;
        for (int i7 = 0; i7 < r(); i7++) {
            View q2 = q(i7);
            float Z2 = Z(d02, f3);
            float c02 = c0(q2, Z2, k0(this.f4525x.f5035b, Z2, false));
            super.getDecoratedBoundsWithMargins(q2, rect);
            this.f4513A.offsetChild(q2, rect, f3, c02);
            float abs = Math.abs(f2 - c02);
            if (q2 != null && abs < f4) {
                this.f4516D = RecyclerView.f.C(q2);
                f4 = abs;
            }
            d02 = Z(d02, this.f4525x.f5034a);
        }
        e0(kVar, mVar);
        return i2;
    }

    public void scrollToPosition(int i2) {
        this.f4516D = i2;
        if (this.f4524w != null) {
            this.f4518q = i0(i2, h0(i2));
            this.f4526y = d.k(i2, 0, Math.max(0, w() - 1));
            t0(this.f4524w);
            requestLayout();
        }
    }

    public void setCarouselAlignment(int i2) {
        this.f4517E = i2;
        r0();
    }

    public void setCarouselStrategy(C0400i iVar) {
        this.f4523v = iVar;
        r0();
    }

    public void setDebuggingEnabled(RecyclerView recyclerView, boolean z2) {
        this.f4521t = z2;
        C0396e eVar = this.f4522u;
        recyclerView.removeItemDecoration(eVar);
        if (z2) {
            recyclerView.addItemDecoration(eVar);
        }
        recyclerView.invalidateItemDecorations();
    }

    public void setOrientation(int i2) {
        C0399h hVar;
        if (i2 == 0 || i2 == 1) {
            assertNotInLayoutOrScroll((String) null);
            C0399h hVar2 = this.f4513A;
            if (hVar2 == null || i2 != hVar2.f5016a) {
                if (i2 == 0) {
                    hVar = new C0398g(this);
                } else if (i2 == 1) {
                    hVar = new C0397f(this);
                } else {
                    throw new IllegalArgumentException("invalid orientation");
                }
                this.f4513A = hVar;
                r0();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(c.h(i2, "invalid orientation:"));
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.m mVar, int i2) {
        C0394c cVar = new C0394c(this, recyclerView.getContext());
        cVar.setTargetPosition(i2);
        startSmoothScroll(cVar);
    }

    public final void t0(m mVar) {
        l lVar;
        int i2 = this.f4520s;
        int i3 = this.f4519r;
        if (i2 <= i3) {
            if (m0()) {
                lVar = mVar.a();
            } else {
                lVar = mVar.c();
            }
            this.f4525x = lVar;
        } else {
            this.f4525x = mVar.b((float) this.f4518q, (float) i3, (float) i2);
        }
        List list = this.f4525x.f5035b;
        C0396e eVar = this.f4522u;
        eVar.getClass();
        eVar.f5013b = Collections.unmodifiableList(list);
    }

    public final void u0() {
        if (this.f4521t && r() >= 1) {
            int i2 = 0;
            while (i2 < r() - 1) {
                int C2 = RecyclerView.f.C(q(i2));
                int i3 = i2 + 1;
                int C3 = RecyclerView.f.C(q(i3));
                if (C2 > C3) {
                    if (this.f4521t && Log.isLoggable("CarouselLayoutManager", 3)) {
                        Log.d("CarouselLayoutManager", "internal representation of views on the screen");
                        for (int i4 = 0; i4 < r(); i4++) {
                            View q2 = q(i4);
                            float g02 = g0(q2);
                            Log.d("CarouselLayoutManager", "item position " + RecyclerView.f.C(q2) + ", center:" + g02 + ", child index:" + i4);
                        }
                        Log.d("CarouselLayoutManager", "==============");
                    }
                    throw new IllegalStateException("Detected invalid child order. Child at index [" + i2 + "] had adapter position [" + C2 + "] and child at index [" + i3 + "] had adapter position [" + C3 + "].");
                }
                i2 = i3;
            }
        }
    }

    public CarouselLayoutManager(C0400i iVar) {
        this(iVar, 0);
    }

    public CarouselLayoutManager(C0400i iVar, int i2) {
        this.f4521t = false;
        this.f4522u = new C0396e();
        this.f4526y = 0;
        this.f4514B = new C0393b(this);
        this.f4516D = -1;
        this.f4517E = 0;
        setCarouselStrategy(iVar);
        setOrientation(i2);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.f4521t = false;
        this.f4522u = new C0396e();
        this.f4526y = 0;
        this.f4514B = new C0393b(this);
        this.f4516D = -1;
        this.f4517E = 0;
        setCarouselStrategy(new n());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1782f);
            setCarouselAlignment(obtainStyledAttributes.getInt(0, 0));
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
