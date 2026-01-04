package com.google.android.material.transformation;

import B0.g;
import W0.a;
import W0.h;
import W0.i;
import W0.j;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c  reason: collision with root package name */
    public final Rect f4932c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final RectF f4933d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    public final RectF f4934e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public final int[] f4935f = new int[2];

    /* renamed from: g  reason: collision with root package name */
    public float f4936g;
    public float h;

    public FabTransformationBehavior() {
    }

    public static Pair n(float f2, float f3, boolean z2, g gVar) {
        i iVar;
        i iVar2;
        int i2;
        if (f2 == 0.0f || f3 == 0.0f) {
            iVar2 = ((h) gVar.f262b).f("translationXLinear");
            iVar = ((h) gVar.f262b).f("translationYLinear");
        } else if ((!z2 || f3 >= 0.0f) && (z2 || i2 <= 0)) {
            iVar2 = ((h) gVar.f262b).f("translationXCurveDownwards");
            iVar = ((h) gVar.f262b).f("translationYCurveDownwards");
        } else {
            iVar2 = ((h) gVar.f262b).f("translationXCurveUpwards");
            iVar = ((h) gVar.f262b).f("translationYCurveUpwards");
        }
        return new Pair(iVar2, iVar);
    }

    public static float q(g gVar, i iVar, float f2) {
        long j2 = iVar.f1817a;
        i f3 = ((h) gVar.f262b).f("expansion");
        return a.a(f2, 0.0f, iVar.a().getInterpolation(((float) (((f3.f1817a + f3.f1818b) + 17) - j2)) / ((float) iVar.f1818b)));
    }

    public final boolean b(View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        } else if (!(view2 instanceof FloatingActionButton)) {
            return false;
        } else {
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            if (expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId()) {
                return true;
            }
            return false;
        }
    }

    /* JADX WARNING: type inference failed for: r0v15, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0327  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x03b5 A[LOOP:1: B:98:0x03b3->B:99:0x03b5, LOOP_END] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.AnimatorSet m(android.view.View r25, android.view.View r26, boolean r27, boolean r28) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = 0
            r5 = 1
            android.content.Context r6 = r2.getContext()
            B0.g r6 = r0.s(r6, r3)
            if (r3 == 0) goto L_0x0020
            float r7 = r1.getTranslationX()
            r0.f4936g = r7
            float r7 = r1.getTranslationY()
            r0.h = r7
        L_0x0020:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.reflect.Method r9 = S.C0167x0.f1675a
            float r9 = S.C0144l0.i(r2)
            float r10 = S.C0144l0.i(r1)
            float r9 = r9 - r10
            r10 = 0
            if (r3 == 0) goto L_0x0049
            if (r28 != 0) goto L_0x003e
            float r9 = -r9
            r2.setTranslationZ(r9)
        L_0x003e:
            android.util.Property r9 = android.view.View.TRANSLATION_Z
            float[] r11 = new float[r5]
            r11[r4] = r10
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r2, r9, r11)
            goto L_0x0054
        L_0x0049:
            android.util.Property r11 = android.view.View.TRANSLATION_Z
            float r9 = -r9
            float[] r12 = new float[r5]
            r12[r4] = r9
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r2, r11, r12)
        L_0x0054:
            java.lang.Object r11 = r6.f262b
            W0.h r11 = (W0.h) r11
            java.lang.String r12 = "elevation"
            W0.i r11 = r11.f(r12)
            r11.apply(r9)
            r7.add(r9)
            android.graphics.RectF r9 = r0.f4933d
            java.lang.Object r11 = r6.f263c
            W0.j r11 = (W0.j) r11
            float r11 = r0.o(r1, r2, r11)
            java.lang.Object r12 = r6.f263c
            W0.j r12 = (W0.j) r12
            float r12 = r0.p(r1, r2, r12)
            android.util.Pair r13 = n(r11, r12, r3, r6)
            java.lang.Object r14 = r13.first
            W0.i r14 = (W0.i) r14
            java.lang.Object r13 = r13.second
            W0.i r13 = (W0.i) r13
            android.graphics.RectF r15 = r0.f4934e
            r16 = 0
            android.graphics.Rect r4 = r0.f4932c
            if (r3 == 0) goto L_0x00ce
            r17 = 0
            if (r28 != 0) goto L_0x0096
            float r10 = -r11
            r2.setTranslationX(r10)
            float r10 = -r12
            r2.setTranslationY(r10)
        L_0x0096:
            android.util.Property r10 = android.view.View.TRANSLATION_X
            r18 = r8
            float[] r8 = new float[r5]
            r8[r16] = r17
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r10, r8)
            android.util.Property r10 = android.view.View.TRANSLATION_Y
            r19 = r8
            float[] r8 = new float[r5]
            r8[r16] = r17
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r10, r8)
            float r10 = -r11
            float r11 = -r12
            float r10 = q(r6, r14, r10)
            float r11 = q(r6, r13, r11)
            r2.getWindowVisibleDisplayFrame(r4)
            r9.set(r4)
            r0.r(r2, r15)
            r15.offset(r10, r11)
            r15.intersect(r9)
            r9.set(r15)
            r10 = r8
            r8 = r19
            goto L_0x00e8
        L_0x00ce:
            r18 = r8
            r17 = 0
            android.util.Property r8 = android.view.View.TRANSLATION_X
            float r10 = -r11
            float[] r11 = new float[r5]
            r11[r16] = r10
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r8, r11)
            android.util.Property r10 = android.view.View.TRANSLATION_Y
            float r11 = -r12
            float[] r12 = new float[r5]
            r12[r16] = r11
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofFloat(r2, r10, r12)
        L_0x00e8:
            r14.apply(r8)
            r13.apply(r10)
            r7.add(r8)
            r7.add(r10)
            float r8 = r9.width()
            float r10 = r9.height()
            java.lang.Object r11 = r6.f263c
            W0.j r11 = (W0.j) r11
            float r11 = r0.o(r1, r2, r11)
            java.lang.Object r12 = r6.f263c
            W0.j r12 = (W0.j) r12
            float r12 = r0.p(r1, r2, r12)
            android.util.Pair r13 = n(r11, r12, r3, r6)
            java.lang.Object r14 = r13.first
            W0.i r14 = (W0.i) r14
            java.lang.Object r13 = r13.second
            W0.i r13 = (W0.i) r13
            android.util.Property r5 = android.view.View.TRANSLATION_X
            if (r3 == 0) goto L_0x0122
        L_0x011c:
            r19 = r11
            r20 = r12
            r11 = 1
            goto L_0x0125
        L_0x0122:
            float r11 = r0.f4936g
            goto L_0x011c
        L_0x0125:
            float[] r12 = new float[r11]
            r12[r16] = r19
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r1, r5, r12)
            android.util.Property r12 = android.view.View.TRANSLATION_Y
            if (r3 == 0) goto L_0x0132
            goto L_0x0136
        L_0x0132:
            float r3 = r0.h
            r20 = r3
        L_0x0136:
            float[] r3 = new float[r11]
            r3[r16] = r20
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r1, r12, r3)
            r14.apply(r5)
            r13.apply(r3)
            r7.add(r5)
            r7.add(r3)
            boolean r3 = r2 instanceof g1.C0465i
            if (r3 == 0) goto L_0x0152
            boolean r5 = r1 instanceof android.widget.ImageView
            if (r5 != 0) goto L_0x0155
        L_0x0152:
            r5 = r18
            goto L_0x01a5
        L_0x0155:
            r5 = r2
            g1.i r5 = (g1.C0465i) r5
            r11 = r1
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            android.graphics.drawable.Drawable r11 = r11.getDrawable()
            if (r11 != 0) goto L_0x0162
            goto L_0x0152
        L_0x0162:
            r11.mutate()
            r12 = 255(0xff, float:3.57E-43)
            if (r27 == 0) goto L_0x0179
            if (r28 != 0) goto L_0x016e
            r11.setAlpha(r12)
        L_0x016e:
            W0.e r12 = W0.e.f1810a
            int[] r13 = new int[]{r16}
            android.animation.ObjectAnimator r12 = android.animation.ObjectAnimator.ofInt(r11, r12, r13)
            goto L_0x0183
        L_0x0179:
            W0.e r13 = W0.e.f1810a
            int[] r12 = new int[]{r12}
            android.animation.ObjectAnimator r12 = android.animation.ObjectAnimator.ofInt(r11, r13, r12)
        L_0x0183:
            D1.d r13 = new D1.d
            r13.<init>(r2)
            r12.addUpdateListener(r13)
            java.lang.Object r13 = r6.f262b
            W0.h r13 = (W0.h) r13
            java.lang.String r14 = "iconFade"
            W0.i r13 = r13.f(r14)
            r13.apply(r12)
            r7.add(r12)
            D1.e r12 = new D1.e
            r12.<init>(r5, r11)
            r5 = r18
            r5.add(r12)
        L_0x01a5:
            if (r3 != 0) goto L_0x01ab
            r18 = r3
            goto L_0x02d1
        L_0x01ab:
            r11 = r2
            g1.i r11 = (g1.C0465i) r11
            java.lang.Object r12 = r6.f263c
            W0.j r12 = (W0.j) r12
            r0.r(r1, r9)
            float r13 = r0.f4936g
            float r14 = r0.h
            r9.offset(r13, r14)
            r0.r(r2, r15)
            float r12 = r0.o(r1, r2, r12)
            float r12 = -r12
            r13 = 0
            r15.offset(r12, r13)
            float r12 = r9.centerX()
            float r13 = r15.left
            float r12 = r12 - r13
            java.lang.Object r13 = r6.f263c
            W0.j r13 = (W0.j) r13
            r0.r(r1, r9)
            float r14 = r0.f4936g
            r18 = r3
            float r3 = r0.h
            r9.offset(r14, r3)
            r0.r(r2, r15)
            float r3 = r0.p(r1, r2, r13)
            float r3 = -r3
            r13 = 0
            r15.offset(r13, r3)
            float r3 = r9.centerY()
            float r9 = r15.top
            float r3 = r3 - r9
            r9 = r1
            com.google.android.material.floatingactionbutton.FloatingActionButton r9 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r9
            boolean r13 = r9.isLaidOut()
            if (r13 == 0) goto L_0x020a
            int r13 = r9.getWidth()
            int r14 = r9.getHeight()
            r15 = 0
            r4.set(r15, r15, r13, r14)
            r9.f(r4)
        L_0x020a:
            int r4 = r4.width()
            float r4 = (float) r4
            r9 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r9
            java.lang.Object r9 = r6.f262b
            W0.h r9 = (W0.h) r9
            java.lang.String r13 = "expansion"
            W0.i r9 = r9.f(r13)
            if (r27 == 0) goto L_0x025c
            if (r28 != 0) goto L_0x0228
            g1.h r15 = new g1.h
            r15.<init>(r12, r3, r4)
            r11.setRevealInfo(r15)
        L_0x0228:
            if (r28 == 0) goto L_0x0230
            g1.h r4 = r11.getRevealInfo()
            float r4 = r4.f5476c
        L_0x0230:
            float r8 = com.bumptech.glide.d.p(r12, r3, r8, r10)
            android.animation.AnimatorSet r8 = com.bumptech.glide.d.n(r11, r12, r3, r8)
            D1.f r10 = new D1.f
            r10.<init>(r11)
            r8.addListener(r10)
            r20 = 0
            long r13 = r9.f1817a
            int r10 = (int) r12
            int r3 = (int) r3
            int r12 = (r13 > r20 ? 1 : (r13 == r20 ? 0 : -1))
            if (r12 <= 0) goto L_0x0259
            android.animation.Animator r3 = android.view.ViewAnimationUtils.createCircularReveal(r2, r10, r3, r4, r4)
            r0 = r20
            r3.setStartDelay(r0)
            r3.setDuration(r13)
            r7.add(r3)
        L_0x0259:
            r20 = r11
            goto L_0x02c1
        L_0x025c:
            g1.h r0 = r11.getRevealInfo()
            float r0 = r0.f5476c
            android.animation.AnimatorSet r8 = com.bumptech.glide.d.n(r11, r12, r3, r4)
            long r13 = r9.f1817a
            int r1 = (int) r12
            int r3 = (int) r3
            r12 = r11
            r10 = 0
            int r15 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r15 <= 0) goto L_0x027e
            android.animation.Animator r0 = android.view.ViewAnimationUtils.createCircularReveal(r2, r1, r3, r0, r0)
            r0.setStartDelay(r10)
            r0.setDuration(r13)
            r7.add(r0)
        L_0x027e:
            java.lang.Object r0 = r6.f262b
            W0.h r0 = (W0.h) r0
            s.l r0 = r0.f1815a
            int r13 = r0.f6861c
            r14 = 0
        L_0x0287:
            if (r14 >= r13) goto L_0x02a8
            java.lang.Object r15 = r0.j(r14)
            W0.i r15 = (W0.i) r15
            r20 = r12
            r21 = r13
            long r12 = r15.f1817a
            r22 = r12
            long r12 = r15.f1818b
            long r12 = r22 + r12
            long r10 = java.lang.Math.max(r10, r12)
            r19 = 1
            int r14 = r14 + 1
            r12 = r20
            r13 = r21
            goto L_0x0287
        L_0x02a8:
            r20 = r12
            long r12 = r9.f1817a
            long r14 = r9.f1818b
            long r12 = r12 + r14
            int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r0 >= 0) goto L_0x02c1
            android.animation.Animator r0 = android.view.ViewAnimationUtils.createCircularReveal(r2, r1, r3, r4, r4)
            r0.setStartDelay(r12)
            long r10 = r10 - r12
            r0.setDuration(r10)
            r7.add(r0)
        L_0x02c1:
            r9.apply(r8)
            r7.add(r8)
            g1.a r0 = new g1.a
            r12 = r20
            r0.<init>(r12)
            r5.add(r0)
        L_0x02d1:
            if (r18 != 0) goto L_0x02d4
            goto L_0x0322
        L_0x02d4:
            r0 = r2
            g1.i r0 = (g1.C0465i) r0
            java.lang.reflect.Method r1 = S.C0167x0.f1675a
            android.content.res.ColorStateList r1 = S.C0144l0.g(r25)
            if (r1 == 0) goto L_0x02ec
            int[] r3 = r25.getDrawableState()
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r3, r4)
            goto L_0x02ed
        L_0x02ec:
            r1 = 0
        L_0x02ed:
            r3 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r1
            if (r27 == 0) goto L_0x0303
            if (r28 != 0) goto L_0x02f8
            r0.setCircularRevealScrimColor(r1)
        L_0x02f8:
            g1.g r1 = g1.C0463g.f5473a
            int[] r3 = new int[]{r3}
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofInt(r0, r1, r3)
            goto L_0x030d
        L_0x0303:
            g1.g r3 = g1.C0463g.f5473a
            int[] r1 = new int[]{r1}
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofInt(r0, r3, r1)
        L_0x030d:
            W0.c r1 = W0.c.f1808a
            r0.setEvaluator(r1)
            java.lang.Object r1 = r6.f262b
            W0.h r1 = (W0.h) r1
            java.lang.String r3 = "color"
            W0.i r1 = r1.f(r3)
            r1.apply(r0)
            r7.add(r0)
        L_0x0322:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 != 0) goto L_0x0327
            goto L_0x0359
        L_0x0327:
            boolean r0 = r2 instanceof g1.C0465i
            r0 = 2131231039(0x7f08013f, float:1.8078148E38)
            android.view.View r0 = r2.findViewById(r0)
            r1 = 0
            if (r0 == 0) goto L_0x033b
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0357
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            goto L_0x0357
        L_0x033b:
            boolean r0 = r2 instanceof D1.i
            if (r0 != 0) goto L_0x0348
            boolean r0 = r2 instanceof D1.h
            if (r0 == 0) goto L_0x0344
            goto L_0x0348
        L_0x0344:
            r1 = r2
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            goto L_0x0357
        L_0x0348:
            r0 = r2
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r15 = 0
            android.view.View r0 = r0.getChildAt(r15)
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0357
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L_0x0357:
            if (r1 != 0) goto L_0x035c
        L_0x0359:
            r16 = 0
            goto L_0x039a
        L_0x035c:
            if (r27 == 0) goto L_0x037b
            if (r28 != 0) goto L_0x036b
            W0.d r0 = W0.d.f1809a
            r17 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r17)
            r0.set((java.lang.Object) r1, (java.lang.Object) r3)
        L_0x036b:
            W0.d r0 = W0.d.f1809a
            r11 = 1
            float[] r3 = new float[r11]
            r4 = 1065353216(0x3f800000, float:1.0)
            r16 = 0
            r3[r16] = r4
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r1, r0, r3)
            goto L_0x038a
        L_0x037b:
            r11 = 1
            r16 = 0
            W0.d r0 = W0.d.f1809a
            float[] r3 = new float[r11]
            r17 = 0
            r3[r16] = r17
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r1, r0, r3)
        L_0x038a:
            java.lang.Object r1 = r6.f262b
            W0.h r1 = (W0.h) r1
            java.lang.String r3 = "contentFade"
            W0.i r1 = r1.f(r3)
            r1.apply(r0)
            r7.add(r0)
        L_0x039a:
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            W0.b.playTogether(r0, r7)
            D1.c r1 = new D1.c
            r3 = r25
            r4 = r27
            r1.<init>(r4, r2, r3)
            r0.addListener(r1)
            int r1 = r5.size()
            r4 = 0
        L_0x03b3:
            if (r4 >= r1) goto L_0x03c3
            java.lang.Object r2 = r5.get(r4)
            android.animation.Animator$AnimatorListener r2 = (android.animation.Animator.AnimatorListener) r2
            r0.addListener(r2)
            r19 = 1
            int r4 = r4 + 1
            goto L_0x03b3
        L_0x03c3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transformation.FabTransformationBehavior.m(android.view.View, android.view.View, boolean, boolean):android.animation.AnimatorSet");
    }

    public final float o(View view, View view2, j jVar) {
        float f2;
        float centerX;
        float centerX2;
        RectF rectF = this.f4933d;
        RectF rectF2 = this.f4934e;
        r(view, rectF);
        rectF.offset(this.f4936g, this.h);
        r(view2, rectF2);
        int i2 = jVar.f1822a & 7;
        if (i2 == 1) {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        } else if (i2 == 3) {
            centerX = rectF2.left;
            centerX2 = rectF.left;
        } else if (i2 != 5) {
            f2 = 0.0f;
            return f2 + jVar.f1823b;
        } else {
            centerX = rectF2.right;
            centerX2 = rectF.right;
        }
        f2 = centerX - centerX2;
        return f2 + jVar.f1823b;
    }

    public void onAttachedToLayoutParams(CoordinatorLayout.b bVar) {
        if (bVar.h == 0) {
            bVar.h = 80;
        }
    }

    public final float p(View view, View view2, j jVar) {
        float f2;
        float centerY;
        float centerY2;
        RectF rectF = this.f4933d;
        RectF rectF2 = this.f4934e;
        r(view, rectF);
        rectF.offset(this.f4936g, this.h);
        r(view2, rectF2);
        int i2 = jVar.f1822a & 112;
        if (i2 == 16) {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        } else if (i2 == 48) {
            centerY = rectF2.top;
            centerY2 = rectF.top;
        } else if (i2 != 80) {
            f2 = 0.0f;
            return f2 + jVar.f1824c;
        } else {
            centerY = rectF2.bottom;
            centerY2 = rectF.bottom;
        }
        f2 = centerY - centerY2;
        return f2 + jVar.f1824c;
    }

    public final void r(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        int[] iArr = this.f4935f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo((float) iArr[0], (float) iArr[1]);
        rectF.offset((float) ((int) (-view.getTranslationX())), (float) ((int) (-view.getTranslationY())));
    }

    public abstract g s(Context context, boolean z2);

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
