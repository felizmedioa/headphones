package com.bumptech.glide;

import A0.d;
import A0.l;
import B0.m;
import B0.s;
import D0.e;
import H0.C0114q;
import H0.C0119w;
import N0.a;
import P0.f;
import Q0.i;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.bumptech.glide.manager.C0371e;
import com.bumptech.glide.manager.p;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s.C0699b;
import x0.C0784b;
import z0.t;

public final class c implements ComponentCallbacks2 {

    /* renamed from: k  reason: collision with root package name */
    public static volatile c f4146k;

    /* renamed from: l  reason: collision with root package name */
    public static volatile boolean f4147l;

    /* renamed from: a  reason: collision with root package name */
    public final t f4148a;

    /* renamed from: b  reason: collision with root package name */
    public final d f4149b;

    /* renamed from: c  reason: collision with root package name */
    public final m f4150c;

    /* renamed from: d  reason: collision with root package name */
    public final f f4151d;

    /* renamed from: e  reason: collision with root package name */
    public final l f4152e;

    /* renamed from: f  reason: collision with root package name */
    public final p f4153f;

    /* renamed from: g  reason: collision with root package name */
    public final C0371e f4154g;
    public final ArrayList h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final s f4155i;

    /* renamed from: j  reason: collision with root package name */
    public D0.c f4156j;

    public c(Context context, t tVar, m mVar, d dVar, l lVar, p pVar, C0371e eVar, int i2, s sVar, C0699b bVar, List list, ArrayList arrayList, a aVar, h hVar) {
        this.f4148a = tVar;
        this.f4149b = dVar;
        this.f4152e = lVar;
        this.f4150c = mVar;
        this.f4153f = pVar;
        this.f4154g = eVar;
        this.f4155i = sVar;
        s sVar2 = sVar;
        t tVar2 = tVar;
        Context context2 = context;
        List list2 = list;
        int i3 = i2;
        this.f4151d = new f(context2, lVar, new k(this, arrayList, aVar), new i(), sVar2, bVar, list2, tVar2, hVar, i3);
    }

