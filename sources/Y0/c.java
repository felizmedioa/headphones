package Y0;

import S.C0167x0;
import android.view.View;
import android.view.ViewParent;
import b0.C0346h;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.lang.reflect.Method;

public final class c extends C0346h {

    /* renamed from: a  reason: collision with root package name */
    public int f1916a;

    /* renamed from: b  reason: collision with root package name */
    public int f1917b = -1;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f1918c;

    public c(SwipeDismissBehavior swipeDismissBehavior) {
        this.f1918c = swipeDismissBehavior;
    }

    public final int a(View view, int i2) {
        boolean z2;
        int i3;
        int i4;
        int width;
        Method method = C0167x0.f1675a;
        if (view.getLayoutDirection() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i5 = this.f1918c.f4373f;
        if (i5 != 0) {
            if (i5 != 1) {
                i4 = this.f1916a - view.getWidth();
                i3 = view.getWidth() + this.f1916a;
            } else if (z2) {
                i4 = this.f1916a;
                width = view.getWidth();
            } else {
                i4 = this.f1916a - view.getWidth();
                i3 = this.f1916a;
            }
            return Math.min(Math.max(i4, i2), i3);
        } else if (z2) {
            i4 = this.f1916a - view.getWidth();
            i3 = this.f1916a;
            return Math.min(Math.max(i4, i2), i3);
        } else {
            i4 = this.f1916a;
            width = view.getWidth();
        }
        i3 = width + i4;
        return Math.min(Math.max(i4, i2), i3);
    }

    public final int b(View view, int i2) {
        return view.getTop();
    }

    public final int c(View view) {
        return view.getWidth();
    }

    public final boolean e(View view, int i2) {
        int i3 = this.f1917b;
        if ((i3 == -1 || i3 == i2) && this.f1918c.l(view)) {
            return true;
        }
        return false;
    }

    public void onViewCaptured(View view, int i2) {
        this.f1917b = i2;
        this.f1916a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f1918c;
            swipeDismissBehavior.f4370c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f4370c = false;
        }
    }

    public void onViewDragStateChanged(int i2) {
        this.f1918c.getClass();
    }

    public void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
        SwipeDismissBehavior swipeDismissBehavior = this.f1918c;
        float width = ((float) view.getWidth()) * swipeDismissBehavior.h;
        float width2 = ((float) view.getWidth()) * swipeDismissBehavior.f4375i;
        float abs = (float) Math.abs(i2 - this.f1916a);
        if (abs <= width) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((abs - width) / (width2 - width))), 1.0f));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0051, code lost:
        if (java.lang.Math.abs(r4) >= java.lang.Math.round(((float) r9.getWidth()) * r0.f4374g)) goto L_0x0053;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewReleased(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.f1917b = r11
            int r11 = r9.getWidth()
            com.google.android.material.behavior.SwipeDismissBehavior r0 = r8.f1918c
            r1 = 0
            r2 = 1
            r3 = 0
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x0039
            java.lang.reflect.Method r5 = S.C0167x0.f1675a
            int r5 = r9.getLayoutDirection()
            if (r5 != r2) goto L_0x001a
            r5 = 1
            goto L_0x001b
        L_0x001a:
            r5 = 0
        L_0x001b:
            int r6 = r0.f4373f
            r7 = 2
            if (r6 != r7) goto L_0x0021
            goto L_0x0053
        L_0x0021:
            if (r6 != 0) goto L_0x002d
            if (r5 == 0) goto L_0x002a
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x0067
            goto L_0x0053
        L_0x002a:
            if (r4 <= 0) goto L_0x0067
            goto L_0x0053
        L_0x002d:
            if (r6 != r2) goto L_0x0067
            if (r5 == 0) goto L_0x0034
            if (r4 <= 0) goto L_0x0067
            goto L_0x0053
        L_0x0034:
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x0067
            goto L_0x0053
        L_0x0039:
            int r4 = r9.getLeft()
            int r5 = r8.f1916a
            int r4 = r4 - r5
            int r5 = r9.getWidth()
            float r5 = (float) r5
            float r6 = r0.f4374g
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            int r4 = java.lang.Math.abs(r4)
            if (r4 < r5) goto L_0x0067
        L_0x0053:
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 < 0) goto L_0x0062
            int r10 = r9.getLeft()
            int r1 = r8.f1916a
            if (r10 >= r1) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            int r1 = r1 + r11
            goto L_0x006a
        L_0x0062:
            int r10 = r8.f1916a
            int r1 = r10 - r11
            goto L_0x006a
        L_0x0067:
            int r1 = r8.f1916a
            r2 = 0
        L_0x006a:
            b0.i r10 = r0.f4368a
            int r11 = r9.getTop()
            boolean r10 = r10.n(r1, r11)
            if (r10 == 0) goto L_0x007e
            Y0.e r10 = new Y0.e
            r10.<init>(r0, r9, r2)
            S.C0167x0.postOnAnimation(r9, r10)
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.c.onViewReleased(android.view.View, float, float):void");
    }
}
