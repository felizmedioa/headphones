package f1;

import I.g;
import W0.h;
import Y1.H;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import o1.C;
import o1.D;
import s1.f;
import t1.c;
import w1.C0761h;

/* renamed from: f1.f  reason: case insensitive filesystem */
public final class C0419f extends C0761h implements Drawable.Callback, C {

    /* renamed from: H0  reason: collision with root package name */
    public static final int[] f5186H0 = {16842910};

    /* renamed from: I0  reason: collision with root package name */
    public static final ShapeDrawable f5187I0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A  reason: collision with root package name */
    public float f5188A;

    /* renamed from: A0  reason: collision with root package name */
    public boolean f5189A0;

    /* renamed from: B  reason: collision with root package name */
    public float f5190B = -1.0f;

    /* renamed from: B0  reason: collision with root package name */
    public ColorStateList f5191B0;

    /* renamed from: C  reason: collision with root package name */
    public ColorStateList f5192C;

    /* renamed from: C0  reason: collision with root package name */
    public WeakReference f5193C0 = new WeakReference((Object) null);

    /* renamed from: D  reason: collision with root package name */
    public float f5194D;

    /* renamed from: D0  reason: collision with root package name */
    public TextUtils.TruncateAt f5195D0;

    /* renamed from: E  reason: collision with root package name */
    public ColorStateList f5196E;

    /* renamed from: E0  reason: collision with root package name */
    public boolean f5197E0;

    /* renamed from: F  reason: collision with root package name */
    public CharSequence f5198F;

    /* renamed from: F0  reason: collision with root package name */
    public int f5199F0;

    /* renamed from: G  reason: collision with root package name */
    public boolean f5200G;

    /* renamed from: G0  reason: collision with root package name */
    public boolean f5201G0;

    /* renamed from: H  reason: collision with root package name */
    public Drawable f5202H;

    /* renamed from: I  reason: collision with root package name */
    public ColorStateList f5203I;

    /* renamed from: J  reason: collision with root package name */
    public float f5204J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f5205K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f5206L;

    /* renamed from: M  reason: collision with root package name */
    public Drawable f5207M;
    public RippleDrawable N;

    /* renamed from: O  reason: collision with root package name */
    public ColorStateList f5208O;

    /* renamed from: P  reason: collision with root package name */
    public float f5209P;

    /* renamed from: Q  reason: collision with root package name */
    public SpannableStringBuilder f5210Q;

    /* renamed from: R  reason: collision with root package name */
    public boolean f5211R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f5212S;

    /* renamed from: T  reason: collision with root package name */
    public Drawable f5213T;

    /* renamed from: U  reason: collision with root package name */
    public ColorStateList f5214U;

    /* renamed from: V  reason: collision with root package name */
    public h f5215V;

    /* renamed from: W  reason: collision with root package name */
    public h f5216W;

    /* renamed from: X  reason: collision with root package name */
    public float f5217X;

    /* renamed from: Y  reason: collision with root package name */
    public float f5218Y;

    /* renamed from: Z  reason: collision with root package name */
    public float f5219Z;

    /* renamed from: a0  reason: collision with root package name */
    public float f5220a0;

    /* renamed from: b0  reason: collision with root package name */
    public float f5221b0;

    /* renamed from: c0  reason: collision with root package name */
    public float f5222c0;

    /* renamed from: d0  reason: collision with root package name */
    public float f5223d0;

    /* renamed from: e0  reason: collision with root package name */
    public float f5224e0;

    /* renamed from: f0  reason: collision with root package name */
    public final Context f5225f0;

    /* renamed from: g0  reason: collision with root package name */
    public final Paint f5226g0 = new Paint(1);

    /* renamed from: h0  reason: collision with root package name */
    public final Paint.FontMetrics f5227h0 = new Paint.FontMetrics();

    /* renamed from: i0  reason: collision with root package name */
    public final RectF f5228i0 = new RectF();

    /* renamed from: j0  reason: collision with root package name */
    public final PointF f5229j0 = new PointF();

    /* renamed from: k0  reason: collision with root package name */
    public final Path f5230k0 = new Path();

    /* renamed from: l0  reason: collision with root package name */
    public final D f5231l0;

    /* renamed from: m0  reason: collision with root package name */
    public int f5232m0;

    /* renamed from: n0  reason: collision with root package name */
    public int f5233n0;

    /* renamed from: o0  reason: collision with root package name */
    public int f5234o0;

    /* renamed from: p0  reason: collision with root package name */
    public int f5235p0;

    /* renamed from: q0  reason: collision with root package name */
    public int f5236q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f5237r0;

    /* renamed from: s0  reason: collision with root package name */
    public boolean f5238s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f5239t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f5240u0 = 255;

    /* renamed from: v0  reason: collision with root package name */
    public ColorFilter f5241v0;

    /* renamed from: w0  reason: collision with root package name */
    public PorterDuffColorFilter f5242w0;

