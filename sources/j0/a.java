package J0;

import T0.s;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import z0.C0831I;

public final class a implements C0831I {

    /* renamed from: a  reason: collision with root package name */
    public final AnimatedImageDrawable f1176a;

    public a(AnimatedImageDrawable animatedImageDrawable) {
        this.f1176a = animatedImageDrawable;
    }

    public final int b() {
        return s.c(Bitmap.Config.ARGB_8888) * this.f1176a.getIntrinsicHeight() * this.f1176a.getIntrinsicWidth() * 2;
    }

    public final Class c() {
        return Drawable.class;
    }

    public final Object get() {
        return this.f1176a;
    }

    public void recycle() {
        this.f1176a.stop();
        this.f1176a.clearAnimationCallbacks();
    }
}
