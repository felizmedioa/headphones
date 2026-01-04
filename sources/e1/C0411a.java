package e1;

import L.c;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import r0.C0696c;

/* renamed from: e1.a  reason: case insensitive filesystem */
public final class C0411a extends C0696c {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f5127b;

    public C0411a(e eVar) {
        this.f5127b = eVar;
    }

    public void onAnimationEnd(Drawable drawable) {
        super.onAnimationEnd(drawable);
        ColorStateList colorStateList = this.f5127b.f5142o;
        if (colorStateList != null) {
            c.setTintList(drawable, colorStateList);
        }
    }

    public void onAnimationStart(Drawable drawable) {
        super.onAnimationStart(drawable);
        e eVar = this.f5127b;
        ColorStateList colorStateList = eVar.f5142o;
        if (colorStateList != null) {
            c.setTint(drawable, colorStateList.getColorForState(eVar.f5146s, colorStateList.getDefaultColor()));
        }
    }
}
