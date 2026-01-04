package W0;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

public final class e extends Property {

    /* renamed from: a  reason: collision with root package name */
    public static final e f1810a;

    /* JADX WARNING: type inference failed for: r0v0, types: [W0.e, android.util.Property] */
    static {
        ? property = new Property(Integer.class, "drawableAlphaCompat");
        new WeakHashMap();
        f1810a = property;
    }

    public final Object get(Object obj) {
        return Integer.valueOf(((Drawable) obj).getAlpha());
    }

    public void set(Drawable drawable, Integer num) {
        drawable.setAlpha(num.intValue());
    }
}
