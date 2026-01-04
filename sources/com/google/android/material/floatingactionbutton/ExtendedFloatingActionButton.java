package com.google.android.material.floatingactionbutton;

import S.C0167x0;
import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import n1.C0601a;
import n1.f;
import n1.g;
import n1.h;
import n1.i;
import o1.C0620h;

public class ExtendedFloatingActionButton extends MaterialButton implements androidx.coordinatorlayout.widget.a {

    /* renamed from: I  reason: collision with root package name */
    public static final f f4645I;

    /* renamed from: J  reason: collision with root package name */
    public static final g f4646J;

    /* renamed from: K  reason: collision with root package name */
    public static final h f4647K;

    /* renamed from: L  reason: collision with root package name */
    public static final i f4648L;

    /* renamed from: A  reason: collision with root package name */
    public int f4649A;

    /* renamed from: B  reason: collision with root package name */
    public final ExtendedFloatingActionButtonBehavior f4650B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f4651C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f4652D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f4653E;

    /* renamed from: F  reason: collision with root package name */
    public ColorStateList f4654F;

    /* renamed from: G  reason: collision with root package name */
    public int f4655G;

    /* renamed from: H  reason: collision with root package name */
    public int f4656H;

    /* renamed from: t  reason: collision with root package name */
    public int f4657t;

    /* renamed from: u  reason: collision with root package name */
    public final b f4658u;

    /* renamed from: v  reason: collision with root package name */
    public final b f4659v;

    /* renamed from: w  reason: collision with root package name */
    public final c f4660w;

    /* renamed from: x  reason: collision with root package name */
    public final a f4661x;

    /* renamed from: y  reason: collision with root package name */
    public final int f4662y;

    /* renamed from: z  reason: collision with root package name */
    public int f4663z;

    public class a extends n1.c {

        /* renamed from: g  reason: collision with root package name */
        public boolean f4667g;

        public a(C0601a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:6:0x0015 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean b() {
            /*
                r3 = this;
                n1.f r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f4645I
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.this
                int r1 = r0.getVisibility()
                r2 = 1
                if (r1 != 0) goto L_0x0010
                int r0 = r0.f4657t
                if (r0 != r2) goto L_0x0016
                goto L_0x0015
            L_0x0010:
                int r0 = r0.f4657t
                r1 = 2
                if (r0 == r1) goto L_0x0016
            L_0x0015:
                return r2
            L_0x0016:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.a.b():boolean");
        }

        public final int c() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        public void onAnimationCancel() {
            super.onAnimationCancel();
            this.f4667g = true;
        }

        public void onAnimationEnd() {
            super.onAnimationEnd();
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f4657t = 0;
            if (!this.f4667g) {
                extendedFloatingActionButton.setVisibility(8);
            }
        }

        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f4667g = false;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f4657t = 1;
        }

        public void onChange(b bVar) {
            if (bVar != null) {
                bVar.onHidden(ExtendedFloatingActionButton.this);
            }
        }

        public void performNow() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }
    }

    public static abstract class b {
        public void onExtended(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void onHidden(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void onShown(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void onShrunken(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }
    }

    public class c extends n1.c {
        public c(C0601a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        /* JADX WARNING: Removed duplicated region for block: B:6:0x0015 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean b() {
            /*
                r3 = this;
                n1.f r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f4645I
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.this
                int r1 = r0.getVisibility()
                r2 = 1
                if (r1 == 0) goto L_0x0011
                int r0 = r0.f4657t
                r1 = 2
                if (r0 != r1) goto L_0x0016
                goto L_0x0015
            L_0x0011:
                int r0 = r0.f4657t
                if (r0 == r2) goto L_0x0016
            L_0x0015:
                return r2
            L_0x0016:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.c.b():boolean");
        }

        public final int c() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        public void onAnimationEnd() {
            super.onAnimationEnd();
            ExtendedFloatingActionButton.this.f4657t = 0;
        }

        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f4657t = 2;
        }

        public void onChange(b bVar) {
            if (bVar != null) {
                bVar.onShown(ExtendedFloatingActionButton.this);
            }
        }

        public void performNow() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.setAlpha(1.0f);
            extendedFloatingActionButton.setScaleY(1.0f);
            extendedFloatingActionButton.setScaleX(1.0f);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n1.f, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v1, types: [n1.g, android.util.Property] */
    /* JADX WARNING: type inference failed for: r0v2, types: [android.util.Property, n1.h] */
    /* JADX WARNING: type inference failed for: r0v3, types: [n1.i, android.util.Property] */
    static {
        Class<Float> cls = Float.class;
        f4645I = new Property(cls, "width");
        f4646J = new Property(cls, "height");
        f4647K = new Property(cls, "paddingStart");
        f4648L = new Property(cls, "paddingEnd");
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, (AttributeSet) null);
    }

    public void addOnExtendAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4659v.addAnimationListener(animatorListener);
    }

