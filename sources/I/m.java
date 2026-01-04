package i;

import L.c;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

public class m extends Drawable implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f5544a;

    public m(Drawable drawable) {
        setDrawable(drawable);
    }

    public void draw(Canvas canvas) {
        this.f5544a.draw(canvas);
    }

    public final int getChangingConfigurations() {
        return this.f5544a.getChangingConfigurations();
    }

    public final Drawable getCurrent() {
        return this.f5544a.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.f5544a.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.f5544a.getIntrinsicWidth();
    }

    public final int getMinimumHeight() {
        return this.f5544a.getMinimumHeight();
    }

    public final int getMinimumWidth() {
        return this.f5544a.getMinimumWidth();
    }

    public final int getOpacity() {
        return this.f5544a.getOpacity();
    }

    public final boolean getPadding(Rect rect) {
        return this.f5544a.getPadding(rect);
    }

    public final int[] getState() {
        return this.f5544a.getState();
    }

    public final Region getTransparentRegion() {
        return this.f5544a.getTransparentRegion();
    }

    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public final boolean isAutoMirrored() {
        return this.f5544a.isAutoMirrored();
    }

    public final boolean isStateful() {
        return this.f5544a.isStateful();
    }

    public void jumpToCurrentState() {
        this.f5544a.jumpToCurrentState();
    }

    public final void onBoundsChange(Rect rect) {
        this.f5544a.setBounds(rect);
    }

    public final boolean onLevelChange(int i2) {
        return this.f5544a.setLevel(i2);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        scheduleSelf(runnable, j2);
    }

    public void setAlpha(int i2) {
        this.f5544a.setAlpha(i2);
    }

    public void setAutoMirrored(boolean z2) {
        c.setAutoMirrored(this.f5544a, z2);
    }

    public void setChangingConfigurations(int i2) {
        this.f5544a.setChangingConfigurations(i2);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f5544a.setColorFilter(colorFilter);
    }

    public void setDither(boolean z2) {
        this.f5544a.setDither(z2);
    }

    public void setDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5544a;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f5544a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    public void setFilterBitmap(boolean z2) {
        this.f5544a.setFilterBitmap(z2);
    }

    public void setHotspot(float f2, float f3) {
        c.setHotspot(this.f5544a, f2, f3);
    }

    public void setHotspotBounds(int i2, int i3, int i4, int i5) {
        c.setHotspotBounds(this.f5544a, i2, i3, i4, i5);
    }

    public boolean setState(int[] iArr) {
        return this.f5544a.setState(iArr);
    }

    public void setTint(int i2) {
        c.setTint(this.f5544a, i2);
    }

    public void setTintList(ColorStateList colorStateList) {
        c.setTintList(this.f5544a, colorStateList);
    }

    public void setTintMode(PorterDuff.Mode mode) {
        c.setTintMode(this.f5544a, mode);
    }

    public boolean setVisible(boolean z2, boolean z3) {
        if (super.setVisible(z2, z3) || this.f5544a.setVisible(z2, z3)) {
            return true;
        }
        return false;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
