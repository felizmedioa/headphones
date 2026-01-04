package a1;

import android.view.View;
import b0.C0346h;
import com.bumptech.glide.d;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* renamed from: a1.d  reason: case insensitive filesystem */
public final class C0217d extends C0346h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f2081a;

    public C0217d(BottomSheetBehavior bottomSheetBehavior) {
        this.f2081a = bottomSheetBehavior;
    }

    public final int a(View view, int i2) {
        return view.getLeft();
    }

    public final int b(View view, int i2) {
        return d.k(i2, this.f2081a.s(), d());
    }

    public final int d() {
        BottomSheetBehavior bottomSheetBehavior = this.f2081a;
        if (bottomSheetBehavior.f4418J) {
            return bottomSheetBehavior.f4428U;
        }
        return bottomSheetBehavior.f4416H;
    }

    public final boolean e(View view, int i2) {
        View view2;
        BottomSheetBehavior bottomSheetBehavior = this.f2081a;
        int i3 = bottomSheetBehavior.f4421M;
        if (i3 == 1 || bottomSheetBehavior.f4439c0) {
            return false;
        }
        if (i3 == 3 && bottomSheetBehavior.f4435a0 == i2) {
            WeakReference weakReference = bottomSheetBehavior.f4430W;
            if (weakReference != null) {
                view2 = (View) weakReference.get();
            } else {
                view2 = null;
            }
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.f4429V;
        if (weakReference2 == null || weakReference2.get() != view) {
            return false;
        }
        return true;
    }

    public void onViewDragStateChanged(int i2) {
        if (i2 == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.f2081a;
            if (bottomSheetBehavior.f4420L) {
                bottomSheetBehavior.v(1);
            }
        }
    }

    public void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
        this.f2081a.o(i3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006c, code lost:
        if (java.lang.Math.abs(r6.getTop() - r2.s()) < java.lang.Math.abs(r6.getTop() - r2.f4414F)) goto L_0x000d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b7, code lost:
        if (java.lang.Math.abs(r7 - r2.f4413E) < java.lang.Math.abs(r7 - r2.f4416H)) goto L_0x000d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001c, code lost:
        if (r7 > r2.f4414F) goto L_0x00e1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewReleased(android.view.View r6, float r7, float r8) {
        /*
            r5 = this;
            r0 = 6
            r1 = 3
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = r5.f2081a
            r3 = 0
            int r4 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r4 >= 0) goto L_0x0020
            boolean r7 = r2.f4436b
            if (r7 == 0) goto L_0x0010
        L_0x000d:
            r0 = 3
            goto L_0x00e1
        L_0x0010:
            int r7 = r6.getTop()
            java.lang.System.currentTimeMillis()
            r2.getClass()
            int r8 = r2.f4414F
            if (r7 <= r8) goto L_0x000d
            goto L_0x00e1
        L_0x0020:
            boolean r4 = r2.f4418J
            if (r4 == 0) goto L_0x006f
            boolean r4 = r2.w(r6, r8)
            if (r4 == 0) goto L_0x006f
            float r7 = java.lang.Math.abs(r7)
            float r3 = java.lang.Math.abs(r8)
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 >= 0) goto L_0x003d
            int r7 = r2.f4442e
            float r7 = (float) r7
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x004c
        L_0x003d:
            int r7 = r6.getTop()
            int r8 = r2.f4428U
            int r3 = r2.s()
            int r3 = r3 + r8
            int r3 = r3 / 2
            if (r7 <= r3) goto L_0x004f
        L_0x004c:
            r0 = 5
            goto L_0x00e1
        L_0x004f:
            boolean r7 = r2.f4436b
            if (r7 == 0) goto L_0x0054
            goto L_0x000d
        L_0x0054:
            int r7 = r6.getTop()
            int r8 = r2.s()
            int r7 = r7 - r8
            int r7 = java.lang.Math.abs(r7)
            int r8 = r6.getTop()
            int r3 = r2.f4414F
            int r8 = r8 - r3
            int r8 = java.lang.Math.abs(r8)
            if (r7 >= r8) goto L_0x00e1
            goto L_0x000d
        L_0x006f:
            r4 = 4
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x00a0
            float r7 = java.lang.Math.abs(r7)
            float r8 = java.lang.Math.abs(r8)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L_0x0081
            goto L_0x00a0
        L_0x0081:
            boolean r7 = r2.f4436b
            if (r7 == 0) goto L_0x0087
        L_0x0085:
            r0 = 4
            goto L_0x00e1
        L_0x0087:
            int r7 = r6.getTop()
            int r8 = r2.f4414F
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r1 = r2.f4416H
            int r7 = r7 - r1
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x0085
            r2.getClass()
            goto L_0x00e1
        L_0x00a0:
            int r7 = r6.getTop()
            boolean r8 = r2.f4436b
            if (r8 == 0) goto L_0x00bb
            int r8 = r2.f4413E
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r0 = r2.f4416H
            int r7 = r7 - r0
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x0085
            goto L_0x000d
        L_0x00bb:
            int r8 = r2.f4414F
            if (r7 >= r8) goto L_0x00cf
            int r8 = r2.f4416H
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            if (r7 >= r8) goto L_0x00cb
            goto L_0x000d
        L_0x00cb:
            r2.getClass()
            goto L_0x00e1
        L_0x00cf:
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r1 = r2.f4416H
            int r7 = r7 - r1
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x0085
            r2.getClass()
        L_0x00e1:
            r2.getClass()
            r7 = 1
            r2.x(r6, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.C0217d.onViewReleased(android.view.View, float, float):void");
    }
}
