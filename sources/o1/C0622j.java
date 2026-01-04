package o1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* renamed from: o1.j  reason: case insensitive filesystem */
public class C0622j extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f6477a;

    /* renamed from: b  reason: collision with root package name */
    public final Drawable f6478b;

    /* renamed from: c  reason: collision with root package name */
    public final float[] f6479c = new float[2];

    /* renamed from: d  reason: collision with root package name */
    public float f6480d;

    public C0622j(Drawable drawable, Drawable drawable2) {
        this.f6477a = drawable.getConstantState().newDrawable().mutate();
        Drawable mutate = drawable2.getConstantState().newDrawable().mutate();
        this.f6478b = mutate;
        mutate.setAlpha(0);
    }

    public void draw(Canvas canvas) {
        this.f6477a.draw(canvas);
        this.f6478b.draw(canvas);
    }

    public final int getIntrinsicHeight() {
        return Math.max(this.f6477a.getIntrinsicHeight(), this.f6478b.getIntrinsicHeight());
    }

    public final int getIntrinsicWidth() {
        return Math.max(this.f6477a.getIntrinsicWidth(), this.f6478b.getIntrinsicWidth());
    }

    public final int getMinimumHeight() {
        return Math.max(this.f6477a.getMinimumHeight(), this.f6478b.getMinimumHeight());
    }

    public final int getMinimumWidth() {
        return Math.max(this.f6477a.getMinimumWidth(), this.f6478b.getMinimumWidth());
    }

    public final int getOpacity() {
        return -3;
    }

    public final boolean isStateful() {
        if (this.f6477a.isStateful() || this.f6478b.isStateful()) {
            return true;
        }
        return false;
    }

    public void setAlpha(int i2) {
        float f2 = this.f6480d;
        Drawable drawable = this.f6478b;
        Drawable drawable2 = this.f6477a;
        if (f2 <= 0.5f) {
            drawable2.setAlpha(i2);
            drawable.setAlpha(0);
        } else {
            drawable2.setAlpha(0);
            drawable.setAlpha(i2);
        }
        invalidateSelf();
    }

    public void setBounds(int i2, int i3, int i4, int i5) {
        super.setBounds(i2, i3, i4, i5);
        this.f6477a.setBounds(i2, i3, i4, i5);
        this.f6478b.setBounds(i2, i3, i4, i5);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f6477a.setColorFilter(colorFilter);
        this.f6478b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f2) {
        if (this.f6480d != f2) {
            this.f6480d = f2;
            float[] fArr = this.f6479c;
            G.a(f2, fArr);
            this.f6477a.setAlpha((int) (fArr[0] * 255.0f));
            this.f6478b.setAlpha((int) (fArr[1] * 255.0f));
            invalidateSelf();
        }
    }

    public final boolean setState(int[] iArr) {
        boolean state = this.f6477a.setState(iArr);
        boolean state2 = this.f6478b.setState(iArr);
        if (state || state2) {
            return true;
        }
        return false;
    }
}
