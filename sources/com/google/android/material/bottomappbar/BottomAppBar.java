package com.google.android.material.bottomappbar;

import L.c;
import S.C0167x0;
import S.X;
import Y1.H;
import Z0.b;
import Z0.f;
import Z0.g;
import Z0.h;
import Z0.i;
import Z0.j;
import a0.C0213b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o1.M;
import w1.C0761h;
import w1.C0762i;

public class BottomAppBar extends Toolbar implements androidx.coordinatorlayout.widget.a {

    /* renamed from: v0  reason: collision with root package name */
    public static final /* synthetic */ int f4377v0 = 0;

    /* renamed from: U  reason: collision with root package name */
    public Integer f4378U;

    /* renamed from: V  reason: collision with root package name */
    public final C0761h f4379V;

    /* renamed from: W  reason: collision with root package name */
    public AnimatorSet f4380W;

    /* renamed from: a0  reason: collision with root package name */
    public AnimatorSet f4381a0;

    /* renamed from: b0  reason: collision with root package name */
    public int f4382b0;

    /* renamed from: c0  reason: collision with root package name */
    public int f4383c0;

    /* renamed from: d0  reason: collision with root package name */
    public int f4384d0;

    /* renamed from: e0  reason: collision with root package name */
    public final int f4385e0;

    /* renamed from: f0  reason: collision with root package name */
    public int f4386f0;

    /* renamed from: g0  reason: collision with root package name */
    public int f4387g0;

    /* renamed from: h0  reason: collision with root package name */
    public final boolean f4388h0;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f4389i0;

    /* renamed from: j0  reason: collision with root package name */
    public final boolean f4390j0;

    /* renamed from: k0  reason: collision with root package name */
    public final boolean f4391k0;

    /* renamed from: l0  reason: collision with root package name */
    public final boolean f4392l0;

    /* renamed from: m0  reason: collision with root package name */
    public int f4393m0;

    /* renamed from: n0  reason: collision with root package name */
    public boolean f4394n0;

    /* renamed from: o0  reason: collision with root package name */
    public boolean f4395o0;

    /* renamed from: p0  reason: collision with root package name */
    public Behavior f4396p0;

    /* renamed from: q0  reason: collision with root package name */
    public int f4397q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f4398r0;

    /* renamed from: s0  reason: collision with root package name */
    public int f4399s0;

    /* renamed from: t0  reason: collision with root package name */
    public final Z0.a f4400t0;

    /* renamed from: u0  reason: collision with root package name */
    public final b f4401u0;

