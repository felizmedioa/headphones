package q0;

import J.b;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import java.util.HashMap;

public abstract class j0 extends C0640D {

    /* renamed from: E  reason: collision with root package name */
    public static final String[] f6655E = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: D  reason: collision with root package name */
    public int f6656D = 3;

    public j0() {
    }

    public static void D(S s2) {
        int visibility = s2.f6602b.getVisibility();
        HashMap hashMap = s2.f6601a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = s2.f6602b;
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [q0.i0, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q0.i0 E(q0.S r8, q0.S r9) {
        /*
            q0.i0 r0 = new q0.i0
            r0.<init>()
            r1 = 0
            r0.f6642a = r1
            r0.f6643b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L_0x002f
            java.util.HashMap r6 = r8.f6601a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L_0x002f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f6644c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f6646e = r6
            goto L_0x0033
        L_0x002f:
            r0.f6644c = r3
            r0.f6646e = r2
        L_0x0033:
            if (r9 == 0) goto L_0x0052
            java.util.HashMap r6 = r9.f6601a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L_0x0052
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f6645d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f6647f = r2
            goto L_0x0056
        L_0x0052:
            r0.f6645d = r3
            r0.f6647f = r2
        L_0x0056:
            r2 = 1
            if (r8 == 0) goto L_0x008a
            if (r9 == 0) goto L_0x008a
            int r8 = r0.f6644c
            int r9 = r0.f6645d
            if (r8 != r9) goto L_0x0068
            android.view.ViewGroup r3 = r0.f6646e
            android.view.ViewGroup r4 = r0.f6647f
            if (r3 != r4) goto L_0x0068
            goto L_0x009f
        L_0x0068:
            if (r8 == r9) goto L_0x0078
            if (r8 != 0) goto L_0x0071
            r0.f6643b = r1
            r0.f6642a = r2
            return r0
        L_0x0071:
            if (r9 != 0) goto L_0x009f
            r0.f6643b = r2
            r0.f6642a = r2
            return r0
        L_0x0078:
            android.view.ViewGroup r8 = r0.f6647f
            if (r8 != 0) goto L_0x0081
            r0.f6643b = r1
            r0.f6642a = r2
            return r0
        L_0x0081:
            android.view.ViewGroup r8 = r0.f6646e
            if (r8 != 0) goto L_0x009f
            r0.f6643b = r2
            r0.f6642a = r2
            return r0
        L_0x008a:
            if (r8 != 0) goto L_0x0095
            int r8 = r0.f6645d
            if (r8 != 0) goto L_0x0095
            r0.f6643b = r2
            r0.f6642a = r2
            return r0
        L_0x0095:
            if (r9 != 0) goto L_0x009f
            int r8 = r0.f6644c
            if (r8 != 0) goto L_0x009f
            r0.f6643b = r1
            r0.f6642a = r2
        L_0x009f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.j0.E(q0.S, q0.S):q0.i0");
    }

    public Animator F(View view, S s2) {
        return null;
    }

    public Animator G(View view, S s2, S s3) {
        return null;
    }

    public void captureEndValues(S s2) {
        D(s2);
    }

    public void captureStartValues(S s2) {
        D(s2);
    }

    /* JADX WARNING: type inference failed for: r19v3, types: [android.view.ViewParent] */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0043, code lost:
        if (E(n(r3, false), r(r3, false)).f6642a != false) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0215, code lost:
        if (r0.f6567n != false) goto L_0x0217;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator j(android.view.ViewGroup r24, q0.S r25, q0.S r26) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            q0.i0 r4 = E(r25, r26)
            boolean r5 = r4.f6642a
            if (r5 == 0) goto L_0x0019
            android.view.ViewGroup r5 = r4.f6646e
            if (r5 != 0) goto L_0x001d
            android.view.ViewGroup r5 = r4.f6647f
            if (r5 == 0) goto L_0x0019
            goto L_0x001d
        L_0x0019:
            r16 = 0
            goto L_0x02b1
        L_0x001d:
            boolean r5 = r4.f6643b
            r7 = 0
            r8 = 1
            if (r5 == 0) goto L_0x004b
            int r1 = r0.f6656D
            r1 = r1 & r8
            if (r1 != r8) goto L_0x0019
            if (r3 != 0) goto L_0x002b
            goto L_0x0019
        L_0x002b:
            android.view.View r1 = r3.f6602b
            if (r2 != 0) goto L_0x0046
            android.view.ViewParent r3 = r1.getParent()
            android.view.View r3 = (android.view.View) r3
            q0.S r4 = r0.n(r3, r7)
            q0.S r3 = r0.r(r3, r7)
            q0.i0 r3 = E(r4, r3)
            boolean r3 = r3.f6642a
            if (r3 == 0) goto L_0x0046
            goto L_0x0019
        L_0x0046:
            android.animation.Animator r1 = r0.F(r1, r2)
            return r1
        L_0x004b:
            int r4 = r4.f6645d
            int r5 = r0.f6656D
            r9 = 2
            r5 = r5 & r9
            if (r5 == r9) goto L_0x0054
            goto L_0x0019
        L_0x0054:
            if (r2 != 0) goto L_0x0057
            goto L_0x0019
        L_0x0057:
            if (r3 == 0) goto L_0x005c
            android.view.View r5 = r3.f6602b
            goto L_0x005d
        L_0x005c:
            r5 = 0
        L_0x005d:
            android.view.View r10 = r2.f6602b
            r11 = 2131231124(0x7f080194, float:1.807832E38)
            java.lang.Object r12 = r10.getTag(r11)
            android.view.View r12 = (android.view.View) r12
            if (r12 == 0) goto L_0x0075
            r22 = r4
            r6 = 0
            r16 = 0
            r17 = 1
            r18 = 0
            goto L_0x0225
        L_0x0075:
            if (r5 == 0) goto L_0x008c
            android.view.ViewParent r12 = r5.getParent()
            if (r12 != 0) goto L_0x007e
            goto L_0x008c
        L_0x007e:
            r12 = 4
            if (r4 != r12) goto L_0x0082
            goto L_0x0084
        L_0x0082:
            if (r10 != r5) goto L_0x0088
        L_0x0084:
            r12 = r5
            r5 = 0
        L_0x0086:
            r13 = 0
            goto L_0x0090
        L_0x0088:
            r5 = 0
            r12 = 0
            r13 = 1
            goto L_0x0090
        L_0x008c:
            if (r5 == 0) goto L_0x0088
            r12 = 0
            goto L_0x0086
        L_0x0090:
            if (r13 == 0) goto L_0x0219
            android.view.ViewParent r13 = r10.getParent()
            if (r13 != 0) goto L_0x00a4
            r22 = r4
            r21 = r12
            r16 = 0
            r17 = 1
            r18 = 0
            goto L_0x0217
        L_0x00a4:
            android.view.ViewParent r13 = r10.getParent()
            boolean r13 = r13 instanceof android.view.View
            if (r13 == 0) goto L_0x0219
            android.view.ViewParent r13 = r10.getParent()
            android.view.View r13 = (android.view.View) r13
            q0.S r14 = r0.r(r13, r8)
            q0.S r15 = r0.n(r13, r8)
            q0.i0 r14 = E(r14, r15)
            boolean r14 = r14.f6642a
            if (r14 != 0) goto L_0x01f6
            boolean r5 = q0.Q.f6600a
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            int r14 = r13.getScrollX()
            int r14 = -r14
            float r14 = (float) r14
            int r13 = r13.getScrollY()
            int r13 = -r13
            float r13 = (float) r13
            r5.setTranslate(r14, r13)
            q0.a0 r13 = q0.W.f6604a
            r13.transformMatrixToGlobal(r10, r5)
            r13.transformMatrixToLocal(r1, r5)
            android.graphics.RectF r13 = new android.graphics.RectF
            int r14 = r10.getWidth()
            float r14 = (float) r14
            int r15 = r10.getHeight()
            float r15 = (float) r15
            r16 = 0
            r6 = 0
            r13.<init>(r6, r6, r14, r15)
            r5.mapRect(r13)
            float r6 = r13.left
            int r6 = java.lang.Math.round(r6)
            float r14 = r13.top
            int r14 = java.lang.Math.round(r14)
            float r15 = r13.right
            int r15 = java.lang.Math.round(r15)
            r17 = 1
            float r8 = r13.bottom
            int r8 = java.lang.Math.round(r8)
            r18 = 0
            android.widget.ImageView r7 = new android.widget.ImageView
            android.content.Context r11 = r10.getContext()
            r7.<init>(r11)
            android.widget.ImageView$ScaleType r11 = android.widget.ImageView.ScaleType.CENTER_CROP
            r7.setScaleType(r11)
            boolean r11 = r10.isAttachedToWindow()
            if (r1 == 0) goto L_0x012e
            boolean r19 = r1.isAttachedToWindow()
            if (r19 == 0) goto L_0x012e
            r19 = 1
            goto L_0x0130
        L_0x012e:
            r19 = 0
        L_0x0130:
            if (r11 != 0) goto L_0x0159
            if (r19 != 0) goto L_0x013c
            r22 = r4
            r21 = r12
            r2 = r16
            goto L_0x01d8
        L_0x013c:
            android.view.ViewParent r19 = r10.getParent()
            r9 = r19
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            int r19 = r9.indexOfChild(r10)
            r20 = r9
            android.view.ViewGroupOverlay r9 = r1.getOverlay()
            r9.add(r10)
            r9 = r19
            r19 = r11
            r11 = r9
            r9 = r20
            goto L_0x015e
        L_0x0159:
            r19 = r11
            r9 = r16
            r11 = 0
        L_0x015e:
            float r20 = r13.width()
            r21 = r12
            int r12 = java.lang.Math.round(r20)
            float r20 = r13.height()
            r22 = r4
            int r4 = java.lang.Math.round(r20)
            if (r12 <= 0) goto L_0x01ca
            if (r4 <= 0) goto L_0x01ca
            int r3 = r12 * r4
            float r3 = (float) r3
            r20 = 1233125376(0x49800000, float:1048576.0)
            float r3 = r20 / r3
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r2, r3)
            float r3 = (float) r12
            float r3 = r3 * r2
            int r3 = java.lang.Math.round(r3)
            float r4 = (float) r4
            float r4 = r4 * r2
            int r4 = java.lang.Math.round(r4)
            float r12 = r13.left
            float r12 = -r12
            float r13 = r13.top
            float r13 = -r13
            r5.postTranslate(r12, r13)
            r5.postScale(r2, r2)
            boolean r2 = q0.Q.f6600a
            if (r2 == 0) goto L_0x01b8
            android.graphics.Picture r2 = new android.graphics.Picture
            r2.<init>()
            android.graphics.Canvas r3 = r2.beginRecording(r3, r4)
            r3.concat(r5)
            r10.draw(r3)
            r2.endRecording()
            android.graphics.Bitmap r2 = q0.P.a(r2)
            goto L_0x01cc
        L_0x01b8:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r3, r4, r2)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r2)
            r3.concat(r5)
            r10.draw(r3)
            goto L_0x01cc
        L_0x01ca:
            r2 = r16
        L_0x01cc:
            if (r19 != 0) goto L_0x01d8
            android.view.ViewGroupOverlay r3 = r1.getOverlay()
            r3.remove(r10)
            r9.addView(r10, r11)
        L_0x01d8:
            if (r2 == 0) goto L_0x01dd
            r7.setImageBitmap(r2)
        L_0x01dd:
            int r2 = r15 - r6
            r3 = 1073741824(0x40000000, float:2.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r3)
            int r4 = r8 - r14
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r3)
            r7.measure(r2, r3)
            r7.layout(r6, r14, r15, r8)
            r12 = r7
        L_0x01f2:
            r6 = r21
            r8 = 0
            goto L_0x0225
        L_0x01f6:
            r22 = r4
            r21 = r12
            r16 = 0
            r17 = 1
            r18 = 0
            int r2 = r13.getId()
            android.view.ViewParent r3 = r13.getParent()
            if (r3 != 0) goto L_0x0223
            r3 = -1
            if (r2 == r3) goto L_0x0223
            android.view.View r2 = r1.findViewById(r2)
            if (r2 == 0) goto L_0x0223
            boolean r2 = r0.f6567n
            if (r2 == 0) goto L_0x0223
        L_0x0217:
            r12 = r10
            goto L_0x01f2
        L_0x0219:
            r22 = r4
            r21 = r12
            r16 = 0
            r17 = 1
            r18 = 0
        L_0x0223:
            r12 = r5
            goto L_0x01f2
        L_0x0225:
            if (r12 == 0) goto L_0x0287
            r2 = r25
            if (r8 != 0) goto L_0x025c
            java.util.HashMap r3 = r2.f6601a
            java.lang.String r4 = "android:visibility:screenLocation"
            java.lang.Object r3 = r3.get(r4)
            int[] r3 = (int[]) r3
            r4 = r3[r18]
            r3 = r3[r17]
            r5 = 2
            int[] r5 = new int[r5]
            r1.getLocationOnScreen(r5)
            r6 = r5[r18]
            int r4 = r4 - r6
            int r6 = r12.getLeft()
            int r4 = r4 - r6
            r12.offsetLeftAndRight(r4)
            r4 = r5[r17]
            int r3 = r3 - r4
            int r4 = r12.getTop()
            int r3 = r3 - r4
            r12.offsetTopAndBottom(r3)
            android.view.ViewGroupOverlay r3 = r1.getOverlay()
            r3.add(r12)
        L_0x025c:
            r3 = r26
            android.animation.Animator r2 = r0.G(r12, r2, r3)
            if (r8 != 0) goto L_0x0286
            if (r2 != 0) goto L_0x026e
            android.view.ViewGroupOverlay r1 = r1.getOverlay()
            r1.remove(r12)
            return r2
        L_0x026e:
            r3 = 2131231124(0x7f080194, float:1.807832E38)
            r10.setTag(r3, r12)
            q0.h0 r3 = new q0.h0
            r3.<init>(r0, r1, r12, r10)
            r2.addListener(r3)
            r2.addPauseListener(r3)
            q0.D r1 = r0.o()
            r1.a(r3)
        L_0x0286:
            return r2
        L_0x0287:
            r2 = r25
            r3 = r26
            if (r6 == 0) goto L_0x02b1
            int r1 = r6.getVisibility()
            r4 = 0
            q0.W.b(r6, r4)
            android.animation.Animator r2 = r0.G(r6, r2, r3)
            if (r2 == 0) goto L_0x02ad
            q0.g0 r1 = new q0.g0
            r3 = r22
            r1.<init>(r6, r3)
            r2.addListener(r1)
            q0.D r3 = r0.o()
            r3.a(r1)
            return r2
        L_0x02ad:
            q0.W.b(r6, r1)
            return r2
        L_0x02b1:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.j0.j(android.view.ViewGroup, q0.S, q0.S):android.animation.Animator");
    }

    public final String[] q() {
        return f6655E;
    }

    public final boolean s(S s2, S s3) {
        if (s2 == null && s3 == null) {
            return false;
        }
        if (s2 != null && s3 != null && s3.f6601a.containsKey("android:visibility:visibility") != s2.f6601a.containsKey("android:visibility:visibility")) {
            return false;
        }
        i0 E2 = E(s2, s3);
        if (!E2.f6642a) {
            return false;
        }
        if (E2.f6644c == 0 || E2.f6645d == 0) {
            return true;
        }
        return false;
    }

    public void setMode(int i2) {
        if ((i2 & -4) == 0) {
            this.f6656D = i2;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public j0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0673y.f6686c);
        int b3 = b.b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (b3 != 0) {
            setMode(b3);
        }
    }
}
