package i;

import android.graphics.drawable.Drawable;

/* renamed from: i.j  reason: case insensitive filesystem */
public final class C0480j implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    public Drawable.Callback f5498a;

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = this.f5498a;
        if (callback != null) {
            callback.scheduleDrawable(drawable, runnable, j2);
        }
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = this.f5498a;
        if (callback != null) {
            callback.unscheduleDrawable(drawable, runnable);
        }
    }

    public void invalidateDrawable(Drawable drawable) {
    }
}
