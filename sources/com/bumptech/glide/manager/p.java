package com.bumptech.glide.manager;

import B0.g;
import B0.s;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.I;
import androidx.lifecycle.C0302q;
import com.bumptech.glide.c;
import com.bumptech.glide.r;
import java.util.HashMap;

public class p implements Handler.Callback {

    /* renamed from: e  reason: collision with root package name */
    public static final s f4260e = new s(16);

    /* renamed from: a  reason: collision with root package name */
    public volatile r f4261a;

    /* renamed from: b  reason: collision with root package name */
    public final o f4262b;

    /* renamed from: c  reason: collision with root package name */
    public final j f4263c;

    /* renamed from: d  reason: collision with root package name */
    public final g f4264d;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.bumptech.glide.manager.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: com.bumptech.glide.manager.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: com.bumptech.glide.manager.i} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p(com.bumptech.glide.manager.o r2) {
        /*
            r1 = this;
            r1.<init>()
            s.b r0 = new s.b
            r0.<init>()
            if (r2 == 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            B0.s r2 = f4260e
        L_0x000d:
            r1.f4262b = r2
            B0.g r0 = new B0.g
            r0.<init>((com.bumptech.glide.manager.o) r2)
            r1.f4264d = r0
            boolean r2 = H0.C0119w.f1092f
            if (r2 == 0) goto L_0x0025
            boolean r2 = H0.C0119w.f1091e
            if (r2 != 0) goto L_0x001f
            goto L_0x0025
        L_0x001f:
            com.bumptech.glide.manager.i r2 = new com.bumptech.glide.manager.i
            r2.<init>()
            goto L_0x002a
        L_0x0025:
            com.bumptech.glide.manager.f r2 = new com.bumptech.glide.manager.f
            r2.<init>()
        L_0x002a:
            r1.f4263c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.p.<init>(com.bumptech.glide.manager.o):void");
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.bumptech.glide.manager.k, java.lang.Object] */
    public final r b(Context context) {
        if (context != null) {
            char[] cArr = T0.s.f1748a;
            if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
                if (context instanceof I) {
                    return c((I) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return b(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.f4261a == null) {
                synchronized (this) {
                    try {
                        if (this.f4261a == null) {
                            c a3 = c.a(context.getApplicationContext());
                            o oVar = this.f4262b;
                            ? obj = new Object();
                            s sVar = new s(15);
                            Context applicationContext = context.getApplicationContext();
                            ((s) oVar).getClass();
                            this.f4261a = new r(a3, obj, sVar, applicationContext);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f4261a;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public final r c(I i2) {
        boolean z2;
        char[] cArr = T0.s.f1748a;
        boolean z3 = true;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return b(i2.getApplicationContext());
        }
        if (!i2.isDestroyed()) {
            this.f4263c.registerSelf(i2);
            Activity a3 = a(i2);
            if (a3 != null && a3.isFinishing()) {
                z3 = false;
            }
            c a4 = c.a(i2.getApplicationContext());
            C0302q lifecycle = i2.getLifecycle();
            FragmentManager supportFragmentManager = i2.getSupportFragmentManager();
            g gVar = this.f4264d;
            gVar.getClass();
            T0.s.assertMainThread();
            T0.s.assertMainThread();
            HashMap hashMap = (HashMap) gVar.f262b;
            r rVar = (r) hashMap.get(lifecycle);
            if (rVar != null) {
                return rVar;
            }
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
            g gVar2 = new g(gVar, supportFragmentManager, 9, false);
            ((s) ((o) gVar.f263c)).getClass();
            r rVar2 = new r(a4, lifecycleLifecycle, gVar2, i2);
            hashMap.put(lifecycle, rVar2);
            lifecycleLifecycle.addListener(new m(gVar, lifecycle));
            if (z3) {
                rVar2.onStart();
            }
            return rVar2;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    public final boolean handleMessage(Message message) {
        return false;
    }
}
