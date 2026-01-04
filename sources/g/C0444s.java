package g;

import O.h;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import l.C0496a;
import l.C0497b;
import n.O1;
import s.C0700c;
import s.C0704g;

/* renamed from: g.s  reason: case insensitive filesystem */
public abstract class C0444s {

    /* renamed from: a  reason: collision with root package name */
    public static final C0443q f5435a = new C0443q(new Object());

    /* renamed from: b  reason: collision with root package name */
    public static int f5436b = -100;

    /* renamed from: c  reason: collision with root package name */
    public static h f5437c = null;

    /* renamed from: d  reason: collision with root package name */
    public static h f5438d = null;

    /* renamed from: e  reason: collision with root package name */
    public static Boolean f5439e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f5440f = false;

    /* renamed from: g  reason: collision with root package name */
    public static final C0700c f5441g = new C0700c();
    public static final Object h = new Object();

    /* renamed from: i  reason: collision with root package name */
    public static final Object f5442i = new Object();

    public static void b() {
        h hVar;
        Iterator it = f5441g.iterator();
        while (true) {
            C0704g gVar = (C0704g) it;
            if (gVar.hasNext()) {
                C0444s sVar = (C0444s) ((WeakReference) gVar.next()).get();
                if (sVar != null) {
                    M m2 = (M) sVar;
                    Context context = m2.f5324k;
                    if (d(context) && (hVar = f5437c) != null && !hVar.equals(f5438d)) {
                        f5435a.execute(new C0440n(context, 1));
                    }
                    m2.i(true, true);
                }
            } else {
                return;
            }
        }
    }

    public static Object c() {
        Context context;
        Iterator it = f5441g.iterator();
        while (true) {
            C0704g gVar = (C0704g) it;
            if (!gVar.hasNext()) {
                return null;
            }
            C0444s sVar = (C0444s) ((WeakReference) gVar.next()).get();
            if (sVar != null && (context = ((M) sVar).f5324k) != null) {
                return context.getSystemService("locale");
            }
        }
    }

    public static boolean d(Context context) {
        int i2;
        if (f5439e == null) {
            try {
                int i3 = S.f5354a;
                if (Build.VERSION.SDK_INT >= 24) {
                    i2 = Q.a() | 128;
                } else {
                    i2 = 640;
                }
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, S.class), i2).metaData;
                if (bundle != null) {
                    f5439e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f5439e = Boolean.FALSE;
            }
        }
        return f5439e.booleanValue();
    }

    public static void e(M m2) {
        synchronized (h) {
            try {
                Iterator it = f5441g.iterator();
                while (true) {
                    C0704g gVar = (C0704g) it;
                    if (gVar.hasNext()) {
                        C0444s sVar = (C0444s) ((WeakReference) gVar.next()).get();
                        if (sVar == m2 || sVar == null) {
                            it.remove();
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void h(android.content.Context r3) {
        /*
            boolean r0 = d(r3)
            if (r0 != 0) goto L_0x0007
            goto L_0x001c
        L_0x0007:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L_0x001d
            boolean r0 = f5440f
            if (r0 != 0) goto L_0x001c
            g.q r0 = f5435a
            g.n r1 = new g.n
            r2 = 0
            r1.<init>(r3, r2)
            r0.execute(r1)
        L_0x001c:
            return
        L_0x001d:
            java.lang.Object r0 = f5442i
            monitor-enter(r0)
            O.h r1 = f5437c     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0046
            O.h r1 = f5438d     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0035
            java.lang.String r3 = H.C0097p.a(r3)     // Catch:{ all -> 0x0033 }
            O.h r3 = O.h.b(r3)     // Catch:{ all -> 0x0033 }
            f5438d = r3     // Catch:{ all -> 0x0033 }
            goto L_0x0035
        L_0x0033:
            r3 = move-exception
            goto L_0x005d
        L_0x0035:
            O.h r3 = f5438d     // Catch:{ all -> 0x0033 }
            O.j r3 = r3.f1319a     // Catch:{ all -> 0x0033 }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0033 }
            if (r3 == 0) goto L_0x0041
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return
        L_0x0041:
            O.h r3 = f5438d     // Catch:{ all -> 0x0033 }
            f5437c = r3     // Catch:{ all -> 0x0033 }
            goto L_0x005b
        L_0x0046:
            O.h r2 = f5438d     // Catch:{ all -> 0x0033 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x005b
            O.h r1 = f5437c     // Catch:{ all -> 0x0033 }
            f5438d = r1     // Catch:{ all -> 0x0033 }
            O.j r1 = r1.f1319a     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = r1.b()     // Catch:{ all -> 0x0033 }
            H.C0097p.persistLocales(r3, r1)     // Catch:{ all -> 0x0033 }
        L_0x005b:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return
        L_0x005d:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g.C0444s.h(android.content.Context):void");
    }

    public static void setApplicationLocales(h hVar) {
        Objects.requireNonNull(hVar);
        if (Build.VERSION.SDK_INT >= 33) {
            Object c3 = c();
            if (c3 != null) {
                C0442p.b(c3, C0441o.a(hVar.f1319a.b()));
            }
        } else if (!hVar.equals(f5437c)) {
            synchronized (h) {
                f5437c = hVar;
                b();
            }
        }
    }

    public static void setCompatVectorFromResourcesEnabled(boolean z2) {
        O1.setCompatVectorFromResourcesEnabled(z2);
    }

    public static void setDefaultNightMode(int i2) {
        if (i2 != -1 && i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f5436b != i2) {
            f5436b = i2;
            synchronized (h) {
                try {
                    Iterator it = f5441g.iterator();
                    while (true) {
                        C0704g gVar = (C0704g) it;
                        if (gVar.hasNext()) {
                            C0444s sVar = (C0444s) ((WeakReference) gVar.next()).get();
                            if (sVar != null) {
                                ((M) sVar).i(true, true);
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    public abstract void addContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean f(int i2);

    public abstract C0497b g(C0496a aVar);

    public abstract void installViewFactory();

    public abstract void invalidateOptionsMenu();

    public abstract void onConfigurationChanged(Configuration configuration);

    public abstract void onCreate(Bundle bundle);

    public abstract void onDestroy();

    public abstract void onPostCreate(Bundle bundle);

    public abstract void onPostResume();

    public abstract void onSaveInstanceState(Bundle bundle);

    public abstract void onStart();

    public abstract void onStop();

    public abstract void setContentView(int i2);

    public abstract void setContentView(View view);

    public abstract void setContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void setHandleNativeActionModesEnabled(boolean z2);

    public abstract void setLocalNightMode(int i2);

    public abstract void setSupportActionBar(Toolbar toolbar);

    public abstract void setTitle(CharSequence charSequence);

    @Deprecated
    public void attachBaseContext(Context context) {
    }

    public void setOnBackInvokedDispatcher(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void setTheme(int i2) {
    }
}
