package x1;

import android.view.View;
import android.view.ViewGroup;
import b0.C0346h;
import com.bumptech.glide.d;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;

/* renamed from: x1.f  reason: case insensitive filesystem */
public final class C0798f extends C0346h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f7607a;

    public C0798f(SideSheetBehavior sideSheetBehavior) {
        this.f7607a = sideSheetBehavior;
    }

    public final int a(View view, int i2) {
        SideSheetBehavior sideSheetBehavior = this.f7607a;
        return d.k(i2, sideSheetBehavior.f4770a.A(), sideSheetBehavior.f4770a.z());
    }

    public final int b(View view, int i2) {
        return view.getTop();
    }

    public final int c(View view) {
        SideSheetBehavior sideSheetBehavior = this.f7607a;
        return sideSheetBehavior.f4780l + sideSheetBehavior.f4783o;
    }

    public final boolean e(View view, int i2) {
        WeakReference weakReference;
        SideSheetBehavior sideSheetBehavior = this.f7607a;
        if (sideSheetBehavior.h == 1 || (weakReference = sideSheetBehavior.f4784p) == null || weakReference.get() != view) {
            return false;
        }
        return true;
    }

    public void onViewDragStateChanged(int i2) {
        if (i2 == 1) {
            SideSheetBehavior sideSheetBehavior = this.f7607a;
            if (sideSheetBehavior.f4776g) {
                sideSheetBehavior.l(1);
            }
        }
    }

    public void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
        View view2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.f7607a;
        WeakReference weakReference = sideSheetBehavior.f4785q;
        if (weakReference != null) {
            view2 = (View) weakReference.get();
        } else {
            view2 = null;
        }
        if (!(view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null)) {
            sideSheetBehavior.f4770a.a0(marginLayoutParams, view.getLeft(), view.getRight());
            view2.setLayoutParams(marginLayoutParams);
        }
        LinkedHashSet<C0795c> linkedHashSet = sideSheetBehavior.f4790v;
        if (!linkedHashSet.isEmpty()) {
            float g2 = sideSheetBehavior.f4770a.g(i2);
            for (C0795c onSlide : linkedHashSet) {
                onSlide.onSlide(view, g2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0051, code lost:
        if (java.lang.Math.abs(r4 - r0.f4770a.x()) < java.lang.Math.abs(r4 - r0.f4770a.y())) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0021, code lost:
        if (r0.f4770a.J(r3) == false) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewReleased(android.view.View r3, float r4, float r5) {
        /*
            r2 = this;
            com.google.android.material.sidesheet.SideSheetBehavior r0 = r2.f7607a
            com.bumptech.glide.d r1 = r0.f4770a
            boolean r1 = r1.H(r4)
            if (r1 == 0) goto L_0x000b
            goto L_0x0053
        L_0x000b:
            com.bumptech.glide.d r1 = r0.f4770a
            boolean r1 = r1.W(r3, r4)
            if (r1 == 0) goto L_0x0024
            com.bumptech.glide.d r1 = r0.f4770a
            boolean r4 = r1.K(r4, r5)
            if (r4 != 0) goto L_0x0055
            com.bumptech.glide.d r4 = r0.f4770a
            boolean r4 = r4.J(r3)
            if (r4 == 0) goto L_0x0053
            goto L_0x0055
        L_0x0024:
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x0036
            float r4 = java.lang.Math.abs(r4)
            float r5 = java.lang.Math.abs(r5)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x0036
            goto L_0x0055
        L_0x0036:
            int r4 = r3.getLeft()
            com.bumptech.glide.d r5 = r0.f4770a
            int r5 = r5.x()
            int r5 = r4 - r5
            int r5 = java.lang.Math.abs(r5)
            com.bumptech.glide.d r1 = r0.f4770a
            int r1 = r1.y()
            int r4 = r4 - r1
            int r4 = java.lang.Math.abs(r4)
            if (r5 >= r4) goto L_0x0055
        L_0x0053:
            r4 = 3
            goto L_0x0056
        L_0x0055:
            r4 = 5
        L_0x0056:
            r5 = 1
            r0.n(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.C0798f.onViewReleased(android.view.View, float, float):void");
    }
}
