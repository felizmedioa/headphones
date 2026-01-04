package Z1;

import F1.i;
import F1.j;
import F1.k;
import Q1.l;
import Y1.C0192i;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

public abstract class g {
    private static volatile Choreographer choreographer;

    static {
        Object obj;
        Object obj2 = null;
        try {
            int i2 = j.f937a;
            obj = new c(a(Looper.getMainLooper()), (String) null, 2, (Q1.g) null);
        } catch (Throwable th) {
            int i3 = j.f937a;
            obj = k.a(th);
        }
        if (!(obj instanceof i)) {
            obj2 = obj;
        }
        e eVar = (e) obj2;
    }

    public static final Handler a(Looper looper) {
        Class<Looper> cls = Looper.class;
        Class<Handler> cls2 = Handler.class;
        if (Build.VERSION.SDK_INT >= 28) {
            Object invoke = cls2.getDeclaredMethod("createAsync", new Class[]{cls}).invoke((Object) null, new Object[]{looper});
            l.checkNotNull(invoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) invoke;
        }
        try {
            return cls2.getDeclaredConstructor(new Class[]{cls, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }

    public static final void access$postFrameCallback(Choreographer choreographer2, C0192i iVar) {
        choreographer2.postFrameCallback(new f(iVar));
    }

    public static final void access$updateChoreographerAndPostFrameCallback(C0192i iVar) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            l.checkNotNull(choreographer2);
            choreographer = choreographer2;
        }
        choreographer2.postFrameCallback(new f(iVar));
    }

    public static /* synthetic */ void getMain$annotations() {
    }
}
