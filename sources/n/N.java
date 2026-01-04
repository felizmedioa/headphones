package n;

import L.c;
import S.C0167x0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.AbsSeekBar;
import f.C0412a;

public final class N extends I {

    /* renamed from: e  reason: collision with root package name */
    public final M f6010e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f6011f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f6012g = null;
    public PorterDuff.Mode h = null;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6013i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6014j = false;

    public N(M m2) {
        super((AbsSeekBar) m2);
        this.f6010e = m2;
    }

    public final void b(AttributeSet attributeSet, int i2) {
        super.b(attributeSet, i2);
        M m2 = this.f6010e;
        Context context = m2.getContext();
        int[] iArr = C0412a.f5161g;
        A1 e2 = A1.e(context, attributeSet, iArr, i2, 0);
        C0167x0.saveAttributeDataForStyleable(m2, m2.getContext(), iArr, attributeSet, e2.f5931b, i2, 0);
        Drawable c3 = e2.c(0);
        if (c3 != null) {
            m2.setThumb(c3);
        }
        Drawable b3 = e2.b(1);
        Drawable drawable = this.f6011f;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
        this.f6011f = b3;
        if (b3 != null) {
            b3.setCallback(m2);
            c.b(b3, m2.getLayoutDirection());
            if (b3.isStateful()) {
                b3.setState(m2.getDrawableState());
            }
            e();
        }
        m2.invalidate();
        TypedArray typedArray = e2.f5931b;
        if (typedArray.hasValue(3)) {
            this.h = C0595z0.c(typedArray.getInt(3, -1), this.h);
            this.f6014j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f6012g = e2.a(2);
            this.f6013i = true;
        }
        e2.recycle();
        e();
    }

    public final void e() {
        Drawable drawable = this.f6011f;
        if (drawable == null) {
            return;
        }
        if (this.f6013i || this.f6014j) {
            Drawable d3 = c.d(drawable.mutate());
            this.f6011f = d3;
            if (this.f6013i) {
                c.setTintList(d3, this.f6012g);
            }
            if (this.f6014j) {
                c.setTintMode(this.f6011f, this.h);
            }
            if (this.f6011f.isStateful()) {
                this.f6011f.setState(this.f6010e.getDrawableState());
            }
        }
    }

    public final void f(Canvas canvas) {
        int i2;
        if (this.f6011f != null) {
            M m2 = this.f6010e;
            int max = m2.getMax();
            int i3 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f6011f.getIntrinsicWidth();
                int intrinsicHeight = this.f6011f.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i2 = intrinsicWidth / 2;
                } else {
                    i2 = 1;
                }
                if (intrinsicHeight >= 0) {
                    i3 = intrinsicHeight / 2;
                }
                this.f6011f.setBounds(-i2, -i3, i2, i3);
                float width = ((float) ((m2.getWidth() - m2.getPaddingLeft()) - m2.getPaddingRight())) / ((float) max);
                int save = canvas.save();
                canvas.translate((float) m2.getPaddingLeft(), (float) (m2.getHeight() / 2));
                for (int i4 = 0; i4 <= max; i4++) {
                    this.f6011f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
