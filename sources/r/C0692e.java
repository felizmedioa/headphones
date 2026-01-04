package r;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: r.e  reason: case insensitive filesystem */
public final class C0692e extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public float f6717a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f6718b;

    /* renamed from: c  reason: collision with root package name */
    public final RectF f6719c;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f6720d;

    /* renamed from: e  reason: collision with root package name */
    public float f6721e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6722f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6723g = true;
    public ColorStateList h;

    /* renamed from: i  reason: collision with root package name */
    public PorterDuffColorFilter f6724i;

    /* renamed from: j  reason: collision with root package name */
    public ColorStateList f6725j;

    /* renamed from: k  reason: collision with root package name */
    public PorterDuff.Mode f6726k = PorterDuff.Mode.SRC_IN;

    public C0692e(float f2, ColorStateList colorStateList) {
        this.f6717a = f2;
        Paint paint = new Paint(5);
        this.f6718b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.h.getDefaultColor()));
        this.f6719c = new RectF();
        this.f6720d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f6719c;
        rectF.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        Rect rect2 = this.f6720d;
        rect2.set(rect);
        if (this.f6722f) {
            rect2.inset((int) Math.ceil((double) C0693f.a(this.f6721e, this.f6717a, this.f6723g)), (int) Math.ceil((double) C0693f.b(this.f6721e, this.f6717a, this.f6723g)));
            rectF.set(rect2);
        }
    }

    public void draw(Canvas canvas) {
        boolean z2;
        Paint paint = this.f6718b;
        if (this.f6724i == null || paint.getColorFilter() != null) {
            z2 = false;
        } else {
            paint.setColorFilter(this.f6724i);
            z2 = true;
        }
        RectF rectF = this.f6719c;
        float f2 = this.f6717a;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        if (z2) {
            paint.setColorFilter((ColorFilter) null);
        }
    }

    public final int getOpacity() {
        return -3;
    }

    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f6720d, this.f6717a);
    }

    public final boolean isStateful() {
        ColorStateList colorStateList = this.f6725j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.h;
        if ((colorStateList2 == null || !colorStateList2.isStateful()) && !super.isStateful()) {
            return false;
        }
        return true;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    public final boolean onStateChange(int[] iArr) {
        boolean z2;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f6718b;
        if (colorForState != paint.getColor()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f6725j;
        if (colorStateList2 == null || (mode = this.f6726k) == null) {
            return z2;
        }
        this.f6724i = a(colorStateList2, mode);
        return true;
    }

    public void setAlpha(int i2) {
        this.f6718b.setAlpha(i2);
    }

    public void setColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.h = colorStateList;
        this.f6718b.setColor(colorStateList.getColorForState(getState(), this.h.getDefaultColor()));
        invalidateSelf();
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f6718b.setColorFilter(colorFilter);
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f6725j = colorStateList;
        this.f6724i = a(colorStateList, this.f6726k);
        invalidateSelf();
    }

    public void setTintMode(PorterDuff.Mode mode) {
        this.f6726k = mode;
        this.f6724i = a(this.f6725j, mode);
        invalidateSelf();
    }
}
