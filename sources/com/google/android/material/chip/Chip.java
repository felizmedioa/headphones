package com.google.android.material.chip;

import S.C0123b;
import S.C0167x0;
import T.m;
import W0.h;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.syrstore.buds3prosamsung.R;
import f1.C0415b;
import f1.C0417d;
import f1.C0418e;
import f1.C0419f;
import f1.C0422i;
import java.util.Arrays;
import n.C0584u;
import o1.C0626n;
import o1.o;
import s1.f;
import t1.c;
import w1.C0762i;
import w1.C0765l;
import w1.t;

public class Chip extends C0584u implements C0418e, t, o {

    /* renamed from: x  reason: collision with root package name */
    public static final Rect f4528x = new Rect();

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f4529y = {16842913};

    /* renamed from: z  reason: collision with root package name */
    public static final int[] f4530z = {16842911};

    /* renamed from: e  reason: collision with root package name */
    public C0419f f4531e;

    /* renamed from: f  reason: collision with root package name */
    public InsetDrawable f4532f;

    /* renamed from: g  reason: collision with root package name */
    public RippleDrawable f4533g;
    public View.OnClickListener h;

    /* renamed from: i  reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f4534i;

    /* renamed from: j  reason: collision with root package name */
    public C0626n f4535j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4536k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4537l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4538m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f4539n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4540o;

    /* renamed from: p  reason: collision with root package name */
    public int f4541p;

    /* renamed from: q  reason: collision with root package name */
    public int f4542q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f4543r;

    /* renamed from: s  reason: collision with root package name */
    public final C0417d f4544s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f4545t;

    /* renamed from: u  reason: collision with root package name */
    public final Rect f4546u;

    /* renamed from: v  reason: collision with root package name */
    public final RectF f4547v;

    /* renamed from: w  reason: collision with root package name */
    public final C0415b f4548w;

    public Chip(Context context) {
        this(context, (AttributeSet) null);
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f4547v;
        rectF.setEmpty();
        if (c() && this.h != null) {
            this.f4531e.getCloseIconTouchBounds(rectF);
        }
        return rectF;
    }

