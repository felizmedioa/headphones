package o;

import android.os.Handler;
import android.os.Looper;

/* renamed from: o.c  reason: case insensitive filesystem */
public abstract class C0605c {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
