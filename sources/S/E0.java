package S;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

public abstract class E0 {

    /* renamed from: a  reason: collision with root package name */
    public static int[] f1535a;

    public static void notifySubtreeAccessibilityStateChanged(ViewParent viewParent, View view, View view2, int i2) {
        viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i2);
    }

    public static void onNestedPreScroll(ViewParent viewParent, View view, int i2, int i3, int[] iArr) {
        onNestedPreScroll(viewParent, view, i2, i3, iArr, 0);
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (viewParent instanceof O) {
            ((O) viewParent).onNestedScroll(view, i2, i3, i4, i5, i6, iArr);
            return;
        }
        int i7 = i2;
        View view2 = view;
        int[] iArr2 = iArr;
        int i8 = i6;
        int i9 = i5;
        int i10 = i4;
        int i11 = i3;
        int i12 = i7;
        iArr2[0] = iArr2[0] + i10;
        iArr2[1] = iArr2[1] + i9;
        if (viewParent instanceof N) {
            ((N) viewParent).onNestedScroll(view2, i12, i11, i10, i9, i8);
        } else if (i8 == 0) {
            ViewParent viewParent2 = viewParent;
            try {
                D0.d(viewParent2, view2, i12, i11, i10, i9);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent2 + " does not implement interface method onNestedScroll", e2);
            }
        }
    }

    public static void onNestedScrollAccepted(ViewParent viewParent, View view, View view2, int i2) {
        onNestedScrollAccepted(viewParent, view, view2, i2, 0);
    }

    public static void onStopNestedScroll(ViewParent viewParent, View view) {
        onStopNestedScroll(viewParent, view, 0);
    }

    public static void onNestedPreScroll(ViewParent viewParent, View view, int i2, int i3, int[] iArr, int i4) {
        if (viewParent instanceof N) {
            ((N) viewParent).onNestedPreScroll(view, i2, i3, iArr, i4);
        } else if (i4 == 0) {
            try {
                D0.c(viewParent, view, i2, i3, iArr);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e2);
            }
        }
    }

    public static void onNestedScrollAccepted(ViewParent viewParent, View view, View view2, int i2, int i3) {
        if (viewParent instanceof N) {
            ((N) viewParent).onNestedScrollAccepted(view, view2, i2, i3);
        } else if (i3 == 0) {
            try {
                D0.e(viewParent, view, view2, i2);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e2);
            }
        }
    }

    public static void onStopNestedScroll(ViewParent viewParent, View view, int i2) {
        if (viewParent instanceof N) {
            ((N) viewParent).onStopNestedScroll(view, i2);
        } else if (i2 == 0) {
            try {
                D0.g(viewParent, view);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e2);
            }
        }
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int i2, int i3, int i4, int i5) {
        int[] iArr = f1535a;
        if (iArr == null) {
            f1535a = new int[2];
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        onNestedScroll(viewParent, view, i2, i3, i4, i5, 0, f1535a);
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = f1535a;
        if (iArr == null) {
            f1535a = new int[2];
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        onNestedScroll(viewParent, view, i2, i3, i4, i5, i6, f1535a);
    }
}
