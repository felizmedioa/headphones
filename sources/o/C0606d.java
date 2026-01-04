package o;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: o.d  reason: case insensitive filesystem */
public class C0606d extends C0607e {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6371a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f6372b = Executors.newFixedThreadPool(4, new C0604b());

    /* renamed from: c  reason: collision with root package name */
    public volatile Handler f6373c;

    public static Handler b(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return C0605c.a(looper);
        }
        Class<Handler> cls = Handler.class;
        try {
            return cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    public final boolean a() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public void executeOnDiskIO(Runnable runnable) {
        this.f6372b.execute(runnable);
    }

    public void postToMainThread(Runnable runnable) {
        if (this.f6373c == null) {
            synchronized (this.f6371a) {
                try {
                    if (this.f6373c == null) {
                        this.f6373c = b(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f6373c.post(runnable);
    }
}