    /* JADX INFO: finally extract failed */
    public static c a(Context context) {
        if (f4146k == null) {
            GeneratedAppGlideModule b3 = b(context.getApplicationContext());
            synchronized (c.class) {
                if (f4146k == null) {
                    if (!f4147l) {
                        f4147l = true;
                        try {
                            c(context, new e(), b3);
                            f4147l = false;
                        } catch (Throwable th) {
                            f4147l = false;
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                }
            }
        }
        return f4146k;
    }

    public static GeneratedAppGlideModule b(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{context.getApplicationContext()});
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
        } catch (IllegalAccessException e3) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
        } catch (NoSuchMethodException e4) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
        } catch (InvocationTargetException e5) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e5);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(android.content.Context r25, com.bumptech.glide.e r26, com.bumptech.glide.GeneratedAppGlideModule r27) {
        /*
            r1 = r26
            r13 = r27
            r2 = 0
            android.content.Context r3 = r25.getApplicationContext()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            N0.d r0 = new N0.d
            r0.<init>(r3)
            java.lang.String r4 = "Got app info metadata: "
            java.lang.String r5 = "ManifestParser"
            r6 = 3
            boolean r7 = android.util.Log.isLoggable(r5, r6)
            if (r7 == 0) goto L_0x0020
            java.lang.String r7 = "Loading Glide modules"
            android.util.Log.d(r5, r7)
        L_0x0020:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r7 = 0
            r8 = 2
            android.content.Context r0 = r0.f1312a     // Catch:{ NameNotFoundException -> 0x0056 }
            android.content.pm.PackageManager r9 = r0.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0056 }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ NameNotFoundException -> 0x0056 }
            r10 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r0 = r9.getApplicationInfo(r0, r10)     // Catch:{ NameNotFoundException -> 0x0056 }
            if (r0 == 0) goto L_0x008d
            android.os.Bundle r9 = r0.metaData     // Catch:{ NameNotFoundException -> 0x0056 }
            if (r9 != 0) goto L_0x003e
            goto L_0x008d
        L_0x003e:
            boolean r9 = android.util.Log.isLoggable(r5, r8)     // Catch:{ NameNotFoundException -> 0x0056 }
            if (r9 == 0) goto L_0x0058
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ NameNotFoundException -> 0x0056 }
            r9.<init>(r4)     // Catch:{ NameNotFoundException -> 0x0056 }
            android.os.Bundle r4 = r0.metaData     // Catch:{ NameNotFoundException -> 0x0056 }
            r9.append(r4)     // Catch:{ NameNotFoundException -> 0x0056 }
            java.lang.String r4 = r9.toString()     // Catch:{ NameNotFoundException -> 0x0056 }
            android.util.Log.v(r5, r4)     // Catch:{ NameNotFoundException -> 0x0056 }
            goto L_0x0058
        L_0x0056:
            r0 = move-exception
            goto L_0x0099
        L_0x0058:
            android.os.Bundle r4 = r0.metaData     // Catch:{ NameNotFoundException -> 0x0056 }
            java.util.Set r4 = r4.keySet()     // Catch:{ NameNotFoundException -> 0x0056 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ NameNotFoundException -> 0x0056 }
        L_0x0062:
            boolean r9 = r4.hasNext()     // Catch:{ NameNotFoundException -> 0x0056 }
            if (r9 == 0) goto L_0x0081
            java.lang.Object r9 = r4.next()     // Catch:{ NameNotFoundException -> 0x0056 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ NameNotFoundException -> 0x0056 }
            java.lang.String r10 = "GlideModule"
            android.os.Bundle r11 = r0.metaData     // Catch:{ NameNotFoundException -> 0x0056 }
            java.lang.Object r11 = r11.get(r9)     // Catch:{ NameNotFoundException -> 0x0056 }
            boolean r10 = r10.equals(r11)     // Catch:{ NameNotFoundException -> 0x0056 }
            if (r10 != 0) goto L_0x007d
            goto L_0x0062
        L_0x007d:
            N0.d.a(r9)     // Catch:{ NameNotFoundException -> 0x0056 }
            throw r7     // Catch:{ NameNotFoundException -> 0x0056 }
        L_0x0081:
            boolean r0 = android.util.Log.isLoggable(r5, r6)     // Catch:{ NameNotFoundException -> 0x0056 }
            if (r0 == 0) goto L_0x00a5
            java.lang.String r0 = "Finished loading Glide modules"
            android.util.Log.d(r5, r0)     // Catch:{ NameNotFoundException -> 0x0056 }
            goto L_0x00a5
        L_0x008d:
            boolean r0 = android.util.Log.isLoggable(r5, r6)     // Catch:{ NameNotFoundException -> 0x0056 }
            if (r0 == 0) goto L_0x00a5
            java.lang.String r0 = "Got null app info metadata"
            android.util.Log.d(r5, r0)     // Catch:{ NameNotFoundException -> 0x0056 }
            goto L_0x00a5
        L_0x0099:
            r4 = 6
            boolean r4 = android.util.Log.isLoggable(r5, r4)
            if (r4 == 0) goto L_0x00a5
            java.lang.String r4 = "Failed to parse glide modules"
            android.util.Log.e(r5, r4, r0)
        L_0x00a5:
            if (r13 == 0) goto L_0x00cf
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00cf
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r0 = r12.iterator()
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto L_0x00c2
            goto L_0x00cf
        L_0x00c2:
            java.lang.Object r0 = r0.next()
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x00cf:
            java.lang.String r0 = "Glide"
            boolean r0 = android.util.Log.isLoggable(r0, r6)
            if (r0 == 0) goto L_0x00ef
            java.util.Iterator r0 = r12.iterator()
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto L_0x00e2
            goto L_0x00ef
        L_0x00e2:
            java.lang.Object r0 = r0.next()
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x00ef:
            r1.getClass()
            java.util.Iterator r0 = r12.iterator()
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto L_0x02c7
            if (r13 == 0) goto L_0x0101
            r13.applyOptions(r3, r1)
        L_0x0101:
            C0.g r0 = r1.f4164g
            r4 = 4
            if (r0 != 0) goto L_0x014e
            C0.b r0 = new C0.b
            r0.<init>(r2)
            int r5 = C0.g.f692c
            if (r5 != 0) goto L_0x011d
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            int r5 = r5.availableProcessors()
            int r5 = java.lang.Math.min(r4, r5)
            C0.g.f692c = r5
        L_0x011d:
            int r15 = C0.g.f692c
            java.lang.String r5 = "source"
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L_0x0146
            java.util.concurrent.ThreadPoolExecutor r14 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r19 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.PriorityBlockingQueue r20 = new java.util.concurrent.PriorityBlockingQueue
            r20.<init>()
            C0.d r6 = new C0.d
            r6.<init>(r0, r5, r2)
            r17 = 0
            r16 = r15
            r21 = r6
            r14.<init>(r15, r16, r17, r19, r20, r21)
            C0.g r0 = new C0.g
            r0.<init>(r14)
            r1.f4164g = r0
            goto L_0x014e
        L_0x0146:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: source"
            r0.<init>(r1)
            throw r0
        L_0x014e:
            C0.g r0 = r1.h
            if (r0 != 0) goto L_0x0189
            int r0 = C0.g.f692c
            C0.b r0 = new C0.b
            r0.<init>(r2)
            java.lang.String r5 = "disk-cache"
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L_0x0181
            java.util.concurrent.ThreadPoolExecutor r14 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r19 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.PriorityBlockingQueue r20 = new java.util.concurrent.PriorityBlockingQueue
            r20.<init>()
            C0.d r6 = new C0.d
            r15 = 1
            r6.<init>(r0, r5, r15)
            r17 = 0
            r16 = r15
            r21 = r6
            r14.<init>(r15, r16, r17, r19, r20, r21)
            C0.g r0 = new C0.g
            r0.<init>(r14)
            r1.h = r0
            goto L_0x0189
        L_0x0181:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: disk-cache"
            r0.<init>(r1)
            throw r0
        L_0x0189:
            C0.g r0 = r1.f4170n
            if (r0 != 0) goto L_0x01db
            int r0 = C0.g.f692c
            if (r0 != 0) goto L_0x019f
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            int r0 = java.lang.Math.min(r4, r0)
            C0.g.f692c = r0
        L_0x019f:
            int r0 = C0.g.f692c
            r5 = 1
            if (r0 < r4) goto L_0x01a6
            r15 = 2
            goto L_0x01a7
        L_0x01a6:
            r15 = 1
        L_0x01a7:
            C0.b r0 = new C0.b
            r0.<init>(r2)
            java.lang.String r4 = "animation"
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 != 0) goto L_0x01d3
            java.util.concurrent.ThreadPoolExecutor r14 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r19 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.PriorityBlockingQueue r20 = new java.util.concurrent.PriorityBlockingQueue
            r20.<init>()
            C0.d r6 = new C0.d
            r6.<init>(r0, r4, r5)
            r17 = 0
            r16 = r15
            r21 = r6
            r14.<init>(r15, r16, r17, r19, r20, r21)
            C0.g r0 = new C0.g
            r0.<init>(r14)
            r1.f4170n = r0
            goto L_0x01db
        L_0x01d3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: animation"
            r0.<init>(r1)
            throw r0
        L_0x01db:
            B0.r r0 = r1.f4166j
            if (r0 != 0) goto L_0x01eb
            B0.p r0 = new B0.p
            r0.<init>(r3)
            B0.r r4 = new B0.r
            r4.<init>(r0)
            r1.f4166j = r4
        L_0x01eb:
            com.bumptech.glide.manager.e r0 = r1.f4167k
            if (r0 != 0) goto L_0x01f6
            com.bumptech.glide.manager.e r0 = new com.bumptech.glide.manager.e
            r0.<init>()
            r1.f4167k = r0
        L_0x01f6:
            A0.d r0 = r1.f4161d
            if (r0 != 0) goto L_0x0210
            B0.r r0 = r1.f4166j
            int r0 = r0.f280a
            if (r0 <= 0) goto L_0x0209
            A0.p r4 = new A0.p
            long r5 = (long) r0
            r4.<init>(r5)
            r1.f4161d = r4
            goto L_0x0210
        L_0x0209:
            A0.e r0 = new A0.e
            r0.<init>()
            r1.f4161d = r0
        L_0x0210:
            A0.l r0 = r1.f4162e
            if (r0 != 0) goto L_0x021f
            A0.l r0 = new A0.l
            B0.r r4 = r1.f4166j
            int r4 = r4.f282c
            r0.<init>(r4)
            r1.f4162e = r0
        L_0x021f:
            B0.m r0 = r1.f4163f
            if (r0 != 0) goto L_0x022f
            B0.m r0 = new B0.m
            B0.r r4 = r1.f4166j
            int r4 = r4.f281b
            long r4 = (long) r4
            r0.<init>(r4)
            r1.f4163f = r0
        L_0x022f:
            B0.l r0 = r1.f4165i
            if (r0 != 0) goto L_0x023a
            B0.l r0 = new B0.l
            r0.<init>(r3)
            r1.f4165i = r0
        L_0x023a:
            z0.t r0 = r1.f4160c
            if (r0 != 0) goto L_0x0283
            z0.t r14 = new z0.t
            B0.m r15 = r1.f4163f
            B0.l r0 = r1.f4165i
            C0.g r4 = r1.h
            C0.g r5 = r1.f4164g
            C0.g r6 = new C0.g
            java.util.concurrent.ThreadPoolExecutor r16 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r21 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.SynchronousQueue r22 = new java.util.concurrent.SynchronousQueue
            r22.<init>()
            C0.d r8 = new C0.d
            C0.b r9 = new C0.b
            r9.<init>(r2)
            java.lang.String r10 = "source-unlimited"
            r8.<init>(r9, r10, r2)
            long r19 = C0.g.f691b
            r17 = 0
            r18 = 2147483647(0x7fffffff, float:NaN)
            r23 = r8
            r16.<init>(r17, r18, r19, r21, r22, r23)
            r2 = r16
            r6.<init>(r2)
            C0.g r2 = r1.f4170n
            r21 = 0
            r16 = r0
            r20 = r2
            r17 = r4
            r18 = r5
            r19 = r6
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            r1.f4160c = r14
        L_0x0283:
            java.util.List r0 = r1.f4171o
            if (r0 != 0) goto L_0x028c
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.f4171o = r0
            goto L_0x0292
        L_0x028c:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r1.f4171o = r0
        L_0x0292:
            com.bumptech.glide.g r0 = r1.f4159b
            r0.getClass()
            com.bumptech.glide.h r14 = new com.bumptech.glide.h
            r14.<init>(r0)
            com.bumptech.glide.manager.p r6 = new com.bumptech.glide.manager.p
            r6.<init>(r7)
            com.bumptech.glide.c r0 = new com.bumptech.glide.c
            z0.t r2 = r1.f4160c
            r4 = r3
            B0.m r3 = r1.f4163f
            r5 = r4
            A0.d r4 = r1.f4161d
            r7 = r5
            A0.l r5 = r1.f4162e
            r8 = r7
            com.bumptech.glide.manager.e r7 = r1.f4167k
            B0.s r9 = r1.f4169m
            s.b r10 = r1.f4158a
            java.util.List r11 = r1.f4171o
            int r1 = r1.f4168l
            r24 = r8
            r8 = r1
            r1 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.registerComponentCallbacks(r0)
            f4146k = r0
            return
        L_0x02c7:
            java.lang.Object r0 = r0.next()
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.c.c(android.content.Context, com.bumptech.glide.e, com.bumptech.glide.GeneratedAppGlideModule):void");
    }

    public static void enableHardwareBitmaps() {
        C0119w.a().unblockHardwareBitmaps();
    }

    @Deprecated
    public static synchronized void init(c cVar) {
        synchronized (c.class) {
            try {
                if (f4146k != null) {
                    tearDown();
                }
                f4146k = cVar;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public static void tearDown() {
        synchronized (c.class) {
            try {
                if (f4146k != null) {
                    f4146k.f4151d.getBaseContext().getApplicationContext().unregisterComponentCallbacks(f4146k);
                    f4146k.f4148a.shutdown();
                }
                f4146k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clearDiskCache() {
        T0.s.assertBackgroundThread();
        this.f4148a.clearDiskCache();
    }

    public void clearMemory() {
        T0.s.assertMainThread();
        this.f4150c.clearMemory();
        this.f4149b.clearMemory();
        this.f4152e.clearMemory();
    }

    public final void d(r rVar) {
        synchronized (this.h) {
            try {
                if (this.h.contains(rVar)) {
                    this.h.remove(rVar);
                } else {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onLowMemory() {
        clearMemory();
    }

    public void onTrimMemory(int i2) {
        trimMemory(i2);
    }

    public synchronized void preFillBitmapPool(e... eVarArr) {
        try {
            if (this.f4156j == null) {
                this.f4155i.getClass();
                this.f4156j = new D0.c(this.f4150c, this.f4149b, (C0784b) new f().f1392j.b(C0114q.f1076f));
            }
            this.f4156j.preFill(eVarArr);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public void trimMemory(int i2) {
        T0.s.assertMainThread();
        synchronized (this.h) {
            try {
                Iterator it = this.h.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).onTrimMemory(i2);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f4150c.trimMemory(i2);
        this.f4149b.trimMemory(i2);
        this.f4152e.trimMemory(i2);
    }

    public static void init(Context context, e eVar) {
        GeneratedAppGlideModule b3 = b(context);
        synchronized (c.class) {
            try {
                if (f4146k != null) {
                    tearDown();
                }
                c(context, eVar, b3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
