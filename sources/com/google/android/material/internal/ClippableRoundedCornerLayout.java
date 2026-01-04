package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;

public class ClippableRoundedCornerLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public Path f4699a;

    /* renamed from: b  reason: collision with root package name */
    public float f4700b;

    public ClippableRoundedCornerLayout(Context context) {
        super(context);
    }

    public final void dispatchDraw(Canvas canvas) {
        if (this.f4699a == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f4699a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    public float getCornerRadius() {
        return this.f4700b;
    }

    public void resetClipBoundsAndCornerRadius() {
        this.f4699a = null;
        this.f4700b = 0.0f;
        invalidate();
    }

    public void updateClipBoundsAndCornerRadius(Rect rect, float f2) {
        updateClipBoundsAndCornerRadius((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, f2);
    }

    public void updateCornerRadius(float f2) {
        updateClipBoundsAndCornerRadius((float) getLeft(), (float) getTop(), (float) getRight(), (float) getBottom(), f2);
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void updateClipBoundsAndCornerRadius(float f2, float f3, float f4, float f5, float f6) {
        updateClipBoundsAndCornerRadius(new RectF(f2, f3, f4, f5), f6);
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public void updateClipBoundsAndCornerRadius(RectF rectF, float f2) {
        if (this.f4699a == null) {
            this.f4699a = new Path();
        }
        this.f4700b = f2;
        this.f4699a.reset();
        this.f4699a.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        this.f4699a.close();
        invalidate();
    }
}
