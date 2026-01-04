package Q;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f1456a;

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                f1456a = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", new Class[]{Locale.class});
            } catch (Exception e2) {
                throw new IllegalStateException(e2);
            }
        }
    }

    public static String a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return e.c(e.a(e.b(locale)));
        }
        try {
            return d.a((Locale) f1456a.invoke((Object) null, new Object[]{locale}));
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
            return d.a(locale);
        } catch (IllegalAccessException e3) {
            Log.w("ICUCompat", e3);
            return d.a(locale);
        }
    }
}
