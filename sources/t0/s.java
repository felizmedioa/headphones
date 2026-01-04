package T0;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collection;

public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f1748a = "0123456789abcdef".toCharArray();

    /* renamed from: b  reason: collision with root package name */
    public static final char[] f1749b = new char[64];

    /* renamed from: c  reason: collision with root package name */
    public static volatile Handler f1750c;

    public static boolean a(Object obj, Object obj2) {
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    public static void assertBackgroundThread() {
        boolean z2;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    public static void assertMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static int b(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        } else {
            throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
        }
    }

    public static int c(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i2 = r.f1747a[config.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (!(i2 == 2 || i2 == 3)) {
                if (i2 != 4) {
                    return 4;
                }
                return 8;
            }
        }
        return i3;
    }

    public static ArrayList d(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object next : collection) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static Handler e() {
        if (f1750c == null) {
            synchronized (s.class) {
                try {
                    if (f1750c == null) {
                        f1750c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1750c;
    }

    public static int f(int i2, int i3) {
        return (i3 * 31) + i2;
    }

    public static int g(int i2, Object obj) {
        int i3;
        if (obj == null) {
            i3 = 0;
        } else {
            i3 = obj.hashCode();
        }
        return f(i3, i2);
    }

    public static boolean h(int i2, int i3) {
        if (i2 <= 0 && i2 != Integer.MIN_VALUE) {
            return false;
        }
        if (i3 > 0 || i3 == Integer.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public static void postOnUiThread(Runnable runnable) {
        e().post(runnable);
    }

    public static void removeCallbacksOnUiThread(Runnable runnable) {
        e().removeCallbacks(runnable);
    }
}