    public void addOnHideAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4661x.addAnimationListener(animatorListener);
    }

    public void addOnShowAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4660w.addAnimationListener(animatorListener);
    }

    public void addOnShrinkAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4658u.addAnimationListener(animatorListener);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0043, code lost:
        if (r4.f4653E != false) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(int r5, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.b r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2
            if (r5 == 0) goto L_0x0020
            if (r5 == r0) goto L_0x001d
            if (r5 == r1) goto L_0x001a
            r2 = 3
            if (r5 != r2) goto L_0x000e
            com.google.android.material.floatingactionbutton.b r2 = r4.f4659v
            goto L_0x0022
        L_0x000e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unknown strategy type: "
            java.lang.String r5 = I.c.h(r5, r0)
            r6.<init>(r5)
            throw r6
        L_0x001a:
            com.google.android.material.floatingactionbutton.b r2 = r4.f4658u
            goto L_0x0022
        L_0x001d:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a r2 = r4.f4661x
            goto L_0x0022
        L_0x0020:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c r2 = r4.f4660w
        L_0x0022:
            boolean r3 = r2.b()
            if (r3 == 0) goto L_0x0029
            return
        L_0x0029:
            java.lang.reflect.Method r3 = S.C0167x0.f1675a
            boolean r3 = r4.isLaidOut()
            if (r3 != 0) goto L_0x0045
            int r3 = r4.getVisibility()
            if (r3 == 0) goto L_0x003c
            int r0 = r4.f4657t
            if (r0 != r1) goto L_0x0041
            goto L_0x0092
        L_0x003c:
            int r3 = r4.f4657t
            if (r3 == r0) goto L_0x0041
            goto L_0x0092
        L_0x0041:
            boolean r0 = r4.f4653E
            if (r0 == 0) goto L_0x0092
        L_0x0045:
            boolean r0 = r4.isInEditMode()
            if (r0 != 0) goto L_0x0092
            if (r5 != r1) goto L_0x0068
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            if (r5 == 0) goto L_0x005c
            int r0 = r5.width
            r4.f4655G = r0
            int r5 = r5.height
            r4.f4656H = r5
            goto L_0x0068
        L_0x005c:
            int r5 = r4.getWidth()
            r4.f4655G = r5
            int r5 = r4.getHeight()
            r4.f4656H = r5
        L_0x0068:
            r5 = 0
            r4.measure(r5, r5)
            android.animation.AnimatorSet r5 = r2.a()
            com.google.android.material.floatingactionbutton.a r0 = new com.google.android.material.floatingactionbutton.a
            r0.<init>(r2, r6)
            r5.addListener(r0)
            java.util.ArrayList r6 = r2.f6281c
            java.util.Iterator r6 = r6.iterator()
        L_0x007e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x008e
            java.lang.Object r0 = r6.next()
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r5.addListener(r0)
            goto L_0x007e
        L_0x008e:
            r5.start()
            return
        L_0x0092:
            r2.performNow()
            r2.onChange(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.e(int, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b):void");
    }

    public void extend() {
        e(3, (b) null);
    }

    public final void f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    public CoordinatorLayout.a getBehavior() {
        return this.f4650B;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i2 = this.f4662y;
        if (i2 >= 0) {
            return i2;
        }
        Method method = C0167x0.f1675a;
        return getIconSize() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    public W0.h getExtendMotionSpec() {
        return this.f4659v.f6284f;
    }

    public W0.h getHideMotionSpec() {
        return this.f4661x.f6284f;
    }

    public W0.h getShowMotionSpec() {
        return this.f4660w.f6284f;
    }

    public W0.h getShrinkMotionSpec() {
        return this.f4658u.f6284f;
    }

    public void hide() {
        e(1, (b) null);
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4651C && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f4651C = false;
            this.f4658u.performNow();
        }
    }

    public void removeOnExtendAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4659v.removeAnimationListener(animatorListener);
    }

    public void removeOnHideAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4661x.removeAnimationListener(animatorListener);
    }

    public void removeOnShowAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4660w.removeAnimationListener(animatorListener);
    }

    public void removeOnShrinkAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f4658u.removeAnimationListener(animatorListener);
    }

    public void setAnimateShowBeforeLayout(boolean z2) {
        this.f4653E = z2;
    }

    public void setExtendMotionSpec(W0.h hVar) {
        this.f4659v.setMotionSpec(hVar);
    }

    public void setExtendMotionSpecResource(int i2) {
        setExtendMotionSpec(W0.h.b(getContext(), i2));
    }

    public void setExtended(boolean z2) {
        b bVar;
        if (this.f4651C != z2) {
            if (z2) {
                bVar = this.f4659v;
            } else {
                bVar = this.f4658u;
            }
            if (!bVar.b()) {
                bVar.performNow();
            }
        }
    }

    public void setHideMotionSpec(W0.h hVar) {
        this.f4661x.setMotionSpec(hVar);
    }

    public void setHideMotionSpecResource(int i2) {
        setHideMotionSpec(W0.h.b(getContext(), i2));
    }

    public void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        if (this.f4651C && !this.f4652D) {
            Method method = C0167x0.f1675a;
            this.f4663z = getPaddingStart();
            this.f4649A = getPaddingEnd();
        }
    }

    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
        if (this.f4651C && !this.f4652D) {
            this.f4663z = i2;
            this.f4649A = i4;
        }
    }

    public void setShowMotionSpec(W0.h hVar) {
        this.f4660w.setMotionSpec(hVar);
    }

    public void setShowMotionSpecResource(int i2) {
        setShowMotionSpec(W0.h.b(getContext(), i2));
    }

    public void setShrinkMotionSpec(W0.h hVar) {
        this.f4658u.setMotionSpec(hVar);
    }

    public void setShrinkMotionSpecResource(int i2) {
        setShrinkMotionSpec(W0.h.b(getContext(), i2));
    }

    public void setTextColor(int i2) {
        super.setTextColor(i2);
        this.f4654F = getTextColors();
    }

    public void show() {
        e(0, (b) null);
    }

    public void shrink() {
        e(2, (b) null);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    public void extend(b bVar) {
        e(3, bVar);
    }

    public void hide(b bVar) {
        e(1, bVar);
    }

    public void show(b bVar) {
        e(0, bVar);
    }

    public void shrink(b bVar) {
        e(2, bVar);
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.a {

        /* renamed from: a  reason: collision with root package name */
        public Rect f4664a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f4665b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f4666c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f4665b = false;
            this.f4666c = true;
        }

        public final /* bridge */ /* synthetic */ boolean a(View view, Rect rect) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            return false;
        }

        public final boolean c(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean z2;
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                l(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.b) {
                    z2 = ((CoordinatorLayout.b) layoutParams).f2905a instanceof BottomSheetBehavior;
                } else {
                    z2 = false;
                }
                if (z2) {
                    m(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
            boolean z2;
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            ArrayList e2 = coordinatorLayout.e(extendedFloatingActionButton);
            int size = e2.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view2 = (View) e2.get(i3);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams instanceof CoordinatorLayout.b) {
                        z2 = ((CoordinatorLayout.b) layoutParams).f2905a instanceof BottomSheetBehavior;
                    } else {
                        z2 = false;
                    }
                    if (z2 && m(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (l(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.onLayoutChild(extendedFloatingActionButton, i2);
            return true;
        }

        public final boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            int i2;
            CoordinatorLayout.b bVar = (CoordinatorLayout.b) extendedFloatingActionButton.getLayoutParams();
            int i3 = 0;
            if ((!this.f4665b && !this.f4666c) || bVar.f2910f != appBarLayout.getId()) {
                return false;
            }
            if (this.f4664a == null) {
                this.f4664a = new Rect();
            }
            Rect rect = this.f4664a;
            C0620h.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                if (this.f4666c) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                f fVar = ExtendedFloatingActionButton.f4645I;
                extendedFloatingActionButton.e(i2, (b) null);
            } else {
                if (this.f4666c) {
                    i3 = 3;
                }
                f fVar2 = ExtendedFloatingActionButton.f4645I;
                extendedFloatingActionButton.e(i3, (b) null);
            }
            return true;
        }

        public final boolean m(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.b bVar = (CoordinatorLayout.b) extendedFloatingActionButton.getLayoutParams();
            int i2 = 0;
            if ((!this.f4665b && !this.f4666c) || bVar.f2910f != view.getId()) {
                return false;
            }
            int i3 = 2;
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((CoordinatorLayout.b) extendedFloatingActionButton.getLayoutParams()).topMargin) {
                if (!this.f4666c) {
                    i3 = 1;
                }
                f fVar = ExtendedFloatingActionButton.f4645I;
                extendedFloatingActionButton.e(i3, (b) null);
            } else {
                if (this.f4666c) {
                    i2 = 3;
                }
                f fVar2 = ExtendedFloatingActionButton.f4645I;
                extendedFloatingActionButton.e(i2, (b) null);
            }
            return true;
        }

        public void onAttachedToLayoutParams(CoordinatorLayout.b bVar) {
            if (bVar.h == 0) {
                bVar.h = 80;
            }
        }

        public void setAutoHideEnabled(boolean z2) {
            this.f4665b = z2;
        }

        public void setAutoShrinkEnabled(boolean z2) {
            this.f4666c = z2;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1787l);
            this.f4665b = obtainStyledAttributes.getBoolean(0, false);
            this.f4666c = obtainStyledAttributes.getBoolean(1, true);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [n1.a, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v3, types: [n1.a, java.lang.Object] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ExtendedFloatingActionButton(android.content.Context r20, android.util.AttributeSet r21, int r22) {
        /*
            r19 = this;
            r0 = r19
            r2 = r21
            r4 = r22
            r7 = 1
            r8 = 2131821598(0x7f11041e, float:1.9275944E38)
            r1 = r20
            android.content.Context r1 = C1.a.a(r1, r2, r4, r8)
            r0.<init>(r1, r2, r4)
            r9 = 0
            r0.f4657t = r9
            n1.a r1 = new n1.a
            r1.<init>()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c r10 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c
            r10.<init>(r1)
            r0.f4660w = r10
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a r11 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a
            r11.<init>(r1)
            r0.f4661x = r11
            r0.f4651C = r7
            r0.f4652D = r9
            r0.f4653E = r9
            android.content.Context r1 = r0.getContext()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior r3 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior
            r3.<init>(r1, r2)
            r0.f4650B = r3
            int[] r3 = V0.a.f1786k
            r5 = 2131821598(0x7f11041e, float:1.9275944E38)
            int[] r6 = new int[r9]
            android.content.res.TypedArray r3 = o1.F.d(r1, r2, r3, r4, r5, r6)
            r5 = 5
            W0.h r5 = W0.h.a(r1, r3, r5)
            r6 = 4
            W0.h r6 = W0.h.a(r1, r3, r6)
            r12 = 2
            W0.h r13 = W0.h.a(r1, r3, r12)
            r14 = 6
            W0.h r14 = W0.h.a(r1, r3, r14)
            r15 = -1
            int r15 = r3.getDimensionPixelSize(r9, r15)
            r0.f4662y = r15
            r15 = 3
            int r15 = r3.getInt(r15, r7)
            java.lang.reflect.Method r16 = S.C0167x0.f1675a
            int r8 = r0.getPaddingStart()
            r0.f4663z = r8
            int r8 = r0.getPaddingEnd()
            r0.f4649A = r8
            n1.a r8 = new n1.a
            r8.<init>()
            com.google.android.material.floatingactionbutton.b r12 = new com.google.android.material.floatingactionbutton.b
            n1.e r9 = new n1.e
            r9.<init>(r0, r7)
            B0.g r7 = new B0.g
            r17 = r3
            r3 = 15
            r18 = r1
            r1 = 0
            r7.<init>(r0, r9, r3, r1)
            U0.d r1 = new U0.d
            r1.<init>((java.lang.Object) r0, (java.lang.Object) r7, (java.lang.Object) r9)
            r3 = 1
            if (r15 == r3) goto L_0x009b
            r3 = 2
            if (r15 == r3) goto L_0x0099
            r9 = r1
        L_0x0097:
            r3 = 1
            goto L_0x009b
        L_0x0099:
            r9 = r7
            goto L_0x0097
        L_0x009b:
            r12.<init>(r0, r8, r9, r3)
            r0.f4659v = r12
            com.google.android.material.floatingactionbutton.b r1 = new com.google.android.material.floatingactionbutton.b
            n1.e r3 = new n1.e
            r7 = 0
            r3.<init>(r0, r7)
            r1.<init>(r0, r8, r3, r7)
            r0.f4658u = r1
            r10.setMotionSpec(r5)
            r11.setMotionSpec(r6)
            r12.setMotionSpec(r13)
            r1.setMotionSpec(r14)
            r17.recycle()
            w1.j r1 = w1.C0765l.f7363m
            r5 = r18
            r3 = 2131821598(0x7f11041e, float:1.9275944E38)
            w1.l$a r1 = w1.C0765l.c(r5, r2, r4, r3, r1)
            w1.l r1 = r1.a()
            r0.setShapeAppearanceModel(r1)
            android.content.res.ColorStateList r1 = r0.getTextColors()
            r0.f4654F = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.f4654F = getTextColors();
    }
}
