package Y;

import S.C0123b;
import T.h;
import T.q;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

public final class o extends C0123b {
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0042, code lost:
        if (r6 != 16908346) goto L_0x0097;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(android.view.View r5, int r6, android.os.Bundle r7) {
        /*
            r4 = this;
            boolean r7 = super.d(r5, r6, r7)
            r0 = 1
            if (r7 == 0) goto L_0x0008
            return r0
        L_0x0008:
            androidx.core.widget.NestedScrollView r5 = (androidx.core.widget.NestedScrollView) r5
            boolean r7 = r5.isEnabled()
            r1 = 0
            if (r7 != 0) goto L_0x0013
            goto L_0x0097
        L_0x0013:
            int r7 = r5.getHeight()
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Matrix r3 = r5.getMatrix()
            boolean r3 = r3.isIdentity()
            if (r3 == 0) goto L_0x0030
            boolean r3 = r5.getGlobalVisibleRect(r2)
            if (r3 == 0) goto L_0x0030
            int r7 = r2.height()
        L_0x0030:
            r2 = 4096(0x1000, float:5.74E-42)
            r3 = 250(0xfa, float:3.5E-43)
            if (r6 == r2) goto L_0x006c
            r2 = 8192(0x2000, float:1.14794E-41)
            if (r6 == r2) goto L_0x0045
            r2 = 16908344(0x1020038, float:2.3877386E-38)
            if (r6 == r2) goto L_0x0045
            r2 = 16908346(0x102003a, float:2.3877392E-38)
            if (r6 == r2) goto L_0x006c
            goto L_0x0097
        L_0x0045:
            int r6 = r5.getPaddingBottom()
            int r7 = r7 - r6
            int r6 = r5.getPaddingTop()
            int r7 = r7 - r6
            int r6 = r5.getScrollY()
            int r6 = r6 - r7
            int r6 = java.lang.Math.max(r6, r1)
            int r7 = r5.getScrollY()
            if (r6 == r7) goto L_0x0097
            int r7 = r5.getScrollX()
            int r1 = r1 - r7
            int r7 = r5.getScrollY()
            int r6 = r6 - r7
            r5.p(r1, r6, r3, r0)
            return r0
        L_0x006c:
            int r6 = r5.getPaddingBottom()
            int r7 = r7 - r6
            int r6 = r5.getPaddingTop()
            int r7 = r7 - r6
            int r6 = r5.getScrollY()
            int r6 = r6 + r7
            int r7 = r5.getScrollRange()
            int r6 = java.lang.Math.min(r6, r7)
            int r7 = r5.getScrollY()
            if (r6 == r7) goto L_0x0097
            int r7 = r5.getScrollX()
            int r1 = r1 - r7
            int r7 = r5.getScrollY()
            int r6 = r6 - r7
            r5.p(r1, r6, r3, r0)
            return r0
        L_0x0097:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.o.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        boolean z2;
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        accessibilityEvent.setClassName(ScrollView.class.getName());
        if (nestedScrollView.getScrollRange() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        accessibilityEvent.setScrollable(z2);
        accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
        accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
        q.setMaxScrollX(accessibilityEvent, nestedScrollView.getScrollX());
        q.setMaxScrollY(accessibilityEvent, nestedScrollView.getScrollRange());
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        int scrollRange;
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        hVar.setClassName(ScrollView.class.getName());
        if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
            hVar.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                hVar.addAction(h.a.f1703g);
                hVar.addAction(h.a.f1706k);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                hVar.addAction(h.a.f1702f);
                hVar.addAction(h.a.f1707l);
            }
        }
    }
}
