package r0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

public class h extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable.ConstantState f6746a;

    public h(Drawable.ConstantState constantState) {
        this.f6746a = constantState;
    }

    public final boolean canApplyTheme() {
        return this.f6746a.canApplyTheme();
    }

    public final int getChangingConfigurations() {
        return this.f6746a.getChangingConfigurations();
    }

    public final Drawable newDrawable() {
        i iVar = new i((Context) null);
        Drawable newDrawable = this.f6746a.newDrawable();
        iVar.f6754a = newDrawable;
        newDrawable.setCallback(iVar.f6752f);
        return iVar;
    }

    public final Drawable newDrawable(Resources resources) {
        i iVar = new i((Context) null);
        Drawable newDrawable = this.f6746a.newDrawable(resources);
        iVar.f6754a = newDrawable;
        newDrawable.setCallback(iVar.f6752f);
        return iVar;
    }

    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        i iVar = new i((Context) null);
        Drawable newDrawable = this.f6746a.newDrawable(resources, theme);
        iVar.f6754a = newDrawable;
        newDrawable.setCallback(iVar.f6752f);
        return iVar;
    }
}
