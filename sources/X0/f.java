package X0;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.d;

public abstract class f extends h {

    /* renamed from: c  reason: collision with root package name */
    public e f1853c;

    /* renamed from: d  reason: collision with root package name */
    public OverScroller f1854d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1855e;

    /* renamed from: f  reason: collision with root package name */
    public int f1856f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f1857g;
    public int h = -1;

    /* renamed from: i  reason: collision with root package name */
    public VelocityTracker f1858i;

    public f() {
    }

    public final boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z2;
        int findPointerIndex;
        if (this.h < 0) {
            this.h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f1855e) {
            int i2 = this.f1856f;
            if (!(i2 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i2)) == -1)) {
                int y2 = (int) motionEvent.getY(findPointerIndex);
                if (Math.abs(y2 - this.f1857g) > this.h) {
                    this.f1857g = y2;
                    return true;
                }
            }
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f1856f = -1;
            int x2 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            if (!o(view) || !coordinatorLayout.i(view, x2, y3)) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.f1855e = z2;
            if (z2) {
                this.f1857g = y3;
                this.f1856f = motionEvent.getPointerId(0);
                if (this.f1858i == null) {
                    this.f1858i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f1854d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f1854d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f1858i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d8 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout r19, android.view.View r20, android.view.MotionEvent r21) {
        /*
            r18 = this;
            r0 = r18
            r2 = r20
            r6 = r21
            int r1 = r6.getActionMasked()
            r3 = 0
            r4 = -1
            r7 = 1
            r8 = 0
            if (r1 == r7) goto L_0x005b
            r5 = 2
            if (r1 == r5) goto L_0x0034
            r2 = 3
            if (r1 == r2) goto L_0x00bf
            r2 = 6
            if (r1 == r2) goto L_0x001a
            goto L_0x0058
        L_0x001a:
            int r1 = r6.getActionIndex()
            if (r1 != 0) goto L_0x0022
            r1 = 1
            goto L_0x0023
        L_0x0022:
            r1 = 0
        L_0x0023:
            int r2 = r6.getPointerId(r1)
            r0.f1856f = r2
            float r1 = r6.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r0.f1857g = r1
            goto L_0x0058
        L_0x0034:
            int r1 = r0.f1856f
            int r1 = r6.findPointerIndex(r1)
            if (r1 != r4) goto L_0x003e
            goto L_0x00db
        L_0x003e:
            float r1 = r6.getY(r1)
            int r1 = (int) r1
            int r3 = r0.f1857g
            int r3 = r3 - r1
            r0.f1857g = r1
            int r4 = r0.p(r2)
            int r1 = r0.m()
            int r3 = r1 - r3
            r5 = 0
            r1 = r19
            r0.s(r1, r2, r3, r4, r5)
        L_0x0058:
            r1 = 0
            goto L_0x00cd
        L_0x005b:
            android.view.VelocityTracker r1 = r0.f1858i
            if (r1 == 0) goto L_0x00bf
            r1.addMovement(r6)
            android.view.VelocityTracker r1 = r0.f1858i
            r5 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r5)
            android.view.VelocityTracker r1 = r0.f1858i
            int r5 = r0.f1856f
            float r1 = r1.getYVelocity(r5)
            int r5 = r0.q(r2)
            int r5 = -r5
            X0.e r9 = r0.f1853c
            if (r9 == 0) goto L_0x007f
            r2.removeCallbacks(r9)
            r0.f1853c = r3
        L_0x007f:
            android.widget.OverScroller r9 = r0.f1854d
            if (r9 != 0) goto L_0x008e
            android.widget.OverScroller r9 = new android.widget.OverScroller
            android.content.Context r10 = r2.getContext()
            r9.<init>(r10)
            r0.f1854d = r9
        L_0x008e:
            android.widget.OverScroller r9 = r0.f1854d
            int r11 = r0.l()
            int r13 = java.lang.Math.round(r1)
            r15 = 0
            r17 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = r5
            r9.fling(r10, r11, r12, r13, r14, r15, r16, r17)
            android.widget.OverScroller r1 = r0.f1854d
            boolean r1 = r1.computeScrollOffset()
            if (r1 == 0) goto L_0x00b8
            X0.e r1 = new X0.e
            r5 = r19
            r1.<init>(r0, r5, r2)
            r0.f1853c = r1
            S.C0167x0.postOnAnimation(r2, r1)
            goto L_0x00bd
        L_0x00b8:
            r5 = r19
            r18.r(r19, r20)
        L_0x00bd:
            r1 = 1
            goto L_0x00c0
        L_0x00bf:
            r1 = 0
        L_0x00c0:
            r0.f1855e = r8
            r0.f1856f = r4
            android.view.VelocityTracker r2 = r0.f1858i
            if (r2 == 0) goto L_0x00cd
            r2.recycle()
            r0.f1858i = r3
        L_0x00cd:
            android.view.VelocityTracker r2 = r0.f1858i
            if (r2 == 0) goto L_0x00d4
            r2.addMovement(r6)
        L_0x00d4:
            boolean r2 = r0.f1855e
            if (r2 != 0) goto L_0x00dc
            if (r1 == 0) goto L_0x00db
            goto L_0x00dc
        L_0x00db:
            return r8
        L_0x00dc:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.f.k(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public boolean o(View view) {
        return false;
    }

    public int p(View view) {
        return -view.getHeight();
    }

    public int q(View view) {
        return view.getHeight();
    }

    public int s(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
        int k2;
        int l2 = l();
        if (i3 == 0 || l2 < i3 || l2 > i4 || l2 == (k2 = d.k(i2, i3, i4))) {
            return 0;
        }
        i iVar = this.f1863a;
        if (iVar == null) {
            this.f1864b = k2;
        } else if (iVar.f1869e && iVar.f1868d != k2) {
            iVar.f1868d = k2;
            iVar.a();
        }
        return l2 - k2;
    }

    public final void t(CoordinatorLayout coordinatorLayout, View view, int i2) {
        s(coordinatorLayout, view, i2, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void r(CoordinatorLayout coordinatorLayout, View view) {
    }
}
