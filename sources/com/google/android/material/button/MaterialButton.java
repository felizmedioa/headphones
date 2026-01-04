package com.google.android.material.button;

import I.g;
import S.C0167x0;
import Y.C;
import Y1.H;
import a0.C0213b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import b1.C0348a;
import b1.b;
import b1.c;
import b1.h;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o1.F;
import o1.M;
import t1.C0728a;
import w1.C0762i;
import w1.C0765l;
import w1.t;

public class MaterialButton extends AppCompatButton implements Checkable, t {

    /* renamed from: r  reason: collision with root package name */
    public static final int[] f4487r = {16842911};

    /* renamed from: s  reason: collision with root package name */
    public static final int[] f4488s = {16842912};

    /* renamed from: d  reason: collision with root package name */
    public final c f4489d;

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashSet f4490e;

    /* renamed from: f  reason: collision with root package name */
    public b f4491f;

    /* renamed from: g  reason: collision with root package name */
    public PorterDuff.Mode f4492g;
    public ColorStateList h;

    /* renamed from: i  reason: collision with root package name */
    public Drawable f4493i;

    /* renamed from: j  reason: collision with root package name */
    public String f4494j;

    /* renamed from: k  reason: collision with root package name */
    public int f4495k;

    /* renamed from: l  reason: collision with root package name */
    public int f4496l;

    /* renamed from: m  reason: collision with root package name */
    public int f4497m;

    /* renamed from: n  reason: collision with root package name */
    public int f4498n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4499o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f4500p;

    /* renamed from: q  reason: collision with root package name */
    public int f4501q;