    public static class a extends C0213b {
        public static final Parcelable.Creator<a> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public int f4406c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f4407d;

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f4406c);
            parcel.writeInt(this.f4407d ? 1 : 0);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4406c = parcel.readInt();
            this.f4407d = parcel.readInt() != 0;
        }
    }

    public BottomAppBar(Context context) {
        this(context, (AttributeSet) null);
    }

    public static void J(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.b bVar = (CoordinatorLayout.b) view.getLayoutParams();
        bVar.f2908d = 17;
        int i2 = bottomAppBar.f4384d0;
        if (i2 == 1) {
            bVar.f2908d = 49;
        }
        if (i2 == 0) {
            bVar.f2908d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public int getBottomInset() {
        return this.f4397q0;
    }

    private int getFabAlignmentAnimationDuration() {
        return H.H(getContext(), R.attr.motionDurationLong2, 300);
    }

    /* access modifiers changed from: private */
    public float getFabTranslationX() {
        return C(this.f4382b0);
    }

    private float getFabTranslationY() {
        int i2;
        if (this.f4384d0 == 1) {
            return -getTopEdgeTreatment().f2059d;
        }
        View A2 = A();
        if (A2 != null) {
            i2 = (-((getMeasuredHeight() + getBottomInset()) - A2.getMeasuredHeight())) / 2;
        } else {
            i2 = 0;
        }
        return (float) i2;
    }

    /* access modifiers changed from: private */
    public int getLeftInset() {
        return this.f4399s0;
    }

    /* access modifiers changed from: private */
    public int getRightInset() {
        return this.f4398r0;
    }

    /* access modifiers changed from: private */
    public j getTopEdgeTreatment() {
        return (j) this.f4379V.f7319a.f7341a.f7371i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View A() {
        /*
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            r1 = 0
            if (r0 != 0) goto L_0x000a
            goto L_0x003d
        L_0x000a:
            android.view.ViewParent r0 = r4.getParent()
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            F.d r2 = r0.f2888b
            s.l r2 = r2.f905b
            java.lang.Object r2 = r2.getOrDefault(r4, r1)
            java.util.List r2 = (java.util.List) r2
            java.util.ArrayList r0 = r0.f2890d
            r0.clear()
            if (r2 == 0) goto L_0x0024
            r0.addAll(r2)
        L_0x0024:
            java.util.Iterator r0 = r0.iterator()
        L_0x0028:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x003d
            java.lang.Object r2 = r0.next()
            android.view.View r2 = (android.view.View) r2
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r3 != 0) goto L_0x003c
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
            if (r3 == 0) goto L_0x0028
        L_0x003c:
            return r2
        L_0x003d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.A():android.view.View");
    }

    public final int B(ActionMenuView actionMenuView, int i2, boolean z2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (this.f4387g0 != 1 && (i2 != 1 || !z2)) {
            return 0;
        }
        boolean c3 = M.c(this);
        if (c3) {
            i3 = getMeasuredWidth();
        } else {
            i3 = 0;
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if ((childAt.getLayoutParams() instanceof Toolbar.a) && (((Toolbar.a) childAt.getLayoutParams()).f5371a & 8388615) == 8388611) {
                if (c3) {
                    i3 = Math.min(i3, childAt.getLeft());
                } else {
                    i3 = Math.max(i3, childAt.getRight());
                }
            }
        }
        if (c3) {
            i4 = actionMenuView.getRight();
        } else {
            i4 = actionMenuView.getLeft();
        }
        if (c3) {
            i5 = this.f4398r0;
        } else {
            i5 = -this.f4399s0;
        }
        if (getNavigationIcon() == null) {
            i6 = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!c3) {
                i6 = -i6;
            }
        }
        return i3 - ((i4 + i5) + i6);
    }

    public final float C(int i2) {
        int i3;
        int i4;
        boolean c3 = M.c(this);
        int i5 = 1;
        if (i2 != 1) {
            return 0.0f;
        }
        View A2 = A();
        if (c3) {
            i3 = this.f4399s0;
        } else {
            i3 = this.f4398r0;
        }
        if (this.f4386f0 == -1 || A2 == null) {
            i4 = this.f4385e0 + i3;
        } else {
            i4 = (A2.getMeasuredWidth() / 2) + this.f4386f0 + i3;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - i4;
        if (c3) {
            i5 = -1;
        }
        return (float) (measuredWidth * i5);
    }

    public final boolean D() {
        FloatingActionButton floatingActionButton;
        View A2 = A();
        if (A2 instanceof FloatingActionButton) {
            floatingActionButton = (FloatingActionButton) A2;
        } else {
            floatingActionButton = null;
        }
        if (floatingActionButton == null || !floatingActionButton.e()) {
            return false;
        }
        return true;
    }

    public final void E(int i2, boolean z2) {
        Method method = C0167x0.f1675a;
        if (!isLaidOut()) {
            this.f4394n0 = false;
            replaceMenu(this.f4393m0);
            return;
        }
        AnimatorSet animatorSet = this.f4381a0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!D()) {
            i2 = 0;
            z2 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = (float) getFabAlignmentAnimationDuration();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", new float[]{1.0f});
            ofFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - ((float) B(actionMenuView, i2, z2))) > 1.0f) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", new float[]{0.0f});
                ofFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                ofFloat2.addListener(new g(this, actionMenuView, i2, z2));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(new Animator[]{ofFloat2, ofFloat});
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(ofFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f4381a0 = animatorSet3;
        animatorSet3.addListener(new f(this));
        this.f4381a0.start();
    }

    public final void F() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f4381a0 == null) {
            actionMenuView.setAlpha(1.0f);
            if (!D()) {
                I(actionMenuView, 0, false, false);
            } else {
                I(actionMenuView, this.f4382b0, this.f4395o0, false);
            }
        }
    }

    public final void G() {
        float f2;
        getTopEdgeTreatment().f2060e = getFabTranslationX();
        C0761h hVar = this.f4379V;
        if (!this.f4395o0 || !D() || this.f4384d0 != 1) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        hVar.setInterpolation(f2);
        View A2 = A();
        if (A2 != null) {
            A2.setTranslationY(getFabTranslationY());
            A2.setTranslationX(getFabTranslationX());
        }
    }

    public final void H(int i2) {
        float f2 = (float) i2;
        if (f2 != getTopEdgeTreatment().f2058c) {
            getTopEdgeTreatment().setFabDiameter(f2);
            this.f4379V.invalidateSelf();
        }
    }

    public final void I(ActionMenuView actionMenuView, int i2, boolean z2, boolean z3) {
        h hVar = new h(this, actionMenuView, i2, z2);
        if (z3) {
            actionMenuView.post(hVar);
        } else {
            hVar.run();
        }
    }

    public void addOnScrollStateChangedListener(Y0.b bVar) {
        getBehavior().addOnScrollStateChangedListener(bVar);
    }

    public void clearOnScrollStateChangedListeners() {
        getBehavior().clearOnScrollStateChangedListeners();
    }

    public ColorStateList getBackgroundTint() {
        return this.f4379V.f7319a.f7346f;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f2059d;
    }

    public int getFabAlignmentMode() {
        return this.f4382b0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f4386f0;
    }

    public int getFabAnchorMode() {
        return this.f4384d0;
    }

    public int getFabAnimationMode() {
        return this.f4383c0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f2057b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f2056a;
    }

    public boolean getHideOnScroll() {
        return this.f4389i0;
    }

    public int getMenuAlignmentMode() {
        return this.f4387g0;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0762i.setParentAbsoluteElevation(this, this.f4379V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        boolean z3 = z2;
        if (z3) {
            AnimatorSet animatorSet = this.f4381a0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f4380W;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            G();
            View A2 = A();
            if (A2 != null) {
                Method method = C0167x0.f1675a;
                if (A2.isLaidOut()) {
                    A2.post(new X(A2, 1));
                }
            }
        }
        F();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f2075a);
        this.f4382b0 = aVar.f4406c;
        this.f4395o0 = aVar.f4407d;
    }

    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f4406c = this.f4382b0;
        aVar.f4407d = this.f4395o0;
        return aVar;
    }

    public void performHide() {
        performHide(true);
    }

    public void performShow() {
        performShow(true);
    }

    public void removeOnScrollStateChangedListener(Y0.b bVar) {
        getBehavior().removeOnScrollStateChangedListener(bVar);
    }

    public void replaceMenu(int i2) {
        if (i2 != 0) {
            this.f4393m0 = 0;
            getMenu().clear();
            inflateMenu(i2);
        }
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        c.setTintList(this.f4379V, colorStateList);
    }

    public void setCradleVerticalOffset(float f2) {
        if (f2 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().a(f2);
            this.f4379V.invalidateSelf();
            G();
        }
    }

    public void setElevation(float f2) {
        C0761h hVar = this.f4379V;
        hVar.setElevation(f2);
        getBehavior().setAdditionalHiddenOffsetY(this, hVar.f7319a.f7356q - hVar.h());
    }

    public void setFabAlignmentMode(int i2) {
        setFabAlignmentModeAndReplaceMenu(i2, 0);
    }

    /* JADX WARNING: type inference failed for: r6v4, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v3, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setFabAlignmentModeAndReplaceMenu(int r5, int r6) {
        /*
            r4 = this;
            r4.f4393m0 = r6
            r6 = 1
            r4.f4394n0 = r6
            boolean r0 = r4.f4395o0
            r4.E(r5, r0)
            int r0 = r4.f4382b0
            if (r0 == r5) goto L_0x0092
            java.lang.reflect.Method r0 = S.C0167x0.f1675a
            boolean r0 = r4.isLaidOut()
            if (r0 != 0) goto L_0x0018
            goto L_0x0092
        L_0x0018:
            android.animation.AnimatorSet r0 = r4.f4380W
            if (r0 == 0) goto L_0x001f
            r0.cancel()
        L_0x001f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r4.f4383c0
            r2 = 0
            if (r1 != r6) goto L_0x004f
            android.view.View r1 = r4.A()
            boolean r3 = r1 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r3 == 0) goto L_0x0034
            r2 = r1
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r2
        L_0x0034:
            float r1 = r4.C(r5)
            float[] r6 = new float[r6]
            r3 = 0
            r6[r3] = r1
            java.lang.String r1 = "translationX"
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r2, r1, r6)
            int r1 = r4.getFabAlignmentAnimationDuration()
            long r1 = (long) r1
            r6.setDuration(r1)
            r0.add(r6)
            goto L_0x006b
        L_0x004f:
            android.view.View r6 = r4.A()
            boolean r1 = r6 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r1 == 0) goto L_0x005a
            r2 = r6
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r2
        L_0x005a:
            if (r2 == 0) goto L_0x006b
            boolean r6 = r2.d()
            if (r6 == 0) goto L_0x0063
            goto L_0x006b
        L_0x0063:
            Z0.e r6 = new Z0.e
            r6.<init>(r4, r5)
            r2.hide(r6)
        L_0x006b:
            android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
            r6.<init>()
            r6.playTogether(r0)
            android.content.Context r0 = r4.getContext()
            android.view.animation.LinearInterpolator r1 = W0.a.f1803a
            r2 = 2130903868(0x7f03033c, float:1.7414566E38)
            android.animation.TimeInterpolator r0 = Y1.H.I(r0, r2, r1)
            r6.setInterpolator(r0)
            r4.f4380W = r6
            Z0.c r0 = new Z0.c
            r0.<init>(r4)
            r6.addListener(r0)
            android.animation.AnimatorSet r6 = r4.f4380W
            r6.start()
        L_0x0092:
            r4.f4382b0 = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.setFabAlignmentModeAndReplaceMenu(int, int):void");
    }

    public void setFabAlignmentModeEndMargin(int i2) {
        if (this.f4386f0 != i2) {
            this.f4386f0 = i2;
            G();
        }
    }

    public void setFabAnchorMode(int i2) {
        this.f4384d0 = i2;
        G();
        View A2 = A();
        if (A2 != null) {
            J(this, A2);
            A2.requestLayout();
            this.f4379V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i2) {
        this.f4383c0 = i2;
    }

    public void setFabCornerSize(float f2) {
        if (f2 != getTopEdgeTreatment().f2061f) {
            getTopEdgeTreatment().setFabCornerSize(f2);
            this.f4379V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f2) {
        if (f2 != getFabCradleMargin()) {
            getTopEdgeTreatment().f2057b = f2;
            this.f4379V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f2056a = f2;
            this.f4379V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z2) {
        this.f4389i0 = z2;
    }

    public void setMenuAlignmentMode(int i2) {
        if (this.f4387g0 != i2) {
            this.f4387g0 = i2;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                I(actionMenuView, this.f4382b0, D(), false);
            }
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (!(drawable == null || this.f4378U == null)) {
            drawable = c.d(drawable.mutate());
            c.setTint(drawable, this.f4378U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i2) {
        this.f4378U = Integer.valueOf(i2);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    public Behavior getBehavior() {
        if (this.f4396p0 == null) {
            this.f4396p0 = new Behavior();
        }
        return this.f4396p0;
    }

    public void performHide(boolean z2) {
        getBehavior().slideDown(this, z2);
    }

    public void performShow(boolean z2) {
        getBehavior().slideUp(this, z2);
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: j  reason: collision with root package name */
        public final Rect f4402j = new Rect();

        /* renamed from: k  reason: collision with root package name */
        public WeakReference f4403k;

        /* renamed from: l  reason: collision with root package name */
        public int f4404l;

        /* renamed from: m  reason: collision with root package name */
        public final a f4405m = new a(this);

        public Behavior() {
        }

        public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f4403k = new WeakReference(bottomAppBar);
            int i3 = BottomAppBar.f4377v0;
            View A2 = bottomAppBar.A();
            if (A2 != null) {
                Method method = C0167x0.f1675a;
                if (!A2.isLaidOut()) {
                    BottomAppBar.J(bottomAppBar, A2);
                    this.f4404l = ((CoordinatorLayout.b) A2.getLayoutParams()).bottomMargin;
                    if (A2 instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) A2;
                        if (bottomAppBar.f4384d0 == 0 && bottomAppBar.f4388h0) {
                            C0167x0.setElevation(floatingActionButton, 0.0f);
                            floatingActionButton.setCompatElevation(0.0f);
                        }
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.addOnHideAnimationListener(bottomAppBar.f4400t0);
                        floatingActionButton.addOnShowAnimationListener(new i(bottomAppBar));
                        floatingActionButton.addTransformationCallback(bottomAppBar.f4401u0);
                    }
                    A2.addOnLayoutChangeListener(this.f4405m);
                    bottomAppBar.G();
                }
            }
            coordinatorLayout.onLayoutChild(bottomAppBar, i2);
            super.e(coordinatorLayout, bottomAppBar, i2);
            return false;
        }

        public final boolean j(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            if (!bottomAppBar.getHideOnScroll() || !super.j(coordinatorLayout, bottomAppBar, view2, view3, i2, i3)) {
                return false;
            }
            return true;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BottomAppBar(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r2 = r18
            r4 = r19
            r7 = 8
            r8 = 2131821562(0x7f1103fa, float:1.927587E38)
            r1 = r17
            android.content.Context r1 = C1.a.a(r1, r2, r4, r8)
            r0.<init>(r1, r2, r4)
            w1.h r9 = new w1.h
            r9.<init>()
            r0.f4379V = r9
            r10 = 0
            r0.f4393m0 = r10
            r0.f4394n0 = r10
            r11 = 1
            r0.f4395o0 = r11
            Z0.a r1 = new Z0.a
            r1.<init>(r0)
            r0.f4400t0 = r1
            Z0.b r1 = new Z0.b
            r1.<init>(r0)
            r0.f4401u0 = r1
            android.content.Context r1 = r0.getContext()
            int[] r3 = V0.a.f1779c
            r5 = 2131821562(0x7f1103fa, float:1.927587E38)
            int[] r6 = new int[r10]
            android.content.res.TypedArray r3 = o1.F.d(r1, r2, r3, r4, r5, r6)
            android.content.res.ColorStateList r5 = com.bumptech.glide.d.s(r1, r3, r11)
            r6 = 12
            boolean r12 = r3.hasValue(r6)
            r13 = -1
            if (r12 == 0) goto L_0x0054
            int r6 = r3.getColor(r6, r13)
            r0.setNavigationIconTint(r6)
        L_0x0054:
            r6 = 2
            int r12 = r3.getDimensionPixelSize(r6, r10)
            r14 = 7
            int r14 = r3.getDimensionPixelOffset(r14, r10)
            float r14 = (float) r14
            int r15 = r3.getDimensionPixelOffset(r7, r10)
            float r15 = (float) r15
            r8 = 9
            int r8 = r3.getDimensionPixelOffset(r8, r10)
            float r8 = (float) r8
            r7 = 3
            int r7 = r3.getInt(r7, r10)
            r0.f4382b0 = r7
            r7 = 6
            int r7 = r3.getInt(r7, r10)
            r0.f4383c0 = r7
            r7 = 5
            int r7 = r3.getInt(r7, r11)
            r0.f4384d0 = r7
            r7 = 16
            boolean r7 = r3.getBoolean(r7, r11)
            r0.f4388h0 = r7
            r7 = 11
            int r7 = r3.getInt(r7, r10)
            r0.f4387g0 = r7
            r7 = 10
            boolean r7 = r3.getBoolean(r7, r10)
            r0.f4389i0 = r7
            r7 = 13
            boolean r7 = r3.getBoolean(r7, r10)
            r0.f4390j0 = r7
            r7 = 14
            boolean r7 = r3.getBoolean(r7, r10)
            r0.f4391k0 = r7
            r7 = 15
            boolean r7 = r3.getBoolean(r7, r10)
            r0.f4392l0 = r7
            r7 = 4
            int r7 = r3.getDimensionPixelOffset(r7, r13)
            r0.f4386f0 = r7
            boolean r7 = r3.getBoolean(r10, r11)
            r3.recycle()
            android.content.res.Resources r3 = r0.getResources()
            r10 = 2131100243(0x7f060253, float:1.7812862E38)
            int r3 = r3.getDimensionPixelOffset(r10)
            r0.f4385e0 = r3
            Z0.j r3 = new Z0.j
            r3.<init>(r14, r15, r8)
            w1.j r8 = w1.C0765l.f7363m
            w1.l$a r8 = new w1.l$a
            r8.<init>()
            r8.f7382i = r3
            w1.l r3 = r8.a()
            r9.setShapeAppearanceModel(r3)
            if (r7 == 0) goto L_0x00e6
            r9.setShadowCompatibilityMode(r6)
            goto L_0x00f5
        L_0x00e6:
            r9.setShadowCompatibilityMode(r11)
            int r3 = android.os.Build.VERSION.SDK_INT
            r6 = 28
            if (r3 < r6) goto L_0x00f5
            r0.setOutlineAmbientShadowColor(0)
            r0.setOutlineSpotShadowColor(0)
        L_0x00f5:
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r9.setPaintStyle(r3)
            r9.initializeElevationOverlay(r1)
            float r1 = (float) r12
            r0.setElevation(r1)
            L.c.setTintList(r9, r5)
            S.C0167x0.setBackground(r0, r9)
            B0.q r1 = new B0.q
            r3 = 8
            r1.<init>(r3, r0)
            r3 = 2131821562(0x7f1103fa, float:1.927587E38)
            o1.M.doOnApplyWindowInsets(r0, r2, r4, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
