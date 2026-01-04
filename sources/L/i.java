package L;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

public final class i extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public int f1244a;

    /* renamed from: b  reason: collision with root package name */
    public Drawable.ConstantState f1245b;

    /* renamed from: c  reason: collision with root package name */
    public ColorStateList f1246c;

    /* renamed from: d  reason: collision with root package name */
    public PorterDuff.Mode f1247d;

    public final int getChangingConfigurations() {
        int i2;
        int i3 = this.f1244a;
        Drawable.ConstantState constantState = this.f1245b;
        if (constantState != null) {
            i2 = constantState.getChangingConfigurations();
        } else {
            i2 = 0;
        }
        return i3 | i2;
    }

    public final Drawable newDrawable() {
        return newDrawable((Resources) null);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [L.g, android.graphics.drawable.Drawable] */
    public final Drawable newDrawable(Resources resources) {
        ? drawable = new Drawable();
        drawable.f1241d = this;
        Drawable.ConstantState constantState = this.f1245b;
        if (constantState != null) {
            drawable.setWrappedDrawable(constantState.newDrawable(resources));
        }
        h.d();
        return drawable;
    }
}
