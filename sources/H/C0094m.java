package H;

import android.util.Log;
import java.lang.reflect.Method;

/* renamed from: H.m  reason: case insensitive filesystem */
public final class C0094m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f1007a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1008b;

    public C0094m(Object obj, Object obj2) {
        this.f1007a = obj;
        this.f1008b = obj2;
    }

    public void run() {
        try {
            Method method = C0096o.f1018d;
            Object obj = this.f1008b;
            Object obj2 = this.f1007a;
            if (method != null) {
                method.invoke(obj2, new Object[]{obj, Boolean.FALSE, "AppCompat recreation"});
                return;
            }
            C0096o.f1019e.invoke(obj2, new Object[]{obj, Boolean.FALSE});
        } catch (RuntimeException e2) {
            if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                throw e2;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
