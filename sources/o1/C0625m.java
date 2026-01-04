package o1;

import V0.a;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.d;

/* renamed from: o1.m  reason: case insensitive filesystem */
public class C0625m extends d {

    /* renamed from: p  reason: collision with root package name */
    public Drawable f6488p;

    /* renamed from: q  reason: collision with root package name */
    public final Rect f6489q;

    /* renamed from: r  reason: collision with root package name */
    public final Rect f6490r;

    /* renamed from: s  reason: collision with root package name */
    public int f6491s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f6492t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f6493u;

    public C0625m(Context context) {
        this(context, (AttributeSet) null);
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f6488p;
        if (drawable != null) {
            if (this.f6493u) {
                this.f6493u = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z2 = this.f6492t;
                Rect rect = this.f6489q;
                if (z2) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i2 = this.f6491s;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f6490r;
                Gravity.apply(i2, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @TargetApi(21)
    public void drawableHotspotChanged(float f2, float f3) {
        super.drawableHotspotChanged(f2, f3);
        Drawable drawable = this.f6488p;
        if (drawable != null) {
            drawable.setHotspot(f2, f3);
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f6488p;
        if (drawable != null && drawable.isStateful()) {
            this.f6488p.setState(getDrawableState());
        }
    }

    public Drawable getForeground() {
        return this.f6488p;
    }

    public int getForegroundGravity() {
        return this.f6491s;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f6488p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        boolean z3 = z2;
        this.f6493u = z3 | this.f6493u;
    }

    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f6493u = true;
    }

    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f6488p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
                unscheduleDrawable(this.f6488p);
            }
            this.f6488p = drawable;
            this.f6493u = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f6491s == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    public void setForegroundGravity(int i2) {
        if (this.f6491s != i2) {
            if ((8388615 & i2) == 0) {
                i2 |= 8388611;
            }
            if ((i2 & 112) == 0) {
                i2 |= 48;
            }
            this.f6491s = i2;
            if (i2 == 119 && this.f6488p != null) {
                this.f6488p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f6488p) {
            return true;
        }
        return false;
    }

    public C0625m(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C0625m(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f6489q = new Rect();
        this.f6490r = new Rect();
        this.f6491s = 119;
        this.f6492t = true;
        this.f6493u = false;
        TypedArray d3 = F.d(context, attributeSet, a.f1791p, i2, 0, new int[0]);
        this.f6491s = d3.getInt(1, this.f6491s);
        Drawable drawable = d3.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f6492t = d3.getBoolean(2, true);
        d3.recycle();
    }
}
