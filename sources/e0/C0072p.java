package E0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.d;

/* renamed from: E0.p  reason: case insensitive filesystem */
public final class C0072p implements L, C0074s {

    /* renamed from: a  reason: collision with root package name */
    public final Context f879a;

    public C0072p(Context context) {
        this.f879a = context;
    }

    public final Class a() {
        return Drawable.class;
    }

    public final K b(S s2) {
        return new C0075t(this.f879a, (C0074s) this);
    }

    public final Object c(Resources resources, int i2, Resources.Theme theme) {
        Context context = this.f879a;
        return d.v(context, context, i2, theme);
    }

    public void close(Drawable drawable) {
    }

    public void teardown() {
    }
}
