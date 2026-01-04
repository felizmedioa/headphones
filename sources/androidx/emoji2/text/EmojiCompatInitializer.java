package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.C0290e;
import androidx.lifecycle.C0291f;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import o0.C0608a;
import o0.C0609b;

public class EmojiCompatInitializer implements C0609b {
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.emoji2.text.j, androidx.emoji2.text.q] */
    public final Object b(Context context) {
        ? jVar = new C0245j(new t(context));
        jVar.f3012b = 1;
        if (p.f3019l == null) {
            synchronized (p.f3017j) {
                try {
                    if (p.f3019l == null) {
                        p.f3019l = new p(jVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        C0608a c3 = C0608a.c(context);
        Class<ProcessLifecycleInitializer> cls = ProcessLifecycleInitializer.class;
        c3.getClass();
        synchronized (C0608a.f6375e) {
            try {
                obj = c3.f6376a.get(cls);
                if (obj == null) {
                    obj = c3.b(cls, new HashSet());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        final C0302q lifecycle = ((C0308x) obj).getLifecycle();
        lifecycle.addObserver(new C0291f() {
            public /* bridge */ /* synthetic */ void onCreate(C0308x xVar) {
                C0290e.a(this, xVar);
            }

            public /* bridge */ /* synthetic */ void onDestroy(C0308x xVar) {
                C0290e.b(this, xVar);
            }

            public /* bridge */ /* synthetic */ void onPause(C0308x xVar) {
                C0290e.c(this, xVar);
            }

            /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, java.lang.Runnable] */
            public void onResume(C0308x xVar) {
                Handler handler;
                EmojiCompatInitializer.this.getClass();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = C0237b.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new Object(), 500);
                lifecycle.removeObserver(this);
            }

            public /* bridge */ /* synthetic */ void onStart(C0308x xVar) {
                C0290e.e(this, xVar);
            }

            public /* bridge */ /* synthetic */ void onStop(C0308x xVar) {
                C0290e.f(this, xVar);
            }
        });
    }
}
