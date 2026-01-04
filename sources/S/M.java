package S;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

public class M {

    /* renamed from: a  reason: collision with root package name */
    public ViewParent f1542a;

    /* renamed from: b  reason: collision with root package name */
    public ViewParent f1543b;

    /* renamed from: c  reason: collision with root package name */
    public final View f1544c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1545d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f1546e;

    public M(View view) {
        this.f1544c = view;
    }

    public final boolean a(float f2, float f3, boolean z2) {
        ViewParent e2;
        if (this.f1545d && (e2 = e(0)) != null) {
            try {
                return D0.a(e2, this.f1544c, f2, f3, z2);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + e2 + " does not implement interface method onNestedFling", e3);
            }
        }
        return false;
    }

    public final boolean b(float f2, float f3) {
        ViewParent e2;
        if (this.f1545d && (e2 = e(0)) != null) {
            try {
                return D0.b(e2, this.f1544c, f2, f3);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + e2 + " does not implement interface method onNestedPreFling", e3);
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r8 = r17;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(int r13, int r14, int[] r15, int[] r16, int r17) {
        /*
            r12 = this;
            r0 = r16
            boolean r1 = r12.f1545d
            r2 = 0
            if (r1 == 0) goto L_0x005e
            r8 = r17
            android.view.ViewParent r3 = r12.e(r8)
            if (r3 != 0) goto L_0x0010
            goto L_0x005e
        L_0x0010:
            r1 = 1
            if (r13 != 0) goto L_0x001d
            if (r14 == 0) goto L_0x0016
            goto L_0x001d
        L_0x0016:
            if (r0 == 0) goto L_0x005e
            r0[r2] = r2
            r0[r1] = r2
            return r2
        L_0x001d:
            android.view.View r9 = r12.f1544c
            if (r0 == 0) goto L_0x002b
            r9.getLocationInWindow(r0)
            r4 = r0[r2]
            r5 = r0[r1]
            r10 = r4
            r11 = r5
            goto L_0x002d
        L_0x002b:
            r10 = 0
            r11 = 0
        L_0x002d:
            if (r15 != 0) goto L_0x003a
            int[] r15 = r12.f1546e
            if (r15 != 0) goto L_0x0038
            r15 = 2
            int[] r15 = new int[r15]
            r12.f1546e = r15
        L_0x0038:
            int[] r15 = r12.f1546e
        L_0x003a:
            r7 = r15
            r7[r2] = r2
            r7[r1] = r2
            android.view.View r4 = r12.f1544c
            r5 = r13
            r6 = r14
            S.E0.onNestedPreScroll(r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto L_0x0055
            r9.getLocationInWindow(r0)
            r13 = r0[r2]
            int r13 = r13 - r10
            r0[r2] = r13
            r13 = r0[r1]
            int r13 = r13 - r11
            r0[r1] = r13
        L_0x0055:
            r13 = r7[r2]
            if (r13 != 0) goto L_0x005d
            r13 = r7[r1]
            if (r13 == 0) goto L_0x005e
        L_0x005d:
            return r1
        L_0x005e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: S.M.c(int, int, int[], int[], int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r9 = r20;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(int r15, int r16, int r17, int r18, int[] r19, int r20, int[] r21) {
        /*
            r14 = this;
            r0 = r19
            boolean r1 = r14.f1545d
            r2 = 0
            if (r1 == 0) goto L_0x0062
            r9 = r20
            android.view.ViewParent r3 = r14.e(r9)
            if (r3 != 0) goto L_0x0010
            goto L_0x0062
        L_0x0010:
            r1 = 1
            if (r15 != 0) goto L_0x0021
            if (r16 != 0) goto L_0x0021
            if (r17 != 0) goto L_0x0021
            if (r18 == 0) goto L_0x001a
            goto L_0x0021
        L_0x001a:
            if (r0 == 0) goto L_0x0062
            r0[r2] = r2
            r0[r1] = r2
            return r2
        L_0x0021:
            android.view.View r11 = r14.f1544c
            if (r0 == 0) goto L_0x002f
            r11.getLocationInWindow(r0)
            r4 = r0[r2]
            r5 = r0[r1]
            r12 = r4
            r13 = r5
            goto L_0x0031
        L_0x002f:
            r12 = 0
            r13 = 0
        L_0x0031:
            if (r21 != 0) goto L_0x0044
            int[] r4 = r14.f1546e
            if (r4 != 0) goto L_0x003c
            r4 = 2
            int[] r4 = new int[r4]
            r14.f1546e = r4
        L_0x003c:
            int[] r4 = r14.f1546e
            r4[r2] = r2
            r4[r1] = r2
            r10 = r4
            goto L_0x0046
        L_0x0044:
            r10 = r21
        L_0x0046:
            android.view.View r4 = r14.f1544c
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            S.E0.onNestedScroll(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto L_0x0061
            r11.getLocationInWindow(r0)
            r15 = r0[r2]
            int r15 = r15 - r12
            r0[r2] = r15
            r15 = r0[r1]
            int r15 = r15 - r13
            r0[r1] = r15
        L_0x0061:
            return r1
        L_0x0062:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: S.M.d(int, int, int, int, int[], int, int[]):boolean");
    }

    public void dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        d(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    public final ViewParent e(int i2) {
        if (i2 == 0) {
            return this.f1542a;
        }
        if (i2 != 1) {
            return null;
        }
        return this.f1543b;
    }

    public final boolean f(int i2) {
        if (e(i2) != null) {
            return true;
        }
        return false;
    }

    public final boolean g(int i2, int i3) {
        boolean z2;
        if (f(i3)) {
            return true;
        }
        if (this.f1545d) {
            View view = this.f1544c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof N) {
                    z2 = ((N) parent).b(view2, view, i2, i3);
                } else {
                    if (i3 == 0) {
                        try {
                            z2 = D0.f(parent, view2, view, i2);
                        } catch (AbstractMethodError e2) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e2);
                        }
                    }
                    z2 = false;
                }
                if (z2) {
                    if (i3 == 0) {
                        this.f1542a = parent;
                    } else if (i3 == 1) {
                        this.f1543b = parent;
                    }
                    E0.onNestedScrollAccepted(parent, view2, view, i2, i3);
                    return true;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
        }
        return false;
    }

    public void onDetachedFromWindow() {
        C0167x0.stopNestedScroll(this.f1544c);
    }

    public void onStopNestedScroll(View view) {
        C0167x0.stopNestedScroll(this.f1544c);
    }

    public void setNestedScrollingEnabled(boolean z2) {
        if (this.f1545d) {
            C0167x0.stopNestedScroll(this.f1544c);
        }
        this.f1545d = z2;
    }

    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public void stopNestedScroll(int i2) {
        ViewParent e2 = e(i2);
        if (e2 != null) {
            E0.onStopNestedScroll(e2, this.f1544c, i2);
            if (i2 == 0) {
                this.f1542a = null;
            } else if (i2 == 1) {
                this.f1543b = null;
            }
        }
    }
}
