package y1;

import C.L;
import L.c;
import S.C0167x0;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import w1.C0765l;

/* renamed from: y1.c  reason: case insensitive filesystem */
public abstract class C0811c extends FrameLayout {

    /* renamed from: i  reason: collision with root package name */
    public static final L f7652i = new L(2);

    /* renamed from: a  reason: collision with root package name */
    public final C0765l f7653a;

    /* renamed from: b  reason: collision with root package name */
    public int f7654b;

    /* renamed from: c  reason: collision with root package name */
    public final float f7655c;

    /* renamed from: d  reason: collision with root package name */
    public final float f7656d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7657e;

    /* renamed from: f  reason: collision with root package name */
    public final int f7658f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f7659g;
    public PorterDuff.Mode h;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: w1.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0811c(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r5 = C1.a.a(r5, r6, r0, r0)
            r4.<init>(r5, r6)
            android.content.Context r5 = r4.getContext()
            int[] r1 = V0.a.f1773J
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r1)
            r2 = 6
            boolean r3 = r1.hasValue(r2)
            if (r3 == 0) goto L_0x0021
            int r2 = r1.getDimensionPixelSize(r2, r0)
            float r2 = (float) r2
            S.C0167x0.setElevation(r4, r2)
        L_0x0021:
            r2 = 2
            int r2 = r1.getInt(r2, r0)
            r4.f7654b = r2
            r2 = 8
            boolean r2 = r1.hasValue(r2)
            if (r2 != 0) goto L_0x0038
            r2 = 9
            boolean r2 = r1.hasValue(r2)
            if (r2 == 0) goto L_0x0042
        L_0x0038:
            w1.l$a r6 = w1.C0765l.b(r5, r6, r0, r0)
            w1.l r6 = r6.a()
            r4.f7653a = r6
        L_0x0042:
            r6 = 3
            r2 = 1065353216(0x3f800000, float:1.0)
            float r6 = r1.getFloat(r6, r2)
            r4.f7655c = r6
            r6 = 4
            android.content.res.ColorStateList r5 = com.bumptech.glide.d.s(r5, r1, r6)
            r4.setBackgroundTintList(r5)
            r5 = 5
            r6 = -1
            int r5 = r1.getInt(r5, r6)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r5 = o1.M.d(r5, r3)
            r4.setBackgroundTintMode(r5)
            r5 = 1
            float r2 = r1.getFloat(r5, r2)
            r4.f7656d = r2
            int r2 = r1.getDimensionPixelSize(r0, r6)
            r4.f7657e = r2
            r2 = 7
            int r6 = r1.getDimensionPixelSize(r2, r6)
            r4.f7658f = r6
            r1.recycle()
            C.L r6 = f7652i
            r4.setOnTouchListener(r6)
            r4.setFocusable(r5)
            android.graphics.drawable.Drawable r5 = r4.getBackground()
            if (r5 != 0) goto L_0x00e1
            float r5 = r4.getBackgroundOverlayColorAlpha()
            r6 = 2130903328(0x7f030120, float:1.741347E38)
            int r6 = com.bumptech.glide.d.r(r4, r6)
            r1 = 2130903306(0x7f03010a, float:1.7413426E38)
            int r1 = com.bumptech.glide.d.r(r4, r1)
            int r5 = com.bumptech.glide.d.L(r6, r1, r5)
            w1.l r6 = r4.f7653a
            if (r6 == 0) goto L_0x00b0
            int r0 = y1.C0812d.f7660a
            w1.h r0 = new w1.h
            r0.<init>((w1.C0765l) r6)
            android.content.res.ColorStateList r5 = android.content.res.ColorStateList.valueOf(r5)
            r0.setFillColor(r5)
            goto L_0x00cc
        L_0x00b0:
            android.content.res.Resources r6 = r4.getResources()
            int r1 = y1.C0812d.f7660a
            r1 = 2131100401(0x7f0602f1, float:1.7813182E38)
            float r6 = r6.getDimension(r1)
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            r1.setShape(r0)
            r1.setCornerRadius(r6)
            r1.setColor(r5)
            r0 = r1
        L_0x00cc:
            android.content.res.ColorStateList r5 = r4.f7659g
            if (r5 == 0) goto L_0x00da
            android.graphics.drawable.Drawable r5 = L.c.d(r0)
            android.content.res.ColorStateList r6 = r4.f7659g
            L.c.setTintList(r5, r6)
            goto L_0x00de
        L_0x00da:
            android.graphics.drawable.Drawable r5 = L.c.d(r0)
        L_0x00de:
            S.C0167x0.setBackground(r4, r5)
        L_0x00e1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.C0811c.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public float getActionTextColorAlpha() {
        return this.f7656d;
    }

    public int getAnimationMode() {
        return this.f7654b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f7655c;
    }

    public int getMaxInlineActionWidth() {
        return this.f7658f;
    }

    public int getMaxWidth() {
        return this.f7657e;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0167x0.requestApplyInsets(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
    }

    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int i4 = this.f7657e;
        if (i4 > 0 && getMeasuredWidth() > i4) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), i3);
        }
    }

    public void setAnimationMode(int i2) {
        this.f7654b = i2;
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (!(drawable == null || this.f7659g == null)) {
            drawable = c.d(drawable.mutate());
            c.setTintList(drawable, this.f7659g);
            c.setTintMode(drawable, this.h);
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f7659g = colorStateList;
        if (getBackground() != null) {
            Drawable d3 = c.d(getBackground().mutate());
            c.setTintList(d3, colorStateList);
            c.setTintMode(d3, this.h);
            if (d3 != getBackground()) {
                super.setBackgroundDrawable(d3);
            }
        }
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.h = mode;
        if (getBackground() != null) {
            Drawable d3 = c.d(getBackground().mutate());
            c.setTintMode(d3, mode);
            if (d3 != getBackground()) {
                super.setBackgroundDrawable(d3);
            }
        }
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        L l2;
        if (onClickListener != null) {
            l2 = null;
        } else {
            l2 = f7652i;
        }
        setOnTouchListener(l2);
        super.setOnClickListener(onClickListener);
    }

    private void setBaseTransientBottomBar(C0812d dVar) {
    }
}
