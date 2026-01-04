package g;

import android.graphics.drawable.Drawable;

/* renamed from: g.y  reason: case insensitive filesystem */
public final class C0450y implements C0430d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f5448a;

    public C0450y(M m2) {
        this.f5448a = m2;
    }

    public void setActionBarDescription(int i2) {
        M m2 = this.f5448a;
        m2.w();
        C0427a aVar = m2.f5328o;
        if (aVar != null) {
            aVar.setHomeActionContentDescription(i2);
        }
    }

    public void setActionBarUpIndicator(Drawable drawable, int i2) {
        M m2 = this.f5448a;
        m2.w();
        C0427a aVar = m2.f5328o;
        if (aVar != null) {
            aVar.setHomeAsUpIndicator(drawable);
            aVar.setHomeActionContentDescription(i2);
        }
    }
}