    /* access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        Rect rect = this.f4546u;
        rect.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return rect;
    }

    private f getTextAppearance() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5231l0.f6385f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.f4538m != z2) {
            this.f4538m = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.f4537l != z2) {
            this.f4537l = z2;
            refreshDrawableState();
        }
    }

    public final void b(int i2) {
        int i3;
        int i4;
        this.f4542q = i2;
        if (!this.f4540o) {
            InsetDrawable insetDrawable = this.f4532f;
            if (insetDrawable == null) {
                int[] iArr = c.f6926a;
                e();
            } else if (insetDrawable != null) {
                this.f4532f = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                int[] iArr2 = c.f6926a;
                e();
            }
        } else {
            int max = Math.max(0, i2 - ((int) this.f4531e.f5188A));
            int max2 = Math.max(0, i2 - this.f4531e.getIntrinsicWidth());
            if (max2 > 0 || max > 0) {
                if (max2 > 0) {
                    i3 = max2 / 2;
                } else {
                    i3 = 0;
                }
                if (max > 0) {
                    i4 = max / 2;
                } else {
                    i4 = 0;
                }
                if (this.f4532f != null) {
                    Rect rect = new Rect();
                    this.f4532f.getPadding(rect);
                    if (rect.top == i4 && rect.bottom == i4 && rect.left == i3 && rect.right == i3) {
                        int[] iArr3 = c.f6926a;
                        e();
                        return;
                    }
                }
                if (getMinHeight() != i2) {
                    setMinHeight(i2);
                }
                if (getMinWidth() != i2) {
                    setMinWidth(i2);
                }
                this.f4532f = new InsetDrawable(this.f4531e, i3, i4, i3, i4);
                int[] iArr4 = c.f6926a;
                e();
                return;
            }
            InsetDrawable insetDrawable2 = this.f4532f;
            if (insetDrawable2 == null) {
                int[] iArr5 = c.f6926a;
                e();
            } else if (insetDrawable2 != null) {
                this.f4532f = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                int[] iArr6 = c.f6926a;
                e();
            }
        }
    }

    public final boolean c() {
        Drawable drawable;
        C0419f fVar = this.f4531e;
        if (fVar == null) {
            return false;
        }
        Drawable drawable2 = fVar.f5207M;
        if (drawable2 != null) {
            drawable = L.c.c(drawable2);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return true;
        }
        return false;
    }

    public final void d() {
        C0419f fVar;
        if (!c() || (fVar = this.f4531e) == null || !fVar.f5206L || this.h == null) {
            C0167x0.setAccessibilityDelegate(this, (C0123b) null);
            this.f4545t = false;
            return;
        }
        C0167x0.setAccessibilityDelegate(this, this.f4544s);
        this.f4545t = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0069, code lost:
        if (r1 != Integer.MIN_VALUE) goto L_0x0072;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.f4545t
            if (r0 != 0) goto L_0x0009
            boolean r10 = super.dispatchHoverEvent(r10)
            return r10
        L_0x0009:
            f1.d r0 = r9.f4544s
            android.view.accessibility.AccessibilityManager r1 = r0.h
            boolean r2 = r1.isEnabled()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x006c
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 != 0) goto L_0x001c
            goto L_0x006c
        L_0x001c:
            int r1 = r10.getAction()
            r2 = 256(0x100, float:3.59E-43)
            r5 = 7
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r5) goto L_0x003d
            r5 = 9
            if (r1 == r5) goto L_0x003d
            r5 = 10
            if (r1 == r5) goto L_0x0030
            goto L_0x006c
        L_0x0030:
            int r1 = r0.f3967m
            if (r1 == r6) goto L_0x006c
            if (r1 != r6) goto L_0x0037
            goto L_0x0072
        L_0x0037:
            r0.f3967m = r6
            r0.p(r1, r2)
            goto L_0x0072
        L_0x003d:
            float r1 = r10.getX()
            float r5 = r10.getY()
            com.google.android.material.chip.Chip r7 = r0.f5185q
            boolean r8 = r7.c()
            if (r8 == 0) goto L_0x0059
            android.graphics.RectF r7 = r7.getCloseIconTouchBounds()
            boolean r1 = r7.contains(r1, r5)
            if (r1 == 0) goto L_0x0059
            r1 = 1
            goto L_0x005a
        L_0x0059:
            r1 = 0
        L_0x005a:
            int r5 = r0.f3967m
            if (r5 != r1) goto L_0x005f
            goto L_0x0069
        L_0x005f:
            r0.f3967m = r1
            r7 = 128(0x80, float:1.794E-43)
            r0.p(r1, r7)
            r0.p(r5, r2)
        L_0x0069:
            if (r1 == r6) goto L_0x006c
            goto L_0x0072
        L_0x006c:
            boolean r10 = super.dispatchHoverEvent(r10)
            if (r10 == 0) goto L_0x0073
        L_0x0072:
            return r4
        L_0x0073:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f4545t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        C0417d dVar = this.f4544s;
        dVar.getClass();
        int i2 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                int i4 = 0;
                                while (i2 < repeatCount && dVar.i(i3, (Rect) null)) {
                                    i2++;
                                    i4 = 1;
                                }
                                i2 = i4;
                                break;
                            }
                            break;
                        case 23:
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i5 = dVar.f3966l;
                    if (i5 != Integer.MIN_VALUE) {
                        dVar.k(i5, 16);
                    }
                    i2 = 1;
                }
            } else if (keyEvent.hasNoModifiers()) {
                i2 = dVar.i(2, (Rect) null);
            } else if (keyEvent.hasModifiers(1)) {
                i2 = dVar.i(1, (Rect) null);
            }
        }
        if (i2 == 0 || dVar.f3966l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public final void drawableStateChanged() {
        int i2;
        super.drawableStateChanged();
        C0419f fVar = this.f4531e;
        boolean z2 = false;
        if (fVar != null && C0419f.t(fVar.f5207M)) {
            C0419f fVar2 = this.f4531e;
            int isEnabled = isEnabled();
            if (this.f4539n) {
                isEnabled++;
            }
            if (this.f4538m) {
                isEnabled++;
            }
            if (this.f4537l) {
                isEnabled++;
            }
            if (isChecked()) {
                isEnabled++;
            }
            int[] iArr = new int[isEnabled];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (this.f4539n) {
                iArr[i2] = 16842908;
                i2++;
            }
            if (this.f4538m) {
                iArr[i2] = 16843623;
                i2++;
            }
            if (this.f4537l) {
                iArr[i2] = 16842919;
                i2++;
            }
            if (isChecked()) {
                iArr[i2] = 16842913;
            }
            if (!Arrays.equals(fVar2.f5247z0, iArr)) {
                fVar2.f5247z0 = iArr;
                if (fVar2.y()) {
                    z2 = fVar2.v(fVar2.getState(), iArr);
                }
            }
        }
        if (z2) {
            invalidate();
        }
    }

    public final void e() {
        this.f4533g = new RippleDrawable(c.a(this.f4531e.f5196E), getBackgroundDrawable(), (Drawable) null);
        this.f4531e.setUseCompatRipple(false);
        C0167x0.setBackground(this, this.f4533g);
        f();
    }

    public final void f() {
        C0419f fVar;
        if (!TextUtils.isEmpty(getText()) && (fVar = this.f4531e) != null) {
            int q2 = (int) (fVar.q() + fVar.f5224e0 + fVar.f5221b0);
            C0419f fVar2 = this.f4531e;
            int p2 = (int) (fVar2.p() + fVar2.f5217X + fVar2.f5220a0);
            if (this.f4532f != null) {
                Rect rect = new Rect();
                this.f4532f.getPadding(rect);
                p2 += rect.left;
                q2 += rect.right;
            }
            C0167x0.setPaddingRelative(this, p2, getPaddingTop(), q2, getPaddingBottom());
        }
    }

    public final void g() {
        TextPaint paint = getPaint();
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            paint.drawableState = fVar.getState();
        }
        f textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.updateDrawState(getContext(), paint, this.f4548w);
        }
    }

    public CharSequence getAccessibilityClassName() {
        boolean z2;
        if (!TextUtils.isEmpty(this.f4543r)) {
            return this.f4543r;
        }
        C0419f fVar = this.f4531e;
        if (fVar == null || !fVar.f5211R) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            ViewParent parent = getParent();
            if (!(parent instanceof C0422i) || !((C0422i) parent).h.f6404d) {
                return "android.widget.Button";
            }
            return "android.widget.RadioButton";
        } else if (isClickable()) {
            return "android.widget.Button";
        } else {
            return "android.view.View";
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f4532f;
        if (insetDrawable == null) {
            return this.f4531e;
        }
        return insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5213T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5214U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5246z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return Math.max(0.0f, fVar.r());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f4531e;
    }

    public float getChipEndPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5224e0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        C0419f fVar = this.f4531e;
        if (fVar == null || (drawable = fVar.f5202H) == null) {
            return null;
        }
        return L.c.c(drawable);
    }

    public float getChipIconSize() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5204J;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5203I;
        }
        return null;
    }

    public float getChipMinHeight() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5188A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5217X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5192C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5194D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        C0419f fVar = this.f4531e;
        if (fVar == null || (drawable = fVar.f5207M) == null) {
            return null;
        }
        return L.c.c(drawable);
    }

    public CharSequence getCloseIconContentDescription() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5210Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5223d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5209P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5222c0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5208O;
        }
        return null;
    }

    public TextUtils.TruncateAt getEllipsize() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5195D0;
        }
        return null;
    }

    public void getFocusedRect(Rect rect) {
        if (this.f4545t) {
            C0417d dVar = this.f4544s;
            if (dVar.f3966l == 1 || dVar.f3965k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public h getHideMotionSpec() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5216W;
        }
        return null;
    }

    public float getIconEndPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5219Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5218Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5196E;
        }
        return null;
    }

    public C0765l getShapeAppearanceModel() {
        return this.f4531e.f7319a.f7341a;
    }

    public h getShowMotionSpec() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5215V;
        }
        return null;
    }

    public float getTextEndPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5221b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            return fVar.f5220a0;
        }
        return 0.0f;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0762i.setParentAbsoluteElevation(this, this.f4531e);
    }

    public void onChipDrawableSizeChange() {
        b(this.f4542q);
        requestLayout();
        invalidateOutline();
    }

    public final int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f4529y);
        }
        C0419f fVar = this.f4531e;
        if (fVar != null && fVar.f5211R) {
            View.mergeDrawableStates(onCreateDrawableState, f4530z);
        }
        return onCreateDrawableState;
    }

    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        super.onFocusChanged(z2, i2, rect);
        if (this.f4545t) {
            this.f4544s.onFocusChanged(z2, i2, rect);
        }
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z2;
        int i2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        C0419f fVar = this.f4531e;
        int i3 = 0;
        if (fVar == null || !fVar.f5211R) {
            z2 = false;
        } else {
            z2 = true;
        }
        accessibilityNodeInfo.setCheckable(z2);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof C0422i) {
            C0422i iVar = (C0422i) getParent();
            T.h hVar = new T.h(accessibilityNodeInfo);
            int i4 = -1;
            if (iVar.f6486c) {
                i2 = 0;
                while (true) {
                    if (i3 >= iVar.getChildCount()) {
                        break;
                    }
                    View childAt = iVar.getChildAt(i3);
                    if ((childAt instanceof Chip) && iVar.getChildAt(i3).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        }
                        i2++;
                    }
                    i3++;
                }
            }
            i2 = -1;
            Object tag = getTag(R.id.row_index_key);
            if (tag instanceof Integer) {
                i4 = ((Integer) tag).intValue();
            }
            hVar.setCollectionItemInfo(m.a(isChecked(), i4, 1, i2, 1));
        }
    }

    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i2) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return super.onResolvePointerIcon(motionEvent, i2);
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    @TargetApi(17)
    public void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        if (this.f4541p != i2) {
            this.f4541p = i2;
            f();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        if (r0 != 3) goto L_0x0050;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x005b A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x004a
            if (r0 == r3) goto L_0x002c
            r4 = 2
            if (r0 == r4) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0045
            goto L_0x0050
        L_0x0021:
            boolean r0 = r5.f4537l
            if (r0 == 0) goto L_0x0050
            if (r1 != 0) goto L_0x002a
            r5.setCloseIconPressed(r2)
        L_0x002a:
            r0 = 1
            goto L_0x0051
        L_0x002c:
            boolean r0 = r5.f4537l
            if (r0 == 0) goto L_0x0045
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.h
            if (r0 == 0) goto L_0x003a
            r0.onClick(r5)
        L_0x003a:
            boolean r0 = r5.f4545t
            if (r0 == 0) goto L_0x0043
            f1.d r0 = r5.f4544s
            r0.p(r3, r3)
        L_0x0043:
            r0 = 1
            goto L_0x0046
        L_0x0045:
            r0 = 0
        L_0x0046:
            r5.setCloseIconPressed(r2)
            goto L_0x0051
        L_0x004a:
            if (r1 == 0) goto L_0x0050
            r5.setCloseIconPressed(r3)
            goto L_0x002a
        L_0x0050:
            r0 = 0
        L_0x0051:
            if (r0 != 0) goto L_0x005b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            return r2
        L_0x005b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f4543r = charSequence;
    }

    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4533g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundColor(int i2) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4533g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundResource(int i2) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckable(z2);
        }
    }

    public void setCheckableResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckableResource(i2);
        }
    }

    public void setChecked(boolean z2) {
        C0419f fVar = this.f4531e;
        if (fVar == null) {
            this.f4536k = z2;
        } else if (fVar.f5211R) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckedIcon(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i2) {
        setCheckedIconVisible(i2);
    }

    public void setCheckedIconResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckedIconResource(i2);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckedIconTint(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckedIconTintResource(i2);
        }
    }

    public void setCheckedIconVisible(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckedIconVisible(i2);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipBackgroundColor(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipBackgroundColorResource(i2);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipCornerRadius(f2);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipCornerRadiusResource(i2);
        }
    }

    public void setChipDrawable(C0419f fVar) {
        C0419f fVar2 = this.f4531e;
        if (fVar2 != fVar) {
            if (fVar2 != null) {
                fVar2.setDelegate((C0418e) null);
            }
            this.f4531e = fVar;
            fVar.f5197E0 = false;
            fVar.setDelegate(this);
            b(this.f4542q);
        }
    }

    public void setChipEndPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipEndPadding(f2);
        }
    }

    public void setChipEndPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipEndPaddingResource(i2);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIcon(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i2) {
        setChipIconVisible(i2);
    }

    public void setChipIconResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIconResource(i2);
        }
    }

    public void setChipIconSize(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIconSize(f2);
        }
    }

    public void setChipIconSizeResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIconSizeResource(i2);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIconTint(colorStateList);
        }
    }

    public void setChipIconTintResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIconTintResource(i2);
        }
    }

    public void setChipIconVisible(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIconVisible(i2);
        }
    }

    public void setChipMinHeight(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipMinHeight(f2);
        }
    }

    public void setChipMinHeightResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipMinHeightResource(i2);
        }
    }

    public void setChipStartPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipStartPadding(f2);
        }
    }

    public void setChipStartPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipStartPaddingResource(i2);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipStrokeColor(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipStrokeColorResource(i2);
        }
    }

    public void setChipStrokeWidth(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipStrokeWidth(f2);
        }
    }

    public void setChipStrokeWidthResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipStrokeWidthResource(i2);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i2) {
        setText(getResources().getString(i2));
    }

    public void setCloseIcon(Drawable drawable) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIcon(drawable);
        }
        d();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconContentDescription(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i2) {
        setCloseIconVisible(i2);
    }

    public void setCloseIconEndPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconEndPadding(f2);
        }
    }

    public void setCloseIconEndPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconEndPaddingResource(i2);
        }
    }

    public void setCloseIconResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconResource(i2);
        }
        d();
    }

    public void setCloseIconSize(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconSize(f2);
        }
    }

    public void setCloseIconSizeResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconSizeResource(i2);
        }
    }

    public void setCloseIconStartPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconStartPadding(f2);
        }
    }

    public void setCloseIconStartPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconStartPaddingResource(i2);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconTint(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconTintResource(i2);
        }
    }

    public void setCloseIconVisible(int i2) {
        setCloseIconVisible(getResources().getBoolean(i2));
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setElevation(f2);
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f4531e != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                C0419f fVar = this.f4531e;
                if (fVar != null) {
                    fVar.setEllipsize(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.f4540o = z2;
        b(this.f4542q);
    }

    public void setGravity(int i2) {
        if (i2 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i2);
        }
    }

    public void setHideMotionSpec(h hVar) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setHideMotionSpec(hVar);
        }
    }

    public void setHideMotionSpecResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setHideMotionSpecResource(i2);
        }
    }

    public void setIconEndPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setIconEndPadding(f2);
        }
    }

    public void setIconEndPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setIconEndPaddingResource(i2);
        }
    }

    public void setIconStartPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setIconStartPadding(f2);
        }
    }

    public void setIconStartPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setIconStartPaddingResource(i2);
        }
    }

    public void setInternalOnCheckedChangeListener(C0626n nVar) {
        this.f4535j = nVar;
    }

    public void setLayoutDirection(int i2) {
        if (this.f4531e != null) {
            super.setLayoutDirection(i2);
        }
    }

    public void setLines(int i2) {
        if (i2 <= 1) {
            super.setLines(i2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxLines(int i2) {
        if (i2 <= 1) {
            super.setMaxLines(i2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxWidth(int i2) {
        super.setMaxWidth(i2);
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setMaxWidth(i2);
        }
    }

    public void setMinLines(int i2) {
        if (i2 <= 1) {
            super.setMinLines(i2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f4534i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
        d();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setRippleColor(colorStateList);
        }
        if (!this.f4531e.f5189A0) {
            e();
        }
    }

    public void setRippleColorResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setRippleColorResource(i2);
            if (!this.f4531e.f5189A0) {
                e();
            }
        }
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        this.f4531e.setShapeAppearanceModel(lVar);
    }

    public void setShowMotionSpec(h hVar) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setShowMotionSpec(hVar);
        }
    }

    public void setShowMotionSpecResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setShowMotionSpecResource(i2);
        }
    }

    public void setSingleLine(boolean z2) {
        if (z2) {
            super.setSingleLine(z2);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence charSequence2;
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            if (fVar.f5197E0) {
                charSequence2 = null;
            } else {
                charSequence2 = charSequence;
            }
            super.setText(charSequence2, bufferType);
            C0419f fVar2 = this.f4531e;
            if (fVar2 != null) {
                fVar2.setText(charSequence);
            }
        }
    }

    public void setTextAppearance(f fVar) {
        C0419f fVar2 = this.f4531e;
        if (fVar2 != null) {
            fVar2.setTextAppearance(fVar);
        }
        g();
    }

    public void setTextAppearanceResource(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public void setTextEndPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setTextEndPadding(f2);
        }
    }

    public void setTextEndPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setTextEndPaddingResource(i2);
        }
    }

    public void setTextSize(int i2, float f2) {
        super.setTextSize(i2, f2);
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setTextSize(TypedValue.applyDimension(i2, f2, getResources().getDisplayMetrics()));
        }
        g();
    }

    public void setTextStartPadding(float f2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setTextStartPadding(f2);
        }
    }

    public void setTextStartPaddingResource(int i2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setTextStartPaddingResource(i2);
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCloseIconVisible(z2);
        }
        d();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x010d, code lost:
        r6 = r1.getResourceId(0, 0);
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Chip(android.content.Context r19, android.util.AttributeSet r20, int r21) {
        /*
            r18 = this;
            r0 = r18
            r2 = r20
            r4 = r21
            r1 = 2131821584(0x7f110410, float:1.9275915E38)
            r3 = r19
            android.content.Context r1 = C1.a.a(r3, r2, r4, r1)
            r0.<init>(r1, r2, r4)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f4546u = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f4547v = r1
            f1.b r1 = new f1.b
            r1.<init>(r0)
            r0.f4548w = r1
            android.content.Context r7 = r0.getContext()
            r8 = 1
            r9 = 8388627(0x800013, float:1.175497E-38)
            if (r2 != 0) goto L_0x0032
            goto L_0x0092
        L_0x0032:
            java.lang.String r1 = "background"
            java.lang.String r3 = "http://schemas.android.com/apk/res/android"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            java.lang.String r5 = "Chip"
            if (r1 == 0) goto L_0x0043
            java.lang.String r1 = "Do not set the background; Chip manages its own background drawable."
            android.util.Log.w(r5, r1)
        L_0x0043:
            java.lang.String r1 = "drawableLeft"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            if (r1 != 0) goto L_0x0366
            java.lang.String r1 = "drawableStart"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            if (r1 != 0) goto L_0x035e
            java.lang.String r1 = "drawableEnd"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            java.lang.String r6 = "Please set end drawable using R.attr#closeIcon."
            if (r1 != 0) goto L_0x0358
            java.lang.String r1 = "drawableRight"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            if (r1 != 0) goto L_0x0352
            java.lang.String r1 = "singleLine"
            boolean r1 = r2.getAttributeBooleanValue(r3, r1, r8)
            if (r1 == 0) goto L_0x034a
            java.lang.String r1 = "lines"
            int r1 = r2.getAttributeIntValue(r3, r1, r8)
            if (r1 != r8) goto L_0x034a
            java.lang.String r1 = "minLines"
            int r1 = r2.getAttributeIntValue(r3, r1, r8)
            if (r1 != r8) goto L_0x034a
            java.lang.String r1 = "maxLines"
            int r1 = r2.getAttributeIntValue(r3, r1, r8)
            if (r1 != r8) goto L_0x034a
            java.lang.String r1 = "gravity"
            int r1 = r2.getAttributeIntValue(r3, r1, r9)
            if (r1 == r9) goto L_0x0092
            java.lang.String r1 = "Chip text must be vertically center and start aligned"
            android.util.Log.w(r5, r1)
        L_0x0092:
            f1.f r10 = new f1.f
            r10.<init>(r7, r2, r4)
            int[] r3 = V0.a.f1783g
            r11 = 0
            int[] r6 = new int[r11]
            android.content.Context r1 = r10.f5225f0
            r5 = 2131821584(0x7f110410, float:1.9275915E38)
            android.content.res.TypedArray r1 = o1.F.d(r1, r2, r3, r4, r5, r6)
            r12 = 37
            boolean r5 = r1.hasValue(r12)
            r10.f5201G0 = r5
            android.content.Context r5 = r10.f5225f0
            r6 = 24
            android.content.res.ColorStateList r6 = com.bumptech.glide.d.s(r5, r1, r6)
            android.content.res.ColorStateList r13 = r10.f5244y
            if (r13 == r6) goto L_0x00c2
            r10.f5244y = r6
            int[] r6 = r10.getState()
            r10.onStateChange(r6)
        L_0x00c2:
            r6 = 11
            android.content.res.ColorStateList r6 = com.bumptech.glide.d.s(r5, r1, r6)
            r10.setChipBackgroundColor(r6)
            r6 = 19
            r13 = 0
            float r6 = r1.getDimension(r6, r13)
            r10.setChipMinHeight(r6)
            r6 = 12
            boolean r14 = r1.hasValue(r6)
            if (r14 == 0) goto L_0x00e4
            float r6 = r1.getDimension(r6, r13)
            r10.setChipCornerRadius(r6)
        L_0x00e4:
            r6 = 22
            android.content.res.ColorStateList r6 = com.bumptech.glide.d.s(r5, r1, r6)
            r10.setChipStrokeColor(r6)
            r14 = 23
            float r6 = r1.getDimension(r14, r13)
            r10.setChipStrokeWidth(r6)
            r6 = 36
            android.content.res.ColorStateList r6 = com.bumptech.glide.d.s(r5, r1, r6)
            r10.setRippleColor(r6)
            r6 = 5
            java.lang.CharSequence r6 = r1.getText(r6)
            r10.setText(r6)
            boolean r6 = r1.hasValue(r11)
            if (r6 == 0) goto L_0x0119
            int r6 = r1.getResourceId(r11, r11)
            if (r6 == 0) goto L_0x0119
            s1.f r15 = new s1.f
            r15.<init>(r5, r6)
            goto L_0x011a
        L_0x0119:
            r15 = 0
        L_0x011a:
            float r6 = r15.f6895k
            float r6 = r1.getDimension(r8, r6)
            r15.setTextSize(r6)
            int r6 = android.os.Build.VERSION.SDK_INT
            r9 = 2
            if (r6 >= r14) goto L_0x012f
            android.content.res.ColorStateList r12 = com.bumptech.glide.d.s(r5, r1, r9)
            r15.setTextColor(r12)
        L_0x012f:
            r10.setTextAppearance(r15)
            r12 = 3
            int r15 = r1.getInt(r12, r11)
            if (r15 == r8) goto L_0x014a
            if (r15 == r9) goto L_0x0144
            if (r15 == r12) goto L_0x013e
            goto L_0x014f
        L_0x013e:
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.END
            r10.setEllipsize(r12)
            goto L_0x014f
        L_0x0144:
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.MIDDLE
            r10.setEllipsize(r12)
            goto L_0x014f
        L_0x014a:
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.START
            r10.setEllipsize(r12)
        L_0x014f:
            r12 = 18
            boolean r12 = r1.getBoolean(r12, r11)
            r10.setChipIconVisible((boolean) r12)
            java.lang.String r12 = "http://schemas.android.com/apk/res-auto"
            if (r2 == 0) goto L_0x0175
            java.lang.String r15 = "chipIconEnabled"
            java.lang.String r15 = r2.getAttributeValue(r12, r15)
            if (r15 == 0) goto L_0x0175
            java.lang.String r15 = "chipIconVisible"
            java.lang.String r15 = r2.getAttributeValue(r12, r15)
            if (r15 != 0) goto L_0x0175
            r15 = 15
            boolean r15 = r1.getBoolean(r15, r11)
            r10.setChipIconVisible((boolean) r15)
        L_0x0175:
            r15 = 14
            android.graphics.drawable.Drawable r15 = com.bumptech.glide.d.w(r5, r1, r15)
            r10.setChipIcon(r15)
            r15 = 17
            boolean r16 = r1.hasValue(r15)
            if (r16 == 0) goto L_0x018d
            android.content.res.ColorStateList r15 = com.bumptech.glide.d.s(r5, r1, r15)
            r10.setChipIconTint(r15)
        L_0x018d:
            r15 = 16
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r9 = r1.getDimension(r15, r9)
            r10.setChipIconSize(r9)
            r9 = 31
            boolean r9 = r1.getBoolean(r9, r11)
            r10.setCloseIconVisible((boolean) r9)
            if (r2 == 0) goto L_0x01bc
            java.lang.String r9 = "closeIconEnabled"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 == 0) goto L_0x01bc
            java.lang.String r9 = "closeIconVisible"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 != 0) goto L_0x01bc
            r9 = 26
            boolean r9 = r1.getBoolean(r9, r11)
            r10.setCloseIconVisible((boolean) r9)
        L_0x01bc:
            r9 = 25
            android.graphics.drawable.Drawable r9 = com.bumptech.glide.d.w(r5, r1, r9)
            r10.setCloseIcon(r9)
            r9 = 30
            android.content.res.ColorStateList r9 = com.bumptech.glide.d.s(r5, r1, r9)
            r10.setCloseIconTint(r9)
            r9 = 28
            float r9 = r1.getDimension(r9, r13)
            r10.setCloseIconSize(r9)
            r9 = 6
            boolean r9 = r1.getBoolean(r9, r11)
            r10.setCheckable(r9)
            r9 = 10
            boolean r9 = r1.getBoolean(r9, r11)
            r10.setCheckedIconVisible((boolean) r9)
            if (r2 == 0) goto L_0x0203
            java.lang.String r9 = "checkedIconEnabled"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 == 0) goto L_0x0203
            java.lang.String r9 = "checkedIconVisible"
            java.lang.String r9 = r2.getAttributeValue(r12, r9)
            if (r9 != 0) goto L_0x0203
            r9 = 8
            boolean r9 = r1.getBoolean(r9, r11)
            r10.setCheckedIconVisible((boolean) r9)
        L_0x0203:
            r9 = 7
            android.graphics.drawable.Drawable r9 = com.bumptech.glide.d.w(r5, r1, r9)
            r10.setCheckedIcon(r9)
            r9 = 9
            boolean r12 = r1.hasValue(r9)
            if (r12 == 0) goto L_0x021a
            android.content.res.ColorStateList r9 = com.bumptech.glide.d.s(r5, r1, r9)
            r10.setCheckedIconTint(r9)
        L_0x021a:
            r9 = 39
            W0.h r9 = W0.h.a(r5, r1, r9)
            r10.setShowMotionSpec(r9)
            r9 = 33
            W0.h r5 = W0.h.a(r5, r1, r9)
            r10.setHideMotionSpec(r5)
            r5 = 21
            float r5 = r1.getDimension(r5, r13)
            r10.setChipStartPadding(r5)
            r5 = 35
            float r5 = r1.getDimension(r5, r13)
            r10.setIconStartPadding(r5)
            r5 = 34
            float r5 = r1.getDimension(r5, r13)
            r10.setIconEndPadding(r5)
            r5 = 41
            float r5 = r1.getDimension(r5, r13)
            r10.setTextStartPadding(r5)
            r5 = 40
            float r5 = r1.getDimension(r5, r13)
            r10.setTextEndPadding(r5)
            r5 = 29
            float r5 = r1.getDimension(r5, r13)
            r10.setCloseIconStartPadding(r5)
            r5 = 27
            float r5 = r1.getDimension(r5, r13)
            r10.setCloseIconEndPadding(r5)
            r5 = 13
            float r5 = r1.getDimension(r5, r13)
            r10.setChipEndPadding(r5)
            r5 = 4
            r9 = 2147483647(0x7fffffff, float:NaN)
            int r5 = r1.getDimensionPixelSize(r5, r9)
            r10.setMaxWidth(r5)
            r1.recycle()
            r1 = r6
            int[] r6 = new int[r11]
            r5 = 2131821584(0x7f110410, float:1.9275915E38)
            o1.F.a(r7, r2, r4, r5)
            r17 = r7
            r7 = r1
            r1 = r17
            o1.F.b(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r5 = r1.obtainStyledAttributes(r2, r3, r4, r5)
            r6 = 32
            boolean r6 = r5.getBoolean(r6, r11)
            r0.f4540o = r6
            android.content.Context r6 = r0.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r9 = 48
            float r9 = (float) r9
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            float r6 = android.util.TypedValue.applyDimension(r8, r9, r6)
            double r12 = (double) r6
            double r12 = java.lang.Math.ceil(r12)
            float r6 = (float) r12
            r9 = 20
            float r6 = r5.getDimension(r9, r6)
            double r12 = (double) r6
            double r12 = java.lang.Math.ceil(r12)
            int r6 = (int) r12
            r0.f4542q = r6
            r5.recycle()
            r0.setChipDrawable(r10)
            java.lang.reflect.Method r5 = S.C0167x0.f1675a
            float r5 = S.C0144l0.i(r0)
            r10.setElevation(r5)
            int[] r6 = new int[r11]
            r5 = 2131821584(0x7f110410, float:1.9275915E38)
            o1.F.a(r1, r2, r4, r5)
            o1.F.b(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r2, r3, r4, r5)
            if (r7 >= r14) goto L_0x02ee
            r3 = 2
            android.content.res.ColorStateList r1 = com.bumptech.glide.d.s(r1, r2, r3)
            r0.setTextColor(r1)
        L_0x02ee:
            r1 = 37
            boolean r1 = r2.hasValue(r1)
            r2.recycle()
            f1.d r2 = new f1.d
            r2.<init>(r0, r0)
            r0.f4544s = r2
            r0.d()
            if (r1 != 0) goto L_0x030b
            f1.c r1 = new f1.c
            r1.<init>(r0)
            r0.setOutlineProvider(r1)
        L_0x030b:
            boolean r1 = r0.f4536k
            r0.setChecked(r1)
            java.lang.CharSequence r1 = r10.f5198F
            r0.setText(r1)
            android.text.TextUtils$TruncateAt r1 = r10.f5195D0
            r0.setEllipsize(r1)
            r0.g()
            f1.f r1 = r0.f4531e
            boolean r1 = r1.f5197E0
            if (r1 != 0) goto L_0x0329
            r0.setLines(r8)
            r0.setHorizontallyScrolling(r8)
        L_0x0329:
            r1 = 8388627(0x800013, float:1.175497E-38)
            r0.setGravity(r1)
            r0.f()
            boolean r1 = r0.f4540o
            if (r1 == 0) goto L_0x033b
            int r1 = r0.f4542q
            r0.setMinHeight(r1)
        L_0x033b:
            int r1 = r0.getLayoutDirection()
            r0.f4541p = r1
            f1.a r1 = new f1.a
            r1.<init>(r0)
            super.setOnCheckedChangeListener(r1)
            return
        L_0x034a:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Chip does not support multi-line text"
            r1.<init>(r2)
            throw r1
        L_0x0352:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>(r6)
            throw r1
        L_0x0358:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>(r6)
            throw r1
        L_0x035e:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Please set start drawable using R.attr#chipIcon."
            r1.<init>(r2)
            throw r1
        L_0x0366:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Please set left drawable using R.attr#chipIcon."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCheckedIconVisible(boolean z2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setCheckedIconVisible(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setChipIconVisible(z2);
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setTextAppearanceResource(i2);
        }
        g();
    }

    public void setTextAppearance(int i2) {
        super.setTextAppearance(i2);
        C0419f fVar = this.f4531e;
        if (fVar != null) {
            fVar.setTextAppearanceResource(i2);
        }
        g();
    }
}
