package androidx.lifecycle;

import Q1.l;
import android.app.Application;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.lifecycle.u  reason: case insensitive filesystem */
public abstract class C0305u {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicBoolean f3492a = new AtomicBoolean(false);

    public static final void init(Context context) {
        l.checkNotNullParameter(context, "context");
        if (!f3492a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            l.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0304t());
        }
    }
}
