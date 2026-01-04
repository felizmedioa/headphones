package c1;

import C1.a;
import I.g;
import L.c;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import o1.F;
import w1.C0761h;
import w1.C0762i;
import w1.C0765l;
import w1.t;

public class b extends CardView implements Checkable, t {

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f4071n = {16842911};

    /* renamed from: o  reason: collision with root package name */
    public static final int[] f4072o = {16842912};

    /* renamed from: p  reason: collision with root package name */
    public static final int[] f4073p = {R.attr.state_dragged};

    /* renamed from: j  reason: collision with root package name */
    public final d f4074j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f4075k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4076l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4077m;

    public b(Context context) {
        this(context, (AttributeSet) null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f4074j.f4082c.getBounds());
        return rectF;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r8.f4074j;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r8 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 <= r1) goto L_0x002a
            c1.d r0 = r8.f4074j
            android.graphics.drawable.RippleDrawable r1 = r0.f4093o
            if (r1 == 0) goto L_0x002a
            android.graphics.Rect r1 = r1.getBounds()
            int r2 = r1.bottom
            android.graphics.drawable.RippleDrawable r3 = r0.f4093o
            int r4 = r1.left
            int r5 = r1.top
            int r6 = r1.right
            int r7 = r2 + -1
            r3.setBounds(r4, r5, r6, r7)
            android.graphics.drawable.RippleDrawable r0 = r0.f4093o
            int r3 = r1.left
            int r4 = r1.top
            int r1 = r1.right
            r0.setBounds(r3, r4, r1, r2)
        L_0x002a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.b.e():void");
    }

    public final void f(int i2, int i3, int i4, int i5) {
        super.setContentPadding(i2, i3, i4, i5);
    }

    public ColorStateList getCardBackgroundColor() {
        return this.f4074j.f4082c.f7319a.f7343c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f4074j.f4083d.f7319a.f7343c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f4074j.f4088j;
    }

    public int getCheckedIconGravity() {
        return this.f4074j.f4086g;
    }

    public int getCheckedIconMargin() {
        return this.f4074j.f4084e;
    }

    public int getCheckedIconSize() {
        return this.f4074j.f4085f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f4074j.f4090l;
    }

    public int getContentPaddingBottom() {
        return this.f4074j.f4081b.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f4074j.f4081b.left;
    }

    public int getContentPaddingRight() {
        return this.f4074j.f4081b.right;
    }

    public int getContentPaddingTop() {
        return this.f4074j.f4081b.top;
    }

    public float getProgress() {
        return this.f4074j.f4082c.f7319a.f7349j;
    }

    public float getRadius() {
        return this.f4074j.f4082c.i();
    }

    public ColorStateList getRippleColor() {
        return this.f4074j.f4089k;
    }

    public C0765l getShapeAppearanceModel() {
        return this.f4074j.f4091m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f4074j.f4092n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f4074j.f4092n;
    }

    public int getStrokeWidth() {
        return this.f4074j.h;
    }

    public final boolean isChecked() {
        return this.f4076l;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d dVar = this.f4074j;
        dVar.j();
        C0762i.setParentAbsoluteElevation(this, dVar.f4082c);
    }

    public final int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 3);
        d dVar = this.f4074j;
        if (dVar != null && dVar.f4097s) {
            View.mergeDrawableStates(onCreateDrawableState, f4071n);
        }
        if (this.f4076l) {
            View.mergeDrawableStates(onCreateDrawableState, f4072o);
        }
        if (this.f4077m) {
            View.mergeDrawableStates(onCreateDrawableState, f4073p);
        }
        return onCreateDrawableState;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f4076l);
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        d dVar = this.f4074j;
        if (dVar == null || !dVar.f4097s) {
            z2 = false;
        } else {
            z2 = true;
        }
        accessibilityNodeInfo.setCheckable(z2);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f4076l);
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f4074j.e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f4075k) {
            d dVar = this.f4074j;
            if (!dVar.f4096r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                dVar.f4096r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f4074j.f4082c.setFillColor(colorStateList);
    }

    public void setCardElevation(float f2) {
        super.setCardElevation(f2);
        d dVar = this.f4074j;
        dVar.f4082c.setElevation(dVar.f4080a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        C0761h hVar = this.f4074j.f4083d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVar.setFillColor(colorStateList);
    }

    public void setCheckable(boolean z2) {
        this.f4074j.f4097s = z2;
    }

    public void setChecked(boolean z2) {
        if (this.f4076l != z2) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f4074j.f(drawable);
    }

    public void setCheckedIconGravity(int i2) {
        d dVar = this.f4074j;
        if (dVar.f4086g != i2) {
            dVar.f4086g = i2;
            b bVar = dVar.f4080a;
            dVar.e(bVar.getMeasuredWidth(), bVar.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i2) {
        this.f4074j.f4084e = i2;
    }

    public void setCheckedIconMarginResource(int i2) {
        if (i2 != -1) {
            this.f4074j.f4084e = getResources().getDimensionPixelSize(i2);
        }
    }

    public void setCheckedIconResource(int i2) {
        this.f4074j.f(H.q(getContext(), i2));
    }

    public void setCheckedIconSize(int i2) {
        this.f4074j.f4085f = i2;
    }

    public void setCheckedIconSizeResource(int i2) {
        if (i2 != 0) {
            this.f4074j.f4085f = getResources().getDimensionPixelSize(i2);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f4074j;
        dVar.f4090l = colorStateList;
        Drawable drawable = dVar.f4088j;
        if (drawable != null) {
            c.setTintList(drawable, colorStateList);
        }
    }

    public void setClickable(boolean z2) {
        super.setClickable(z2);
        d dVar = this.f4074j;
        if (dVar != null) {
            dVar.j();
        }
    }

    public void setContentPadding(int i2, int i3, int i4, int i5) {
        d dVar = this.f4074j;
        dVar.f4081b.set(i2, i3, i4, i5);
        dVar.k();
    }

    public void setDragged(boolean z2) {
        if (this.f4077m != z2) {
            this.f4077m = z2;
            refreshDrawableState();
            e();
            invalidate();
        }
    }

    public void setMaxCardElevation(float f2) {
        super.setMaxCardElevation(f2);
        this.f4074j.l();
    }

    public void setPreventCornerOverlap(boolean z2) {
        super.setPreventCornerOverlap(z2);
        d dVar = this.f4074j;
        dVar.l();
        dVar.k();
    }

    public void setProgress(float f2) {
        d dVar = this.f4074j;
        dVar.f4082c.setInterpolation(f2);
        C0761h hVar = dVar.f4083d;
        if (hVar != null) {
            hVar.setInterpolation(f2);
        }
        C0761h hVar2 = dVar.f4095q;
        if (hVar2 != null) {
            hVar2.setInterpolation(f2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002f, code lost:
        if (r3.f7319a.f7341a.e(r3.g()) == false) goto L_0x0031;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x003a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setRadius(float r3) {
        /*
            r2 = this;
            super.setRadius(r3)
            c1.d r0 = r2.f4074j
            w1.l r1 = r0.f4091m
            w1.l r3 = r1.f(r3)
            r0.g(r3)
            android.graphics.drawable.Drawable r3 = r0.f4087i
            r3.invalidateSelf()
            boolean r3 = r0.h()
            if (r3 != 0) goto L_0x0031
            c1.b r3 = r0.f4080a
            boolean r3 = r3.getPreventCornerOverlap()
            if (r3 == 0) goto L_0x0034
            w1.h r3 = r0.f4082c
            w1.h$a r1 = r3.f7319a
            w1.l r1 = r1.f7341a
            android.graphics.RectF r3 = r3.g()
            boolean r3 = r1.e(r3)
            if (r3 != 0) goto L_0x0034
        L_0x0031:
            r0.k()
        L_0x0034:
            boolean r3 = r0.h()
            if (r3 == 0) goto L_0x003d
            r0.l()
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.b.setRadius(float):void");
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f4074j;
        dVar.f4089k = colorStateList;
        int[] iArr = t1.c.f6926a;
        RippleDrawable rippleDrawable = dVar.f4093o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i2) {
        ColorStateList c3 = g.c(getContext(), i2);
        d dVar = this.f4074j;
        dVar.f4089k = c3;
        int[] iArr = t1.c.f6926a;
        RippleDrawable rippleDrawable = dVar.f4093o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(c3);
        }
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        setClipToOutline(lVar.e(getBoundsAsRectF()));
        this.f4074j.g(lVar);
    }

    public void setStrokeColor(int i2) {
        setStrokeColor(ColorStateList.valueOf(i2));
    }

    public void setStrokeWidth(int i2) {
        d dVar = this.f4074j;
        if (i2 != dVar.h) {
            dVar.h = i2;
            dVar.f4083d.setStroke((float) i2, dVar.f4092n);
        }
        invalidate();
    }

    public void setUseCompatPadding(boolean z2) {
        super.setUseCompatPadding(z2);
        d dVar = this.f4074j;
        dVar.l();
        dVar.k();
    }

    public void toggle() {
        d dVar = this.f4074j;
        if (dVar != null && dVar.f4097s && isEnabled()) {
            this.f4076l = !this.f4076l;
            refreshDrawableState();
            e();
            dVar.setChecked(this.f4076l, true);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialCardViewStyle);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f4074j;
        if (dVar.f4092n != colorStateList) {
            dVar.f4092n = colorStateList;
            dVar.f4083d.setStroke((float) dVar.h, colorStateList);
        }
        invalidate();
    }

    public b(Context context, AttributeSet attributeSet, int i2) {
        super(a.a(context, attributeSet, i2, 2131821582), attributeSet, i2);
        this.f4076l = false;
        this.f4077m = false;
        this.f4075k = true;
        AttributeSet attributeSet2 = attributeSet;
        int i3 = i2;
        TypedArray d3 = F.d(getContext(), attributeSet2, V0.a.f1798w, i3, 2131821582, new int[0]);
        d dVar = new d(this, attributeSet2, i3, 2131821582);
        this.f4074j = dVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        C0761h hVar = dVar.f4082c;
        hVar.setFillColor(cardBackgroundColor);
        dVar.f4081b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        dVar.k();
        b bVar = dVar.f4080a;
        ColorStateList s2 = d.s(bVar.getContext(), d3, 11);
        dVar.f4092n = s2;
        if (s2 == null) {
            dVar.f4092n = ColorStateList.valueOf(-1);
        }
        dVar.h = d3.getDimensionPixelSize(12, 0);
        boolean z2 = d3.getBoolean(0, false);
        dVar.f4097s = z2;
        bVar.setLongClickable(z2);
        dVar.f4090l = d.s(bVar.getContext(), d3, 6);
        dVar.f(d.w(bVar.getContext(), d3, 2));
        dVar.f4085f = d3.getDimensionPixelSize(5, 0);
        dVar.f4084e = d3.getDimensionPixelSize(4, 0);
        dVar.f4086g = d3.getInteger(3, 8388661);
        ColorStateList s3 = d.s(bVar.getContext(), d3, 7);
        dVar.f4089k = s3;
        if (s3 == null) {
            dVar.f4089k = ColorStateList.valueOf(d.r(bVar, R.attr.colorControlHighlight));
        }
        ColorStateList s4 = d.s(bVar.getContext(), d3, 1);
        C0761h hVar2 = dVar.f4083d;
        hVar2.setFillColor(s4 == null ? ColorStateList.valueOf(0) : s4);
        int[] iArr = t1.c.f6926a;
        RippleDrawable rippleDrawable = dVar.f4093o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(dVar.f4089k);
        }
        hVar.setElevation(bVar.getCardElevation());
        hVar2.setStroke((float) dVar.h, dVar.f4092n);
        bVar.setBackgroundInternal(dVar.d(hVar));
        Drawable c3 = dVar.i() ? dVar.c() : hVar2;
        dVar.f4087i = c3;
        bVar.setForeground(dVar.d(c3));
        d3.recycle();
    }

    public void setCardBackgroundColor(int i2) {
        this.f4074j.f4082c.setFillColor(ColorStateList.valueOf(i2));
    }

    public void setOnCheckedChangeListener(C0366a aVar) {
    }
}
