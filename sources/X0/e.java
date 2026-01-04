package X0;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final CoordinatorLayout f1850a;

    /* renamed from: b  reason: collision with root package name */
    public final View f1851b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f1852c;

    public e(f fVar, CoordinatorLayout coordinatorLayout, View view) {
        this.f1852c = fVar;
        this.f1850a = coordinatorLayout;
        this.f1851b = view;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r4.f1852c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r4 = this;
            android.view.View r0 = r4.f1851b
            if (r0 == 0) goto L_0x0022
            X0.f r1 = r4.f1852c
            android.widget.OverScroller r2 = r1.f1854d
            if (r2 == 0) goto L_0x0022
            boolean r2 = r2.computeScrollOffset()
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = r4.f1850a
            if (r2 == 0) goto L_0x001f
            android.widget.OverScroller r2 = r1.f1854d
            int r2 = r2.getCurrY()
            r1.t(r3, r0, r2)
            S.C0167x0.postOnAnimation(r0, r4)
            return
        L_0x001f:
            r1.r(r3, r0)
        L_0x0022:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.e.run():void");
    }
}
