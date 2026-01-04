package r0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

public class s extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable.ConstantState f6804a;

    public s(Drawable.ConstantState constantState) {
        this.f6804a = constantState;
    }

    public final boolean canApplyTheme() {
        return this.f6804a.canApplyTheme();
    }

    public int getChangingConfigurations() {
        return this.f6804a.getChangingConfigurations();
    }

    public final Drawable newDrawable() {
        t tVar = new t();
        tVar.f6754a = (VectorDrawable) this.f6804a.newDrawable();
        return tVar;
    }

    public final Drawable newDrawable(Resources resources) {
        t tVar = new t();
        tVar.f6754a = (VectorDrawable) this.f6804a.newDrawable(resources);
        return tVar;
    }

    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        t tVar = new t();
        tVar.f6754a = (VectorDrawable) this.f6804a.newDrawable(resources, theme);
        return tVar;
    }
}
