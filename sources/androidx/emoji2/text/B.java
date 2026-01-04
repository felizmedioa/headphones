package androidx.emoji2.text;

import P.h;
import P.n;
import P.o;
import R.g;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.y;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class B implements n {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2969a;

    /* renamed from: b  reason: collision with root package name */
    public final h f2970b;

    /* renamed from: c  reason: collision with root package name */
    public final y.a f2971c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2972d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public Handler f2973e;

    /* renamed from: f  reason: collision with root package name */
    public Executor f2974f;

    /* renamed from: g  reason: collision with root package name */
    public ThreadPoolExecutor f2975g;
    public y.b h;

    /* renamed from: i  reason: collision with root package name */
    public o f2976i;

    /* renamed from: j  reason: collision with root package name */
    public A f2977j;

    /* renamed from: k  reason: collision with root package name */
    public z f2978k;

    public B(Context context, h hVar, y.a aVar) {
        g.b(context, "Context cannot be null");
        g.b(hVar, "FontRequest cannot be null");
        this.f2969a = context.getApplicationContext();
        this.f2970b = hVar;
        this.f2971c = aVar;
    }

    public final void a() {
        synchronized (this.f2972d) {
            try {
                this.f2976i = null;
                A a3 = this.f2977j;
                if (a3 != null) {
                    this.f2971c.unregisterObserver(this.f2969a, a3);
                    this.f2977j = null;
                }
                Handler handler = this.f2973e;
                if (handler != null) {
                    handler.removeCallbacks(this.f2978k);
                }
                this.f2973e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f2975g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f2974f = null;
                this.f2975g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f2972d) {
            try {
                if (this.f2976i != null) {
                    if (this.f2974f == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new C0236a("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.f2975g = threadPoolExecutor;
                        this.f2974f = threadPoolExecutor;
                    }
                    this.f2974f.execute(new z(this, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final o c() {
        try {
            y.a aVar = this.f2971c;
            Context context = this.f2969a;
            h hVar = this.f2970b;
            aVar.getClass();
            n a3 = P.g.a(context, hVar);
            int i2 = a3.f1371a;
            if (i2 == 0) {
                o[] oVarArr = a3.f1372b;
                if (oVarArr != null && oVarArr.length != 0) {
                    return oVarArr[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            throw new RuntimeException("fetchFonts failed (" + i2 + ")");
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }

    public final void d(Uri uri, long j2) {
        synchronized (this.f2972d) {
            try {
                Handler handler = this.f2973e;
                if (handler == null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = C0237b.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    this.f2973e = handler;
                }
                if (this.f2977j == null) {
                    A a3 = new A(this, handler);
                    this.f2977j = a3;
                    this.f2971c.registerObserver(this.f2969a, uri, a3);
                }
                if (this.f2978k == null) {
                    this.f2978k = new z(this, 1);
                }
                handler.postDelayed(this.f2978k, j2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void load(o oVar) {
        g.b(oVar, "LoaderCallback cannot be null");
        synchronized (this.f2972d) {
            this.f2976i = oVar;
        }
        b();
    }

    public void setExecutor(Executor executor) {
        synchronized (this.f2972d) {
            this.f2974f = executor;
        }
    }

    public void setRetryPolicy(y.b bVar) {
        synchronized (this.f2972d) {
            this.h = bVar;
        }
    }
}