    public static class a extends C0213b {
        public static final Parcelable.Creator<a> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public boolean f4502c;

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f4502c ? 1 : 0);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.f4502c = parcel.readInt() != 1 ? false : true;
        }
    }

    public MaterialButton(Context context) {
        this(context, (AttributeSet) null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (textAlignment != 4) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (gravity == 5 || gravity == 8388613) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f2 = 0.0f;
        for (int i2 = 0; i2 < lineCount; i2++) {
            f2 = Math.max(f2, getLayout().getLineWidth(i2));
        }
        return (int) Math.ceil((double) f2);
    }

    public final boolean a() {
        c cVar = this.f4489d;
        if (cVar == null || cVar.f4011o) {
            return false;
        }
        return true;
    }

    public void addOnCheckedChangeListener(C0348a aVar) {
        this.f4490e.add(aVar);
    }

    public final void b() {
        int i2 = this.f4501q;
        boolean z2 = true;
        if (!(i2 == 1 || i2 == 2)) {
            z2 = false;
        }
        if (z2) {
            C.setCompoundDrawablesRelative(this, this.f4493i, (Drawable) null, (Drawable) null, (Drawable) null);
        } else if (i2 == 3 || i2 == 4) {
            C.setCompoundDrawablesRelative(this, (Drawable) null, (Drawable) null, this.f4493i, (Drawable) null);
        } else if (i2 == 16 || i2 == 32) {
            C.setCompoundDrawablesRelative(this, (Drawable) null, this.f4493i, (Drawable) null, (Drawable) null);
        }
    }

    public final void c(boolean z2) {
        Drawable drawable = this.f4493i;
        if (drawable != null) {
            Drawable mutate = L.c.d(drawable).mutate();
            this.f4493i = mutate;
            L.c.setTintList(mutate, this.h);
            PorterDuff.Mode mode = this.f4492g;
            if (mode != null) {
                L.c.setTintMode(this.f4493i, mode);
            }
            int i2 = this.f4495k;
            if (i2 == 0) {
                i2 = this.f4493i.getIntrinsicWidth();
            }
            int i3 = this.f4495k;
            if (i3 == 0) {
                i3 = this.f4493i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f4493i;
            int i4 = this.f4496l;
            int i5 = this.f4497m;
            drawable2.setBounds(i4, i5, i2 + i4, i3 + i5);
            this.f4493i.setVisible(true, z2);
        }
        if (z2) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i6 = this.f4501q;
        if (((i6 == 1 || i6 == 2) && drawable3 != this.f4493i) || (((i6 == 3 || i6 == 4) && drawable5 != this.f4493i) || ((i6 == 16 || i6 == 32) && drawable4 != this.f4493i))) {
            b();
        }
    }

    public void clearOnCheckedChangeListeners() {
        this.f4490e.clear();
    }

    public final void d(int i2, int i3) {
        boolean z2;
        boolean z3;
        if (this.f4493i != null && getLayout() != null) {
            int i4 = this.f4501q;
            boolean z4 = true;
            if (i4 == 1 || i4 == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || i4 == 3 || i4 == 4) {
                this.f4497m = 0;
                Layout.Alignment actualTextAlignment = getActualTextAlignment();
                int i5 = this.f4501q;
                if (i5 == 1 || i5 == 3 || ((i5 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i5 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
                    this.f4496l = 0;
                    c(false);
                    return;
                }
                int i6 = this.f4495k;
                if (i6 == 0) {
                    i6 = this.f4493i.getIntrinsicWidth();
                }
                int textLayoutWidth = i2 - getTextLayoutWidth();
                Method method = C0167x0.f1675a;
                int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - i6) - this.f4498n) - getPaddingStart();
                if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
                    paddingEnd /= 2;
                }
                if (getLayoutDirection() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (this.f4501q != 4) {
                    z4 = false;
                }
                if (z3 != z4) {
                    paddingEnd = -paddingEnd;
                }
                if (this.f4496l != paddingEnd) {
                    this.f4496l = paddingEnd;
                    c(false);
                }
            } else if (i4 == 16 || i4 == 32) {
                this.f4496l = 0;
                if (i4 == 16) {
                    this.f4497m = 0;
                    c(false);
                    return;
                }
                int i7 = this.f4495k;
                if (i7 == 0) {
                    i7 = this.f4493i.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i3 - getTextHeight()) - getPaddingTop()) - i7) - this.f4498n) - getPaddingBottom()) / 2);
                if (this.f4497m != max) {
                    this.f4497m = max;
                    c(false);
                }
            }
        }
    }

    public String getA11yClassName() {
        Class cls;
        if (!TextUtils.isEmpty(this.f4494j)) {
            return this.f4494j;
        }
        c cVar = this.f4489d;
        if (cVar == null || !cVar.f4013q) {
            cls = Button.class;
        } else {
            cls = CompoundButton.class;
        }
        return cls.getName();
    }

    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f4489d.f4004g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f4493i;
    }

    public int getIconGravity() {
        return this.f4501q;
    }

    public int getIconPadding() {
        return this.f4498n;
    }

    public int getIconSize() {
        return this.f4495k;
    }

    public ColorStateList getIconTint() {
        return this.h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f4492g;
    }

    public int getInsetBottom() {
        return this.f4489d.f4003f;
    }

    public int getInsetTop() {
        return this.f4489d.f4002e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f4489d.f4008l;
        }
        return null;
    }

    public C0765l getShapeAppearanceModel() {
        if (a()) {
            return this.f4489d.f3999b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f4489d.f4007k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f4489d.h;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        if (a()) {
            return this.f4489d.f4006j;
        }
        return super.getSupportBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (a()) {
            return this.f4489d.f4005i;
        }
        return super.getSupportBackgroundTintMode();
    }

    public final boolean isChecked() {
        return this.f4499o;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            C0762i.setParentAbsoluteElevation(this, this.f4489d.b(false));
        }
    }

    public final int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        c cVar = this.f4489d;
        if (cVar != null && cVar.f4013q) {
            View.mergeDrawableStates(onCreateDrawableState, f4487r);
        }
        if (this.f4499o) {
            View.mergeDrawableStates(onCreateDrawableState, f4488s);
        }
        return onCreateDrawableState;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f4499o);
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        c cVar = this.f4489d;
        if (cVar == null || !cVar.f4013q) {
            z2 = false;
        } else {
            z2 = true;
        }
        accessibilityNodeInfo.setCheckable(z2);
        accessibilityNodeInfo.setChecked(this.f4499o);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        c cVar;
        super.onLayout(z2, i2, i3, i4, i5);
        if (Build.VERSION.SDK_INT == 21 && (cVar = this.f4489d) != null) {
            int i6 = i5 - i3;
            int i7 = i4 - i2;
            Drawable drawable = cVar.f4009m;
            if (drawable != null) {
                drawable.setBounds(cVar.f4000c, cVar.f4002e, i7 - cVar.f4001d, i6 - cVar.f4003f);
            }
        }
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f2075a);
        setChecked(aVar.f4502c);
    }

    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f4502c = this.f4499o;
        return aVar;
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public final boolean performClick() {
        if (this.f4489d.f4014r) {
            toggle();
        }
        return super.performClick();
    }

    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f4493i != null) {
            if (this.f4493i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void removeOnCheckedChangeListener(C0348a aVar) {
        this.f4490e.remove(aVar);
    }

    public void setA11yClassName(String str) {
        this.f4494j = str;
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundColor(int i2) {
        if (a()) {
            c cVar = this.f4489d;
            if (cVar.b(false) != null) {
                cVar.b(false).setTint(i2);
                return;
            }
            return;
        }
        super.setBackgroundColor(i2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            c cVar = this.f4489d;
            cVar.f4011o = true;
            ColorStateList colorStateList = cVar.f4006j;
            MaterialButton materialButton = cVar.f3998a;
            materialButton.setSupportBackgroundTintList(colorStateList);
            materialButton.setSupportBackgroundTintMode(cVar.f4005i);
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    public void setBackgroundResource(int i2) {
        Drawable drawable;
        if (i2 != 0) {
            drawable = H.q(getContext(), i2);
        } else {
            drawable = null;
        }
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z2) {
        if (a()) {
            this.f4489d.f4013q = z2;
        }
    }

    public void setChecked(boolean z2) {
        c cVar = this.f4489d;
        if (cVar != null && cVar.f4013q && isEnabled() && this.f4499o != z2) {
            this.f4499o = z2;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z3 = this.f4499o;
                if (!materialButtonToggleGroup.f4509f) {
                    materialButtonToggleGroup.b(getId(), z3);
                }
            }
            if (!this.f4500p) {
                this.f4500p = true;
                Iterator it = this.f4490e.iterator();
                if (!it.hasNext()) {
                    this.f4500p = false;
                } else {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public void setCornerRadius(int i2) {
        if (a()) {
            c cVar = this.f4489d;
            if (!cVar.f4012p || cVar.f4004g != i2) {
                cVar.f4004g = i2;
                cVar.f4012p = true;
                cVar.c(cVar.f3999b.f((float) i2));
            }
        }
    }

    public void setCornerRadiusResource(int i2) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i2));
        }
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        if (a()) {
            this.f4489d.b(false).setElevation(f2);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f4493i != drawable) {
            this.f4493i = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i2) {
        if (this.f4501q != i2) {
            this.f4501q = i2;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i2) {
        if (this.f4498n != i2) {
            this.f4498n = i2;
            setCompoundDrawablePadding(i2);
        }
    }

    public void setIconResource(int i2) {
        Drawable drawable;
        if (i2 != 0) {
            drawable = H.q(getContext(), i2);
        } else {
            drawable = null;
        }
        setIcon(drawable);
    }

    public void setIconSize(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f4495k != i2) {
            this.f4495k = i2;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.h != colorStateList) {
            this.h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f4492g != mode) {
            this.f4492g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i2) {
        setIconTint(g.c(getContext(), i2));
    }

    public void setInsetBottom(int i2) {
        this.f4489d.setInsetBottom(i2);
    }

    public void setInsetTop(int i2) {
        this.f4489d.setInsetTop(i2);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f4491f = bVar;
    }

    public void setPressed(boolean z2) {
        b bVar = this.f4491f;
        if (bVar != null) {
            ((h) bVar).onPressedChanged(this, z2);
        }
        super.setPressed(z2);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f4489d;
            if (cVar.f4008l != colorStateList) {
                cVar.f4008l = colorStateList;
                boolean z2 = c.f3996u;
                MaterialButton materialButton = cVar.f3998a;
                if (z2 && (materialButton.getBackground() instanceof RippleDrawable)) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(t1.c.a(colorStateList));
                } else if (!z2 && (materialButton.getBackground() instanceof C0728a)) {
                    ((C0728a) materialButton.getBackground()).setTintList(t1.c.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i2) {
        if (a()) {
            setRippleColor(g.c(getContext(), i2));
        }
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        if (a()) {
            this.f4489d.c(lVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z2) {
        if (a()) {
            c cVar = this.f4489d;
            cVar.f4010n = z2;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f4489d;
            if (cVar.f4007k != colorStateList) {
                cVar.f4007k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i2) {
        if (a()) {
            setStrokeColor(g.c(getContext(), i2));
        }
    }

    public void setStrokeWidth(int i2) {
        if (a()) {
            c cVar = this.f4489d;
            if (cVar.h != i2) {
                cVar.h = i2;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i2) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i2));
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f4489d;
            if (cVar.f4006j != colorStateList) {
                cVar.f4006j = colorStateList;
                if (cVar.b(false) != null) {
                    L.c.setTintList(cVar.b(false), cVar.f4006j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (a()) {
            c cVar = this.f4489d;
            if (cVar.f4005i != mode) {
                cVar.f4005i = mode;
                if (cVar.b(false) != null && cVar.f4005i != null) {
                    L.c.setTintMode(cVar.b(false), cVar.f4005i);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintMode(mode);
    }

    public void setTextAlignment(int i2) {
        super.setTextAlignment(i2);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z2) {
        this.f4489d.f4014r = z2;
    }

    public void toggle() {
        setChecked(!this.f4499o);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i2) {
        super(C1.a.a(context, attributeSet, i2, 2131821570), attributeSet, i2);
        this.f4490e = new LinkedHashSet();
        boolean z2 = false;
        this.f4499o = false;
        this.f4500p = false;
        Context context2 = getContext();
        AttributeSet attributeSet2 = attributeSet;
        int i3 = i2;
        TypedArray d3 = F.d(context2, attributeSet2, V0.a.f1794s, i3, 2131821570, new int[0]);
        this.f4498n = d3.getDimensionPixelSize(12, 0);
        int i4 = d3.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f4492g = M.d(i4, mode);
        this.h = d.s(getContext(), d3, 14);
        this.f4493i = d.w(getContext(), d3, 10);
        this.f4501q = d3.getInteger(11, 1);
        this.f4495k = d3.getDimensionPixelSize(13, 0);
        c cVar = new c(this, C0765l.b(context2, attributeSet2, i3, 2131821570).a());
        this.f4489d = cVar;
        cVar.f4000c = d3.getDimensionPixelOffset(1, 0);
        cVar.f4001d = d3.getDimensionPixelOffset(2, 0);
        cVar.f4002e = d3.getDimensionPixelOffset(3, 0);
        cVar.f4003f = d3.getDimensionPixelOffset(4, 0);
        if (d3.hasValue(8)) {
            int dimensionPixelSize = d3.getDimensionPixelSize(8, -1);
            cVar.f4004g = dimensionPixelSize;
            cVar.c(cVar.f3999b.f((float) dimensionPixelSize));
            cVar.f4012p = true;
        }
        cVar.h = d3.getDimensionPixelSize(20, 0);
        cVar.f4005i = M.d(d3.getInt(7, -1), mode);
        cVar.f4006j = d.s(getContext(), d3, 6);
        cVar.f4007k = d.s(getContext(), d3, 19);
        cVar.f4008l = d.s(getContext(), d3, 16);
        cVar.f4013q = d3.getBoolean(5, false);
        cVar.f4016t = d3.getDimensionPixelSize(9, 0);
        cVar.f4014r = d3.getBoolean(21, true);
        Method method = C0167x0.f1675a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (d3.hasValue(0)) {
            cVar.f4011o = true;
            setSupportBackgroundTintList(cVar.f4006j);
            setSupportBackgroundTintMode(cVar.f4005i);
        } else {
            cVar.e();
        }
        C0167x0.setPaddingRelative(this, paddingStart + cVar.f4000c, paddingTop + cVar.f4002e, paddingEnd + cVar.f4001d, paddingBottom + cVar.f4003f);
        d3.recycle();
        setCompoundDrawablePadding(this.f4498n);
        c(this.f4493i != null ? true : z2);
    }
}
