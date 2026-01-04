package L;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

public abstract class g extends Drawable implements Drawable.Callback, f, e {

    /* renamed from: g  reason: collision with root package name */
    public static final PorterDuff.Mode f1237g = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f1238a;

    /* renamed from: b  reason: collision with root package name */
    public PorterDuff.Mode f1239b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1240c;

    /* renamed from: d  reason: collision with root package name */
    public i f1241d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1242e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f1243f;

    public abstract boolean a();

    /* JADX WARNING: type inference failed for: r0v0, types: [android.graphics.drawable.Drawable$ConstantState, L.i] */
    public final i b() {
        i iVar = this.f1241d;
        ? constantState = new Drawable.ConstantState();
        constantState.f1246c = null;
        constantState.f1247d = f1237g;
        if (iVar != null) {
            constantState.f1244a = iVar.f1244a;
            constantState.f1245b = iVar.f1245b;
            constantState.f1246c = iVar.f1246c;
            constantState.f1247d = iVar.f1247d;
        }
        return constantState;
    }

    public final boolean c(int[] iArr) {
        if (a()) {
            i iVar = this.f1241d;
            ColorStateList colorStateList = iVar.f1246c;
            PorterDuff.Mode mode = iVar.f1247d;
            if (colorStateList == null || mode == null) {
                this.f1240c = false;
                clearColorFilter();
                return false;
            }
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f1240c && colorForState == this.f1238a && mode == this.f1239b)) {
                setColorFilter(colorForState, mode);
                this.f1238a = colorForState;
                this.f1239b = mode;
                this.f1240c = true;
                return true;
            }
        }
        return false;
    }

    public void draw(Canvas canvas) {
        this.f1243f.draw(canvas);
    }

    public final int getChangingConfigurations() {
        int i2;
        int changingConfigurations = super.getChangingConfigurations();
        i iVar = this.f1241d;
        if (iVar != null) {
            i2 = iVar.getChangingConfigurations();
        } else {
            i2 = 0;
        }
        return changingConfigurations | i2 | this.f1243f.getChangingConfigurations();
    }

    public final Drawable.ConstantState getConstantState() {
        i iVar = this.f1241d;
        if (iVar == null || iVar.f1245b == null) {
            return null;
        }
        iVar.f1244a = getChangingConfigurations();
        return this.f1241d;
    }

    public final Drawable getCurrent() {
        return this.f1243f.getCurrent();
    }

    public final int getIntrinsicHeight() {
        return this.f1243f.getIntrinsicHeight();
    }

    public final int getIntrinsicWidth() {
        return this.f1243f.getIntrinsicWidth();
    }

    public final int getLayoutDirection() {
        return c.a(this.f1243f);
    }

    public final int getMinimumHeight() {
        return this.f1243f.getMinimumHeight();
    }

    public final int getMinimumWidth() {
        return this.f1243f.getMinimumWidth();
    }

    public final int getOpacity() {
        return this.f1243f.getOpacity();
    }

    public final boolean getPadding(Rect rect) {
        return this.f1243f.getPadding(rect);
    }

    public final int[] getState() {
        return this.f1243f.getState();
    }

    public final Region getTransparentRegion() {
        return this.f1243f.getTransparentRegion();
    }

    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public final boolean isAutoMirrored() {
        return this.f1243f.isAutoMirrored();
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        i iVar;
        if (!a() || (iVar = this.f1241d) == null) {
            colorStateList = null;
        } else {
            colorStateList = iVar.f1246c;
        }
        if ((colorStateList == null || !colorStateList.isStateful()) && !this.f1243f.isStateful()) {
            return false;
        }
        return true;
    }

    public void jumpToCurrentState() {
        this.f1243f.jumpToCurrentState();
    }

    public final Drawable mutate() {
        Drawable.ConstantState constantState;
        if (!this.f1242e && super.mutate() == this) {
            this.f1241d = b();
            Drawable drawable = this.f1243f;
            if (drawable != null) {
                drawable.mutate();
            }
            i iVar = this.f1241d;
            if (iVar != null) {
                Drawable drawable2 = this.f1243f;
                if (drawable2 != null) {
                    constantState = drawable2.getConstantState();
                } else {
                    constantState = null;
                }
                iVar.f1245b = constantState;
            }
            this.f1242e = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1243f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public final boolean onLayoutDirectionChanged(int i2) {
        return c.b(this.f1243f, i2);
    }

    public final boolean onLevelChange(int i2) {
        return this.f1243f.setLevel(i2);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        scheduleSelf(runnable, j2);
    }

    public void setAlpha(int i2) {
        this.f1243f.setAlpha(i2);
    }

    public void setAutoMirrored(boolean z2) {
        c.setAutoMirrored(this.f1243f, z2);
    }

    public void setChangingConfigurations(int i2) {
        this.f1243f.setChangingConfigurations(i2);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f1243f.setColorFilter(colorFilter);
    }

    public void setDither(boolean z2) {
        this.f1243f.setDither(z2);
    }

    public void setFilterBitmap(boolean z2) {
        this.f1243f.setFilterBitmap(z2);
    }

    public boolean setState(int[] iArr) {
        boolean state = this.f1243f.setState(iArr);
        if (c(iArr) || state) {
            return true;
        }
        return false;
    }

    public void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f1241d.f1246c = colorStateList;
        c(this.f1243f.getState());
    }

    public void setTintMode(PorterDuff.Mode mode) {
        this.f1241d.f1247d = mode;
        c(this.f1243f.getState());
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        if (super.setVisible(z2, z3) || this.f1243f.setVisible(z2, z3)) {
            return true;
        }
        return false;
    }

    public final void setWrappedDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1243f;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f1243f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            i iVar = this.f1241d;
            if (iVar != null) {
                iVar.f1245b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
