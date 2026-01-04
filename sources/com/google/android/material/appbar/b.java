package com.google.android.material.appbar;

import S.C0123b;
import android.os.Bundle;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

public final class b extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f4357d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f4358e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f4359f;

    public b(CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f4359f = baseBehavior;
        this.f4357d = appBarLayout;
        this.f4358e = coordinatorLayout;
    }

    public final boolean d(View view, int i2, Bundle bundle) {
        AppBarLayout appBarLayout = this.f4357d;
        if (i2 == 4096) {
            appBarLayout.setExpanded(false);
            return true;
        } else if (i2 != 8192) {
            return super.d(view, i2, bundle);
        } else {
            AppBarLayout.BaseBehavior baseBehavior = this.f4359f;
            if (baseBehavior.m() != 0) {
                View u2 = AppBarLayout.BaseBehavior.u(baseBehavior, this.f4358e);
                if (u2.canScrollVertically(-1)) {
                    int i3 = -appBarLayout.getDownNestedPreScrollRange();
                    if (i3 != 0) {
                        this.f4359f.onNestedPreScroll(this.f4358e, this.f4357d, u2, 0, i3, new int[]{0, 0}, 1);
                        return true;
                    }
                } else {
                    appBarLayout.setExpanded(true);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0015, code lost:
        r0 = r5.f4358e;
        r1 = r5.f4359f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onInitializeAccessibilityNodeInfo(android.view.View r6, T.h r7) {
        /*
            r5 = this;
            super.onInitializeAccessibilityNodeInfo(r6, r7)
            java.lang.Class<android.widget.ScrollView> r6 = android.widget.ScrollView.class
            java.lang.String r6 = r6.getName()
            r7.setClassName(r6)
            com.google.android.material.appbar.AppBarLayout r6 = r5.f4357d
            int r0 = r6.getTotalScrollRange()
            if (r0 != 0) goto L_0x0015
            goto L_0x0075
        L_0x0015:
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r5.f4358e
            com.google.android.material.appbar.AppBarLayout$BaseBehavior r1 = r5.f4359f
            android.view.View r0 = com.google.android.material.appbar.AppBarLayout.BaseBehavior.u(r1, r0)
            if (r0 != 0) goto L_0x0020
            goto L_0x0075
        L_0x0020:
            r1.getClass()
            int r2 = r6.getChildCount()
            r3 = 0
        L_0x0028:
            if (r3 >= r2) goto L_0x0075
            android.view.View r4 = r6.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$c r4 = (com.google.android.material.appbar.AppBarLayout.c) r4
            int r4 = r4.f4345a
            if (r4 == 0) goto L_0x0072
            int r2 = r1.m()
            int r3 = r6.getTotalScrollRange()
            int r3 = -r3
            r4 = 1
            if (r2 == r3) goto L_0x004c
            T.h$a r2 = T.h.a.f1702f
            r7.addAction((T.h.a) r2)
            r7.setScrollable(r4)
        L_0x004c:
            int r1 = r1.m()
            if (r1 == 0) goto L_0x0075
            r1 = -1
            boolean r0 = r0.canScrollVertically(r1)
            if (r0 == 0) goto L_0x0069
            int r6 = r6.getDownNestedPreScrollRange()
            int r6 = -r6
            if (r6 == 0) goto L_0x0075
            T.h$a r6 = T.h.a.f1703g
            r7.addAction((T.h.a) r6)
            r7.setScrollable(r4)
            return
        L_0x0069:
            T.h$a r6 = T.h.a.f1703g
            r7.addAction((T.h.a) r6)
            r7.setScrollable(r4)
            return
        L_0x0072:
            int r3 = r3 + 1
            goto L_0x0028
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.b.onInitializeAccessibilityNodeInfo(android.view.View, T.h):void");
    }
}
