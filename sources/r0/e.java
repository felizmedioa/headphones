package r0;

import android.graphics.drawable.Drawable;

public final class e implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f6740a;

    public e(i iVar) {
        this.f6740a = iVar;
    }

    public void invalidateDrawable(Drawable drawable) {
        this.f6740a.invalidateSelf();
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        this.f6740a.scheduleSelf(runnable, j2);
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f6740a.unscheduleSelf(runnable);
    }
}