    /* renamed from: x0  reason: collision with root package name */
    public ColorStateList f5243x0;

    /* renamed from: y  reason: collision with root package name */
    public ColorStateList f5244y;

    /* renamed from: y0  reason: collision with root package name */
    public PorterDuff.Mode f5245y0 = PorterDuff.Mode.SRC_IN;

    /* renamed from: z  reason: collision with root package name */
    public ColorStateList f5246z;

    /* renamed from: z0  reason: collision with root package name */
    public int[] f5247z0;

    public C0419f(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, 2131821584);
        initializeElevationOverlay(context);
        this.f5225f0 = context;
        D d3 = new D(this);
        this.f5231l0 = d3;
        this.f5198F = "";
        d3.f6380a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f5186H0;
        setState(iArr);
        if (!Arrays.equals(this.f5247z0, iArr)) {
            this.f5247z0 = iArr;
            if (y()) {
                v(getState(), iArr);
            }
        }
        this.f5197E0 = true;
        int[] iArr2 = c.f6926a;
        f5187I0.setTint(-1);
    }

    public static boolean s(ColorStateList colorStateList) {
        if (colorStateList == null || !colorStateList.isStateful()) {
            return false;
        }
        return true;
    }

    public static boolean t(Drawable drawable) {
        if (drawable == null || !drawable.isStateful()) {
            return false;
        }
        return true;
    }

    public static void z(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    public void draw(Canvas canvas) {
        int i2;
        int i3;
        Canvas canvas2;
        boolean z2;
        int i4;
        int i5;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i2 = this.f5240u0) == 0) {
            return;
        }
        if (i2 < 255) {
            float f2 = (float) bounds.left;
            float f3 = (float) bounds.top;
            float f4 = (float) bounds.right;
            float f5 = (float) bounds.bottom;
            if (Build.VERSION.SDK_INT > 21) {
                canvas2 = canvas;
                i5 = canvas2.saveLayerAlpha(f2, f3, f4, f5, i2);
            } else {
                canvas2 = canvas;
                i5 = canvas2.saveLayerAlpha(f2, f3, f4, f5, i2, 31);
            }
            i3 = i5;
        } else {
            canvas2 = canvas;
            i3 = 0;
        }
        boolean z3 = this.f5201G0;
        Paint paint = this.f5226g0;
        RectF rectF = this.f5228i0;
        if (!z3) {
            paint.setColor(this.f5232m0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (!this.f5201G0) {
            paint.setColor(this.f5233n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f5241v0;
            if (colorFilter == null) {
                colorFilter = this.f5242w0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        }
        if (this.f5201G0) {
            super.draw(canvas);
        }
        if (this.f5194D > 0.0f && !this.f5201G0) {
            paint.setColor(this.f5235p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f5201G0) {
                ColorFilter colorFilter2 = this.f5241v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f5242w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f6 = this.f5194D / 2.0f;
            rectF.set(((float) bounds.left) + f6, ((float) bounds.top) + f6, ((float) bounds.right) - f6, ((float) bounds.bottom) - f6);
            float f7 = this.f5190B - (this.f5194D / 2.0f);
            canvas2.drawRoundRect(rectF, f7, f7, paint);
        }
        paint.setColor(this.f5236q0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (!this.f5201G0) {
            canvas2.drawRoundRect(rectF, r(), r(), paint);
        } else {
            RectF rectF2 = new RectF(bounds);
            Path path = this.f5230k0;
            C0761h.a aVar = this.f7319a;
            Path path2 = path;
            this.f7335r.calculatePath(aVar.f7341a, aVar.f7349j, rectF2, this.f7334q, path2);
            RectF g2 = g();
            e(canvas2, paint, path2, this.f7319a.f7341a, g2);
        }
        if (x()) {
            o(bounds, rectF);
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas2.translate(f8, f9);
            this.f5202H.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f5202H.draw(canvas2);
            canvas2.translate(-f8, -f9);
        }
        if (w()) {
            o(bounds, rectF);
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas2.translate(f10, f11);
            this.f5213T.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f5213T.draw(canvas2);
            canvas2.translate(-f10, -f11);
        }
        if (this.f5197E0 && this.f5198F != null) {
            PointF pointF = this.f5229j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f5198F;
            D d3 = this.f5231l0;
            if (charSequence != null) {
                float p2 = p() + this.f5217X + this.f5220a0;
                if (L.c.a(this) == 0) {
                    pointF.x = ((float) bounds.left) + p2;
                } else {
                    pointF.x = ((float) bounds.right) - p2;
                    align = Paint.Align.RIGHT;
                }
                TextPaint textPaint = d3.f6380a;
                Paint.FontMetrics fontMetrics = this.f5227h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = ((float) bounds.centerY()) - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f5198F != null) {
                float p3 = p() + this.f5217X + this.f5220a0;
                float q2 = q() + this.f5224e0 + this.f5221b0;
                if (L.c.a(this) == 0) {
                    rectF.left = ((float) bounds.left) + p3;
                    rectF.right = ((float) bounds.right) - q2;
                } else {
                    rectF.left = ((float) bounds.left) + q2;
                    rectF.right = ((float) bounds.right) - p3;
                }
                rectF.top = (float) bounds.top;
                rectF.bottom = (float) bounds.bottom;
            }
            f fVar = d3.f6385f;
            TextPaint textPaint2 = d3.f6380a;
            if (fVar != null) {
                textPaint2.drawableState = getState();
                d3.updateTextPaintDrawState(this.f5225f0);
            }
            textPaint2.setTextAlign(align);
            if (Math.round(d3.a(this.f5198F.toString())) > Math.round(rectF.width())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                int save = canvas2.save();
                canvas2.clipRect(rectF);
                i4 = save;
            } else {
                i4 = 0;
            }
            CharSequence charSequence2 = this.f5198F;
            if (z2 && this.f5195D0 != null) {
                charSequence2 = TextUtils.ellipsize(charSequence2, textPaint2, rectF.width(), this.f5195D0);
            }
            int length = charSequence2.length();
            float f12 = pointF.x;
            float f13 = pointF.y;
            Canvas canvas3 = canvas;
            canvas3.drawText(charSequence2, 0, length, f12, f13, textPaint2);
            canvas2 = canvas3;
            if (z2) {
                canvas2.restoreToCount(i4);
            }
        }
        if (y()) {
            rectF.setEmpty();
            if (y()) {
                float f14 = this.f5224e0 + this.f5223d0;
                if (L.c.a(this) == 0) {
                    float f15 = ((float) bounds.right) - f14;
                    rectF.right = f15;
                    rectF.left = f15 - this.f5209P;
                } else {
                    float f16 = ((float) bounds.left) + f14;
                    rectF.left = f16;
                    rectF.right = f16 + this.f5209P;
                }
                float exactCenterY = bounds.exactCenterY();
                float f17 = this.f5209P;
                float f18 = exactCenterY - (f17 / 2.0f);
                rectF.top = f18;
                rectF.bottom = f18 + f17;
            }
            float f19 = rectF.left;
            float f20 = rectF.top;
            canvas2.translate(f19, f20);
            this.f5207M.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = c.f6926a;
            this.N.setBounds(this.f5207M.getBounds());
            this.N.jumpToCurrentState();
            this.N.draw(canvas2);
            canvas2.translate(-f19, -f20);
        }
        if (this.f5240u0 < 255) {
            canvas2.restoreToCount(i3);
        }
    }

    public final int getAlpha() {
        return this.f5240u0;
    }

    public void getChipTouchBounds(RectF rectF) {
        Rect bounds = getBounds();
        rectF.set(bounds);
        if (y()) {
            float f2 = this.f5224e0 + this.f5223d0 + this.f5209P + this.f5222c0 + this.f5221b0;
            if (L.c.a(this) == 0) {
                rectF.right = ((float) bounds.right) - f2;
            } else {
                rectF.left = ((float) bounds.left) + f2;
            }
        }
    }

    public void getCloseIconTouchBounds(RectF rectF) {
        Rect bounds = getBounds();
        rectF.setEmpty();
        if (y()) {
            float f2 = this.f5224e0 + this.f5223d0 + this.f5209P + this.f5222c0 + this.f5221b0;
            if (L.c.a(this) == 0) {
                float f3 = (float) bounds.right;
                rectF.right = f3;
                rectF.left = f3 - f2;
            } else {
                float f4 = (float) bounds.left;
                rectF.left = f4;
                rectF.right = f4 + f2;
            }
            rectF.top = (float) bounds.top;
            rectF.bottom = (float) bounds.bottom;
        }
    }

    public final ColorFilter getColorFilter() {
        return this.f5241v0;
    }

    public final int getIntrinsicHeight() {
        return (int) this.f5188A;
    }

    public final int getIntrinsicWidth() {
        return Math.min(Math.round(q() + this.f5231l0.a(this.f5198F.toString()) + p() + this.f5217X + this.f5220a0 + this.f5221b0 + this.f5224e0), this.f5199F0);
    }

    public final int getOpacity() {
        return -3;
    }

    @TargetApi(21)
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f5201G0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f5190B);
            outline2 = outline;
        } else {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f5188A, this.f5190B);
        }
        outline2.setAlpha(((float) this.f5240u0) / 255.0f);
    }

    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (s(this.f5244y) || s(this.f5246z) || s(this.f5192C)) {
            return true;
        }
        if (this.f5189A0 && s(this.f5191B0)) {
            return true;
        }
        f fVar = this.f5231l0.f6385f;
        if (fVar != null && (colorStateList = fVar.f6894j) != null && colorStateList.isStateful()) {
            return true;
        }
        if ((!this.f5212S || this.f5213T == null || !this.f5211R) && !t(this.f5202H) && !t(this.f5213T) && !s(this.f5243x0)) {
            return false;
        }
        return true;
    }

    public final void n(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            L.c.b(drawable, L.c.a(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f5207M) {
                if (drawable.isStateful()) {
                    drawable.setState(this.f5247z0);
                }
                L.c.setTintList(drawable, this.f5208O);
                return;
            }
            Drawable drawable2 = this.f5202H;
            if (drawable == drawable2 && this.f5205K) {
                L.c.setTintList(drawable2, this.f5203I);
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    public final void o(Rect rect, RectF rectF) {
        Drawable drawable;
        Drawable drawable2;
        rectF.setEmpty();
        if (x() || w()) {
            float f2 = this.f5217X + this.f5218Y;
            if (this.f5238s0) {
                drawable = this.f5213T;
            } else {
                drawable = this.f5202H;
            }
            float f3 = this.f5204J;
            if (f3 <= 0.0f && drawable != null) {
                f3 = (float) drawable.getIntrinsicWidth();
            }
            if (L.c.a(this) == 0) {
                float f4 = ((float) rect.left) + f2;
                rectF.left = f4;
                rectF.right = f4 + f3;
            } else {
                float f5 = ((float) rect.right) - f2;
                rectF.right = f5;
                rectF.left = f5 - f3;
            }
            if (this.f5238s0) {
                drawable2 = this.f5213T;
            } else {
                drawable2 = this.f5202H;
            }
            float f6 = this.f5204J;
            if (f6 <= 0.0f && drawable2 != null) {
                f6 = (float) Math.ceil((double) TypedValue.applyDimension(1, (float) 24, this.f5225f0.getResources().getDisplayMetrics()));
                if (((float) drawable2.getIntrinsicHeight()) <= f6) {
                    f6 = (float) drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f6 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f6;
        }
    }

    public final boolean onLayoutDirectionChanged(int i2) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i2);
        if (x()) {
            onLayoutDirectionChanged |= L.c.b(this.f5202H, i2);
        }
        if (w()) {
            onLayoutDirectionChanged |= L.c.b(this.f5213T, i2);
        }
        if (y()) {
            onLayoutDirectionChanged |= L.c.b(this.f5207M, i2);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    public final boolean onLevelChange(int i2) {
        boolean onLevelChange = super.onLevelChange(i2);
        if (x()) {
            onLevelChange |= this.f5202H.setLevel(i2);
        }
        if (w()) {
            onLevelChange |= this.f5213T.setLevel(i2);
        }
        if (y()) {
            onLevelChange |= this.f5207M.setLevel(i2);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    public final boolean onStateChange(int[] iArr) {
        if (this.f5201G0) {
            super.onStateChange(iArr);
        }
        return v(iArr, this.f5247z0);
    }

    public void onTextSizeChange() {
        u();
        invalidateSelf();
    }

    public final float p() {
        Drawable drawable;
        if (!x() && !w()) {
            return 0.0f;
        }
        float f2 = this.f5218Y;
        if (this.f5238s0) {
            drawable = this.f5213T;
        } else {
            drawable = this.f5202H;
        }
        float f3 = this.f5204J;
        if (f3 <= 0.0f && drawable != null) {
            f3 = (float) drawable.getIntrinsicWidth();
        }
        return f3 + f2 + this.f5219Z;
    }

    public final float q() {
        if (y()) {
            return this.f5222c0 + this.f5209P + this.f5223d0;
        }
        return 0.0f;
    }

    public final float r() {
        if (this.f5201G0) {
            return i();
        }
        return this.f5190B;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j2);
        }
    }

    public void setAlpha(int i2) {
        if (this.f5240u0 != i2) {
            this.f5240u0 = i2;
            invalidateSelf();
        }
    }

    public void setCheckable(boolean z2) {
        if (this.f5211R != z2) {
            this.f5211R = z2;
            float p2 = p();
            if (!z2 && this.f5238s0) {
                this.f5238s0 = false;
            }
            float p3 = p();
            invalidateSelf();
            if (p2 != p3) {
                u();
            }
        }
    }

    public void setCheckableResource(int i2) {
        setCheckable(this.f5225f0.getResources().getBoolean(i2));
    }

    public void setCheckedIcon(Drawable drawable) {
        if (this.f5213T != drawable) {
            float p2 = p();
            this.f5213T = drawable;
            float p3 = p();
            z(this.f5213T);
            n(this.f5213T);
            invalidateSelf();
            if (p2 != p3) {
                u();
            }
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i2) {
        setCheckedIconVisible(this.f5225f0.getResources().getBoolean(i2));
    }

    public void setCheckedIconResource(int i2) {
        setCheckedIcon(H.q(this.f5225f0, i2));
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f5214U != colorStateList) {
            this.f5214U = colorStateList;
            if (this.f5212S && (drawable = this.f5213T) != null && this.f5211R) {
                L.c.setTintList(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCheckedIconTintResource(int i2) {
        setCheckedIconTint(g.c(this.f5225f0, i2));
    }

    public void setCheckedIconVisible(int i2) {
        setCheckedIconVisible(this.f5225f0.getResources().getBoolean(i2));
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        if (this.f5246z != colorStateList) {
            this.f5246z = colorStateList;
            onStateChange(getState());
        }
    }

    public void setChipBackgroundColorResource(int i2) {
        setChipBackgroundColor(g.c(this.f5225f0, i2));
    }

    @Deprecated
    public void setChipCornerRadius(float f2) {
        if (this.f5190B != f2) {
            this.f5190B = f2;
            setShapeAppearanceModel(this.f7319a.f7341a.f(f2));
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i2) {
        setChipCornerRadius(this.f5225f0.getResources().getDimension(i2));
    }

    public void setChipEndPadding(float f2) {
        if (this.f5224e0 != f2) {
            this.f5224e0 = f2;
            invalidateSelf();
            u();
        }
    }

    public void setChipEndPaddingResource(int i2) {
        setChipEndPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setChipIcon(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5202H;
        Drawable drawable4 = null;
        if (drawable3 != null) {
            drawable2 = L.c.c(drawable3);
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float p2 = p();
            if (drawable != null) {
                drawable4 = L.c.d(drawable).mutate();
            }
            this.f5202H = drawable4;
            float p3 = p();
            z(drawable2);
            if (x()) {
                n(this.f5202H);
            }
            invalidateSelf();
            if (p2 != p3) {
                u();
            }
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
        setChipIcon(H.q(this.f5225f0, i2));
    }

    public void setChipIconSize(float f2) {
        if (this.f5204J != f2) {
            float p2 = p();
            this.f5204J = f2;
            float p3 = p();
            invalidateSelf();
            if (p2 != p3) {
                u();
            }
        }
    }

    public void setChipIconSizeResource(int i2) {
        setChipIconSize(this.f5225f0.getResources().getDimension(i2));
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        this.f5205K = true;
        if (this.f5203I != colorStateList) {
            this.f5203I = colorStateList;
            if (x()) {
                L.c.setTintList(this.f5202H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipIconTintResource(int i2) {
        setChipIconTint(g.c(this.f5225f0, i2));
    }

    public void setChipIconVisible(int i2) {
        setChipIconVisible(this.f5225f0.getResources().getBoolean(i2));
    }

    public void setChipMinHeight(float f2) {
        if (this.f5188A != f2) {
            this.f5188A = f2;
            invalidateSelf();
            u();
        }
    }

    public void setChipMinHeightResource(int i2) {
        setChipMinHeight(this.f5225f0.getResources().getDimension(i2));
    }

    public void setChipStartPadding(float f2) {
        if (this.f5217X != f2) {
            this.f5217X = f2;
            invalidateSelf();
            u();
        }
    }

    public void setChipStartPaddingResource(int i2) {
        setChipStartPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        if (this.f5192C != colorStateList) {
            this.f5192C = colorStateList;
            if (this.f5201G0) {
                setStrokeColor(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipStrokeColorResource(int i2) {
        setChipStrokeColor(g.c(this.f5225f0, i2));
    }

    public void setChipStrokeWidth(float f2) {
        if (this.f5194D != f2) {
            this.f5194D = f2;
            this.f5226g0.setStrokeWidth(f2);
            if (this.f5201G0) {
                super.setStrokeWidth(f2);
            }
            invalidateSelf();
        }
    }

    public void setChipStrokeWidthResource(int i2) {
        setChipStrokeWidth(this.f5225f0.getResources().getDimension(i2));
    }

    public void setCloseIcon(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f5207M;
        Drawable drawable4 = null;
        if (drawable3 != null) {
            drawable2 = L.c.c(drawable3);
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float q2 = q();
            if (drawable != null) {
                drawable4 = L.c.d(drawable).mutate();
            }
            this.f5207M = drawable4;
            int[] iArr = c.f6926a;
            this.N = new RippleDrawable(c.a(this.f5196E), this.f5207M, f5187I0);
            float q3 = q();
            z(drawable2);
            if (y()) {
                n(this.f5207M);
            }
            invalidateSelf();
            if (q2 != q3) {
                u();
            }
        }
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        if (this.f5210Q != charSequence) {
            Q.c c3 = Q.c.c();
            this.f5210Q = c3.d(charSequence, c3.f1455c);
            invalidateSelf();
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
        if (this.f5223d0 != f2) {
            this.f5223d0 = f2;
            invalidateSelf();
            if (y()) {
                u();
            }
        }
    }

    public void setCloseIconEndPaddingResource(int i2) {
        setCloseIconEndPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setCloseIconResource(int i2) {
        setCloseIcon(H.q(this.f5225f0, i2));
    }

    public void setCloseIconSize(float f2) {
        if (this.f5209P != f2) {
            this.f5209P = f2;
            invalidateSelf();
            if (y()) {
                u();
            }
        }
    }

    public void setCloseIconSizeResource(int i2) {
        setCloseIconSize(this.f5225f0.getResources().getDimension(i2));
    }

    public void setCloseIconStartPadding(float f2) {
        if (this.f5222c0 != f2) {
            this.f5222c0 = f2;
            invalidateSelf();
            if (y()) {
                u();
            }
        }
    }

    public void setCloseIconStartPaddingResource(int i2) {
        setCloseIconStartPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        if (this.f5208O != colorStateList) {
            this.f5208O = colorStateList;
            if (y()) {
                L.c.setTintList(this.f5207M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCloseIconTintResource(int i2) {
        setCloseIconTint(g.c(this.f5225f0, i2));
    }

    public void setCloseIconVisible(int i2) {
        setCloseIconVisible(this.f5225f0.getResources().getBoolean(i2));
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f5241v0 != colorFilter) {
            this.f5241v0 = colorFilter;
            invalidateSelf();
        }
    }

    public void setDelegate(C0418e eVar) {
        this.f5193C0 = new WeakReference(eVar);
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        this.f5195D0 = truncateAt;
    }

    public void setHideMotionSpec(h hVar) {
        this.f5216W = hVar;
    }

    public void setHideMotionSpecResource(int i2) {
        setHideMotionSpec(h.b(this.f5225f0, i2));
    }

    public void setIconEndPadding(float f2) {
        if (this.f5219Z != f2) {
            float p2 = p();
            this.f5219Z = f2;
            float p3 = p();
            invalidateSelf();
            if (p2 != p3) {
                u();
            }
        }
    }

    public void setIconEndPaddingResource(int i2) {
        setIconEndPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setIconStartPadding(float f2) {
        if (this.f5218Y != f2) {
            float p2 = p();
            this.f5218Y = f2;
            float p3 = p();
            invalidateSelf();
            if (p2 != p3) {
                u();
            }
        }
    }

    public void setIconStartPaddingResource(int i2) {
        setIconStartPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setMaxWidth(int i2) {
        this.f5199F0 = i2;
    }

    public void setRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2;
        if (this.f5196E != colorStateList) {
            this.f5196E = colorStateList;
            if (this.f5189A0) {
                colorStateList2 = c.a(colorStateList);
            } else {
                colorStateList2 = null;
            }
            this.f5191B0 = colorStateList2;
            onStateChange(getState());
        }
    }

    public void setRippleColorResource(int i2) {
        setRippleColor(g.c(this.f5225f0, i2));
    }

    public void setShowMotionSpec(h hVar) {
        this.f5215V = hVar;
    }

    public void setShowMotionSpecResource(int i2) {
        setShowMotionSpec(h.b(this.f5225f0, i2));
    }

    public void setText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.f5198F, charSequence)) {
            this.f5198F = charSequence;
            this.f5231l0.setTextWidthDirty(true);
            invalidateSelf();
            u();
        }
    }

    public void setTextAppearance(f fVar) {
        this.f5231l0.setTextAppearance(fVar, this.f5225f0);
    }

    public void setTextAppearanceResource(int i2) {
        setTextAppearance(new f(this.f5225f0, i2));
    }

    public void setTextColor(ColorStateList colorStateList) {
        f fVar = this.f5231l0.f6385f;
        if (fVar != null) {
            fVar.setTextColor(colorStateList);
            invalidateSelf();
        }
    }

    public void setTextEndPadding(float f2) {
        if (this.f5221b0 != f2) {
            this.f5221b0 = f2;
            invalidateSelf();
            u();
        }
    }

    public void setTextEndPaddingResource(int i2) {
        setTextEndPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setTextResource(int i2) {
        setText(this.f5225f0.getResources().getString(i2));
    }

    public void setTextSize(float f2) {
        D d3 = this.f5231l0;
        f fVar = d3.f6385f;
        if (fVar != null) {
            fVar.setTextSize(f2);
            d3.f6380a.setTextSize(f2);
            onTextSizeChange();
        }
    }

    public void setTextStartPadding(float f2) {
        if (this.f5220a0 != f2) {
            this.f5220a0 = f2;
            invalidateSelf();
            u();
        }
    }

    public void setTextStartPaddingResource(int i2) {
        setTextStartPadding(this.f5225f0.getResources().getDimension(i2));
    }

    public void setTintList(ColorStateList colorStateList) {
        if (this.f5243x0 != colorStateList) {
            this.f5243x0 = colorStateList;
            onStateChange(getState());
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.f5245y0 != mode) {
            this.f5245y0 = mode;
            ColorStateList colorStateList = this.f5243x0;
            if (colorStateList == null || mode == null) {
                porterDuffColorFilter = null;
            } else {
                porterDuffColorFilter = new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            }
            this.f5242w0 = porterDuffColorFilter;
            invalidateSelf();
        }
    }

    public void setUseCompatRipple(boolean z2) {
        ColorStateList colorStateList;
        if (this.f5189A0 != z2) {
            this.f5189A0 = z2;
            if (z2) {
                colorStateList = c.a(this.f5196E);
            } else {
                colorStateList = null;
            }
            this.f5191B0 = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        if (x()) {
            visible |= this.f5202H.setVisible(z2, z3);
        }
        if (w()) {
            visible |= this.f5213T.setVisible(z2, z3);
        }
        if (y()) {
            visible |= this.f5207M.setVisible(z2, z3);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u() {
        C0418e eVar = (C0418e) this.f5193C0.get();
        if (eVar != null) {
            eVar.onChipDrawableSizeChange();
        }
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0152  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean v(int[] r9, int[] r10) {
        /*
            r8 = this;
            r0 = 1
            boolean r1 = super.onStateChange(r9)
            android.content.res.ColorStateList r2 = r8.f5244y
            r3 = 0
            if (r2 == 0) goto L_0x0011
            int r4 = r8.f5232m0
            int r2 = r2.getColorForState(r9, r4)
            goto L_0x0012
        L_0x0011:
            r2 = 0
        L_0x0012:
            int r2 = r8.c(r2)
            int r4 = r8.f5232m0
            if (r4 == r2) goto L_0x001d
            r8.f5232m0 = r2
            r1 = 1
        L_0x001d:
            android.content.res.ColorStateList r4 = r8.f5246z
            if (r4 == 0) goto L_0x0028
            int r5 = r8.f5233n0
            int r4 = r4.getColorForState(r9, r5)
            goto L_0x0029
        L_0x0028:
            r4 = 0
        L_0x0029:
            int r4 = r8.c(r4)
            int r5 = r8.f5233n0
            if (r5 == r4) goto L_0x0034
            r8.f5233n0 = r4
            r1 = 1
        L_0x0034:
            int r2 = K.a.b(r4, r2)
            int r4 = r8.f5234o0
            if (r4 == r2) goto L_0x003e
            r4 = 1
            goto L_0x003f
        L_0x003e:
            r4 = 0
        L_0x003f:
            w1.h$a r5 = r8.f7319a
            android.content.res.ColorStateList r5 = r5.f7343c
            if (r5 != 0) goto L_0x0047
            r5 = 1
            goto L_0x0048
        L_0x0047:
            r5 = 0
        L_0x0048:
            r4 = r4 | r5
            if (r4 == 0) goto L_0x0055
            r8.f5234o0 = r2
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r2)
            r8.setFillColor(r1)
            r1 = 1
        L_0x0055:
            android.content.res.ColorStateList r2 = r8.f5192C
            if (r2 == 0) goto L_0x0060
            int r4 = r8.f5235p0
            int r2 = r2.getColorForState(r9, r4)
            goto L_0x0061
        L_0x0060:
            r2 = 0
        L_0x0061:
            int r4 = r8.f5235p0
            if (r4 == r2) goto L_0x0068
            r8.f5235p0 = r2
            r1 = 1
        L_0x0068:
            android.content.res.ColorStateList r2 = r8.f5191B0
            if (r2 == 0) goto L_0x007b
            boolean r2 = t1.c.b(r9)
            if (r2 == 0) goto L_0x007b
            android.content.res.ColorStateList r2 = r8.f5191B0
            int r4 = r8.f5236q0
            int r2 = r2.getColorForState(r9, r4)
            goto L_0x007c
        L_0x007b:
            r2 = 0
        L_0x007c:
            int r4 = r8.f5236q0
            if (r4 == r2) goto L_0x0087
            r8.f5236q0 = r2
            boolean r2 = r8.f5189A0
            if (r2 == 0) goto L_0x0087
            r1 = 1
        L_0x0087:
            o1.D r2 = r8.f5231l0
            s1.f r2 = r2.f6385f
            if (r2 == 0) goto L_0x0098
            android.content.res.ColorStateList r2 = r2.f6894j
            if (r2 == 0) goto L_0x0098
            int r4 = r8.f5237r0
            int r2 = r2.getColorForState(r9, r4)
            goto L_0x0099
        L_0x0098:
            r2 = 0
        L_0x0099:
            int r4 = r8.f5237r0
            if (r4 == r2) goto L_0x00a0
            r8.f5237r0 = r2
            r1 = 1
        L_0x00a0:
            int[] r2 = r8.getState()
            if (r2 != 0) goto L_0x00a7
            goto L_0x00ba
        L_0x00a7:
            int r4 = r2.length
            r5 = 0
        L_0x00a9:
            if (r5 >= r4) goto L_0x00ba
            r6 = r2[r5]
            r7 = 16842912(0x10100a0, float:2.3694006E-38)
            if (r6 != r7) goto L_0x00b8
            boolean r2 = r8.f5211R
            if (r2 == 0) goto L_0x00ba
            r2 = 1
            goto L_0x00bb
        L_0x00b8:
            int r5 = r5 + r0
            goto L_0x00a9
        L_0x00ba:
            r2 = 0
        L_0x00bb:
            boolean r4 = r8.f5238s0
            if (r4 == r2) goto L_0x00d5
            android.graphics.drawable.Drawable r4 = r8.f5213T
            if (r4 == 0) goto L_0x00d5
            float r1 = r8.p()
            r8.f5238s0 = r2
            float r2 = r8.p()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x00d4
            r1 = 1
            r2 = 1
            goto L_0x00d6
        L_0x00d4:
            r1 = 1
        L_0x00d5:
            r2 = 0
        L_0x00d6:
            android.content.res.ColorStateList r4 = r8.f5243x0
            if (r4 == 0) goto L_0x00e1
            int r5 = r8.f5239t0
            int r4 = r4.getColorForState(r9, r5)
            goto L_0x00e2
        L_0x00e1:
            r4 = 0
        L_0x00e2:
            int r5 = r8.f5239t0
            if (r5 == r4) goto L_0x0103
            r8.f5239t0 = r4
            android.content.res.ColorStateList r1 = r8.f5243x0
            android.graphics.PorterDuff$Mode r4 = r8.f5245y0
            if (r1 == 0) goto L_0x00ff
            if (r4 != 0) goto L_0x00f1
            goto L_0x00ff
        L_0x00f1:
            int[] r5 = r8.getState()
            int r1 = r1.getColorForState(r5, r3)
            android.graphics.PorterDuffColorFilter r5 = new android.graphics.PorterDuffColorFilter
            r5.<init>(r1, r4)
            goto L_0x0100
        L_0x00ff:
            r5 = 0
        L_0x0100:
            r8.f5242w0 = r5
            goto L_0x0104
        L_0x0103:
            r0 = r1
        L_0x0104:
            android.graphics.drawable.Drawable r1 = r8.f5202H
            boolean r1 = t(r1)
            if (r1 == 0) goto L_0x0113
            android.graphics.drawable.Drawable r1 = r8.f5202H
            boolean r1 = r1.setState(r9)
            r0 = r0 | r1
        L_0x0113:
            android.graphics.drawable.Drawable r1 = r8.f5213T
            boolean r1 = t(r1)
            if (r1 == 0) goto L_0x0122
            android.graphics.drawable.Drawable r1 = r8.f5213T
            boolean r1 = r1.setState(r9)
            r0 = r0 | r1
        L_0x0122:
            android.graphics.drawable.Drawable r1 = r8.f5207M
            boolean r1 = t(r1)
            if (r1 == 0) goto L_0x013f
            int r1 = r9.length
            int r4 = r10.length
            int r1 = r1 + r4
            int[] r1 = new int[r1]
            int r4 = r9.length
            java.lang.System.arraycopy(r9, r3, r1, r3, r4)
            int r9 = r9.length
            int r4 = r10.length
            java.lang.System.arraycopy(r10, r3, r1, r9, r4)
            android.graphics.drawable.Drawable r9 = r8.f5207M
            boolean r9 = r9.setState(r1)
            r0 = r0 | r9
        L_0x013f:
            int[] r9 = t1.c.f6926a
            android.graphics.drawable.RippleDrawable r9 = r8.N
            boolean r9 = t(r9)
            if (r9 == 0) goto L_0x0150
            android.graphics.drawable.RippleDrawable r9 = r8.N
            boolean r9 = r9.setState(r10)
            r0 = r0 | r9
        L_0x0150:
            if (r0 == 0) goto L_0x0155
            r8.invalidateSelf()
        L_0x0155:
            if (r2 == 0) goto L_0x015a
            r8.u()
        L_0x015a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.C0419f.v(int[], int[]):boolean");
    }

    public final boolean w() {
        if (!this.f5212S || this.f5213T == null || !this.f5238s0) {
            return false;
        }
        return true;
    }

    public final boolean x() {
        if (!this.f5200G || this.f5202H == null) {
            return false;
        }
        return true;
    }

    public final boolean y() {
        if (!this.f5206L || this.f5207M == null) {
            return false;
        }
        return true;
    }

    public void setCheckedIconVisible(boolean z2) {
        if (this.f5212S != z2) {
            boolean w2 = w();
            this.f5212S = z2;
            boolean w3 = w();
            if (w2 != w3) {
                if (w3) {
                    n(this.f5213T);
                } else {
                    z(this.f5213T);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public void setChipIconVisible(boolean z2) {
        if (this.f5200G != z2) {
            boolean x2 = x();
            this.f5200G = z2;
            boolean x3 = x();
            if (x2 != x3) {
                if (x3) {
                    n(this.f5202H);
                } else {
                    z(this.f5202H);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        if (this.f5206L != z2) {
            boolean y2 = y();
            this.f5206L = z2;
            boolean y3 = y();
            if (y2 != y3) {
                if (y3) {
                    n(this.f5207M);
                } else {
                    z(this.f5207M);
                }
                invalidateSelf();
                u();
            }
        }
    }

    public void setTextColor(int i2) {
        setTextColor(ColorStateList.valueOf(i2));
    }
}
