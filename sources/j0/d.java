package J0;

import android.graphics.drawable.Drawable;

public final class d extends c {
    public final int b() {
        Drawable drawable = this.f1179a;
        return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
    }

    public final Class c() {
        return this.f1179a.getClass();
    }

    public void recycle() {
    }
}
