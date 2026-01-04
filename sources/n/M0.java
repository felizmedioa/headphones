package n;

import android.view.View;
import android.view.ViewConfiguration;
import m.D;

public abstract class M0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final float f5991a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5992b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5993c;

    /* renamed from: d  reason: collision with root package name */
    public final View f5994d;

    /* renamed from: e  reason: collision with root package name */
    public K0 f5995e;

    /* renamed from: f  reason: collision with root package name */
    public L0 f5996f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5997g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public final int[] f5998i = new int[2];

    public M0(View view) {
        this.f5994d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f5991a = (float) ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f5992b = tapTimeout;
        this.f5993c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        L0 l02 = this.f5996f;
        View view = this.f5994d;
        if (l02 != null) {
            view.removeCallbacks(l02);
        }
        K0 k02 = this.f5995e;
        if (k02 != null) {
            view.removeCallbacks(k02);
        }
    }

    public abstract D b();

    public boolean c() {
        D b3 = b();
        if (b3 == null || b3.a()) {
            return true;
        }
        b3.show();
        return true;
    }

    public boolean d() {
        D b3 = b();
        if (b3 == null || !b3.a()) {
            return true;
        }
        b3.dismiss();
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0059, code lost:
        if (r14 != false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007b, code lost:
        if (r4 != 3) goto L_0x00fb;
     */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            r12 = this;
            boolean r13 = r12.f5997g
            r0 = 3
            android.view.View r1 = r12.f5994d
            r2 = 1
            r3 = 0
            if (r13 == 0) goto L_0x0068
            m.D r4 = r12.b()
            if (r4 == 0) goto L_0x005c
            boolean r5 = r4.a()
            if (r5 != 0) goto L_0x0016
            goto L_0x005c
        L_0x0016:
            n.G0 r4 = r4.f()
            if (r4 == 0) goto L_0x005c
            boolean r5 = r4.isShown()
            if (r5 != 0) goto L_0x0023
            goto L_0x005c
        L_0x0023:
            android.view.MotionEvent r5 = android.view.MotionEvent.obtainNoHistory(r14)
            int[] r6 = r12.f5998i
            r1.getLocationOnScreen(r6)
            r1 = r6[r3]
            float r1 = (float) r1
            r7 = r6[r2]
            float r7 = (float) r7
            r5.offsetLocation(r1, r7)
            r4.getLocationOnScreen(r6)
            r1 = r6[r3]
            int r1 = -r1
            float r1 = (float) r1
            r6 = r6[r2]
            int r6 = -r6
            float r6 = (float) r6
            r5.offsetLocation(r1, r6)
            int r1 = r12.h
            boolean r1 = r4.b(r5, r1)
            r5.recycle()
            int r14 = r14.getActionMasked()
            if (r14 == r2) goto L_0x0056
            if (r14 == r0) goto L_0x0056
            r14 = 1
            goto L_0x0057
        L_0x0056:
            r14 = 0
        L_0x0057:
            if (r1 == 0) goto L_0x005c
            if (r14 == 0) goto L_0x005c
            goto L_0x0062
        L_0x005c:
            boolean r14 = r12.d()
            if (r14 != 0) goto L_0x0065
        L_0x0062:
            r14 = 1
            goto L_0x0111
        L_0x0065:
            r14 = 0
            goto L_0x0111
        L_0x0068:
            boolean r4 = r1.isEnabled()
            if (r4 != 0) goto L_0x0070
            goto L_0x00fb
        L_0x0070:
            int r4 = r14.getActionMasked()
            if (r4 == 0) goto L_0x00cf
            if (r4 == r2) goto L_0x00cb
            r5 = 2
            if (r4 == r5) goto L_0x007f
            if (r4 == r0) goto L_0x00cb
            goto L_0x00fb
        L_0x007f:
            int r0 = r12.h
            int r0 = r14.findPointerIndex(r0)
            if (r0 < 0) goto L_0x00fb
            float r4 = r14.getX(r0)
            float r14 = r14.getY(r0)
            float r0 = r12.f5991a
            float r5 = -r0
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 < 0) goto L_0x00b9
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x00b9
            int r5 = r1.getRight()
            int r6 = r1.getLeft()
            int r5 = r5 - r6
            float r5 = (float) r5
            float r5 = r5 + r0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x00b9
            int r4 = r1.getBottom()
            int r5 = r1.getTop()
            int r4 = r4 - r5
            float r4 = (float) r4
            float r4 = r4 + r0
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 >= 0) goto L_0x00b9
            goto L_0x00fb
        L_0x00b9:
            r12.a()
            android.view.ViewParent r14 = r1.getParent()
            r14.requestDisallowInterceptTouchEvent(r2)
            boolean r14 = r12.c()
            if (r14 == 0) goto L_0x00fb
            r14 = 1
            goto L_0x00fc
        L_0x00cb:
            r12.a()
            goto L_0x00fb
        L_0x00cf:
            int r14 = r14.getPointerId(r3)
            r12.h = r14
            n.K0 r14 = r12.f5995e
            if (r14 != 0) goto L_0x00e0
            n.K0 r14 = new n.K0
            r14.<init>(r12)
            r12.f5995e = r14
        L_0x00e0:
            n.K0 r14 = r12.f5995e
            int r0 = r12.f5992b
            long r4 = (long) r0
            r1.postDelayed(r14, r4)
            n.L0 r14 = r12.f5996f
            if (r14 != 0) goto L_0x00f3
            n.L0 r14 = new n.L0
            r14.<init>(r12)
            r12.f5996f = r14
        L_0x00f3:
            n.L0 r14 = r12.f5996f
            int r0 = r12.f5993c
            long r4 = (long) r0
            r1.postDelayed(r14, r4)
        L_0x00fb:
            r14 = 0
        L_0x00fc:
            if (r14 == 0) goto L_0x0111
            long r4 = android.os.SystemClock.uptimeMillis()
            r8 = 3
            r9 = 0
            r10 = 0
            r11 = 0
            r6 = r4
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
            r1.onTouchEvent(r0)
            r0.recycle()
        L_0x0111:
            r12.f5997g = r14
            if (r14 != 0) goto L_0x0119
            if (r13 == 0) goto L_0x0118
            goto L_0x0119
        L_0x0118:
            return r3
        L_0x0119:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n.M0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void onViewDetachedFromWindow(View view) {
        this.f5997g = false;
        this.h = -1;
        K0 k02 = this.f5995e;
        if (k02 != null) {
            this.f5994d.removeCallbacks(k02);
        }
    }

    public void onViewAttachedToWindow(View view) {
    }
}
