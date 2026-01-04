package com.bumptech.glide;

import L0.d;
import P0.f;
import T0.s;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.View;
import com.bumptech.glide.manager.C0369c;
import com.bumptech.glide.manager.F;
import com.bumptech.glide.manager.k;
import com.bumptech.glide.manager.l;
import com.bumptech.glide.manager.q;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class r implements ComponentCallbacks2, l {

    /* renamed from: l  reason: collision with root package name */
    public static final f f4294l;

    /* renamed from: m  reason: collision with root package name */
    public static final f f4295m;

    /* renamed from: a  reason: collision with root package name */
    public final c f4296a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4297b;

    /* renamed from: c  reason: collision with root package name */
    public final k f4298c;

    /* renamed from: d  reason: collision with root package name */
    public final com.bumptech.glide.manager.r f4299d;

    /* renamed from: e  reason: collision with root package name */
    public final q f4300e;

    /* renamed from: f  reason: collision with root package name */
    public final F f4301f = new F();

    /* renamed from: g  reason: collision with root package name */
    public final o f4302g;
    public final C0369c h;

    /* renamed from: i  reason: collision with root package name */
    public final CopyOnWriteArrayList f4303i;

    /* renamed from: j  reason: collision with root package name */
    public f f4304j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4305k;

    static {
        f fVar = (f) new f().c(Bitmap.class);
        fVar.f1395m = true;
        f4294l = fVar;
        f fVar2 = (f) new f().c(d.class);
        fVar2.f1395m = true;
        f4295m = fVar2;
        f fVar3 = (f) ((f) ((f) new f().d(z0.q.f8005b)).i()).n();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.bumptech.glide.manager.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: com.bumptech.glide.manager.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: com.bumptech.glide.manager.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r(com.bumptech.glide.c r7, com.bumptech.glide.manager.k r8, com.bumptech.glide.manager.q r9, android.content.Context r10) {
        /*
            r6 = this;
            com.bumptech.glide.manager.r r0 = new com.bumptech.glide.manager.r
            r0.<init>()
            com.bumptech.glide.manager.e r1 = r7.f4154g
            r6.<init>()
            com.bumptech.glide.manager.F r2 = new com.bumptech.glide.manager.F
            r2.<init>()
            r6.f4301f = r2
            com.bumptech.glide.o r2 = new com.bumptech.glide.o
            r2.<init>(r6)
            r6.f4302g = r2
            r6.f4296a = r7
            r6.f4298c = r8
            r6.f4300e = r9
            r6.f4299d = r0
            r6.f4297b = r10
            android.content.Context r9 = r10.getApplicationContext()
            com.bumptech.glide.q r10 = new com.bumptech.glide.q
            r10.<init>(r6, r0)
            r1.getClass()
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            int r0 = I.g.a(r9, r0)
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L_0x003a
            r0 = 1
            goto L_0x003b
        L_0x003a:
            r0 = 0
        L_0x003b:
            java.lang.String r4 = "ConnectivityMonitor"
            r5 = 3
            boolean r5 = android.util.Log.isLoggable(r4, r5)
            if (r5 == 0) goto L_0x004e
            if (r0 == 0) goto L_0x0049
            java.lang.String r5 = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor"
            goto L_0x004b
        L_0x0049:
            java.lang.String r5 = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor"
        L_0x004b:
            android.util.Log.d(r4, r5)
        L_0x004e:
            if (r0 == 0) goto L_0x0056
            com.bumptech.glide.manager.d r0 = new com.bumptech.glide.manager.d
            r0.<init>(r9, r10)
            goto L_0x005b
        L_0x0056:
            com.bumptech.glide.manager.n r0 = new com.bumptech.glide.manager.n
            r0.<init>()
        L_0x005b:
            r6.h = r0
            java.util.ArrayList r9 = r7.h
            monitor-enter(r9)
            java.util.ArrayList r10 = r7.h     // Catch:{ all -> 0x009c }
            boolean r10 = r10.contains(r6)     // Catch:{ all -> 0x009c }
            if (r10 != 0) goto L_0x009e
            java.util.ArrayList r10 = r7.h     // Catch:{ all -> 0x009c }
            r10.add(r6)     // Catch:{ all -> 0x009c }
            monitor-exit(r9)     // Catch:{ all -> 0x009c }
            char[] r9 = T0.s.f1748a
            android.os.Looper r9 = android.os.Looper.myLooper()
            android.os.Looper r10 = android.os.Looper.getMainLooper()
            if (r9 != r10) goto L_0x007b
            r1 = 1
        L_0x007b:
            if (r1 != 0) goto L_0x0081
            T0.s.postOnUiThread(r2)
            goto L_0x0084
        L_0x0081:
            r8.addListener(r6)
        L_0x0084:
            r8.addListener(r0)
            java.util.concurrent.CopyOnWriteArrayList r8 = new java.util.concurrent.CopyOnWriteArrayList
            com.bumptech.glide.f r9 = r7.f4151d
            java.util.List r9 = r9.f4177e
            r8.<init>(r9)
            r6.f4303i = r8
            com.bumptech.glide.f r7 = r7.f4151d
            P0.f r7 = r7.a()
            r6.c(r7)
            return
        L_0x009c:
            r7 = move-exception
            goto L_0x00a6
        L_0x009e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x009c }
            java.lang.String r8 = "Cannot register already registered manager"
            r7.<init>(r8)     // Catch:{ all -> 0x009c }
            throw r7     // Catch:{ all -> 0x009c }
        L_0x00a6:
            monitor-exit(r9)     // Catch:{ all -> 0x009c }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.r.<init>(com.bumptech.glide.c, com.bumptech.glide.manager.k, com.bumptech.glide.manager.q, android.content.Context):void");
    }

    public final synchronized void b() {
        try {
            Iterator it = s.d(this.f4301f.f4247a).iterator();
            while (it.hasNext()) {
                clear((Q0.k) it.next());
            }
            this.f4301f.clear();
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void c(f fVar) {
        f fVar2 = (f) fVar.clone();
        if (fVar2.f1395m) {
            if (!fVar2.f1397o) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
        }
        fVar2.f1397o = true;
        fVar2.f1395m = true;
        this.f4304j = fVar2;
    }

    public void clear(View view) {
        clear((Q0.k) new Q0.f(view));
    }

    public final synchronized boolean d(Q0.k kVar) {
        P0.d a3 = kVar.a();
        if (a3 == null) {
            return true;
        }
        if (!this.f4299d.a(a3)) {
            return false;
        }
        this.f4301f.untrack(kVar);
        kVar.setRequest((P0.d) null);
        return true;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public synchronized void onDestroy() {
        this.f4301f.onDestroy();
        b();
        this.f4299d.clearRequests();
        this.f4298c.removeListener(this);
        this.f4298c.removeListener(this.h);
        s.removeCallbacksOnUiThread(this.f4302g);
        this.f4296a.d(this);
    }

    public void onLowMemory() {
    }

    public synchronized void onStart() {
        resumeRequests();
        this.f4301f.onStart();
    }

    public synchronized void onStop() {
        this.f4301f.onStop();
        pauseRequests();
    }

    public void onTrimMemory(int i2) {
        if (i2 == 60 && this.f4305k) {
            pauseAllRequestsRecursive();
        }
    }

    public synchronized void pauseAllRequests() {
        this.f4299d.pauseAllRequests();
    }

    public synchronized void pauseAllRequestsRecursive() {
        pauseAllRequests();
        for (r pauseAllRequests : this.f4300e.k()) {
            pauseAllRequests.pauseAllRequests();
        }
    }

    public synchronized void pauseRequests() {
        this.f4299d.pauseRequests();
    }

    public synchronized void pauseRequestsRecursive() {
        pauseRequests();
        for (r pauseRequests : this.f4300e.k()) {
            pauseRequests.pauseRequests();
        }
    }

    public synchronized void resumeRequests() {
        this.f4299d.resumeRequests();
    }

    public synchronized void resumeRequestsRecursive() {
        s.assertMainThread();
        resumeRequests();
        for (r resumeRequests : this.f4300e.k()) {
            resumeRequests.resumeRequests();
        }
    }

    public void setPauseAllRequestsOnTrimMemoryModerate(boolean z2) {
        this.f4305k = z2;
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f4299d + ", treeNode=" + this.f4300e + "}";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002f, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0031, code lost:
        r5.setRequest((P0.d) null);
        r1.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0038, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void clear(Q0.k r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0003
            goto L_0x003b
        L_0x0003:
            boolean r0 = r4.d(r5)
            P0.d r1 = r5.a()
            if (r0 != 0) goto L_0x003b
            com.bumptech.glide.c r0 = r4.f4296a
            java.util.ArrayList r2 = r0.h
            monitor-enter(r2)
            java.util.ArrayList r0 = r0.h     // Catch:{ all -> 0x002c }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x002c }
        L_0x0018:
            boolean r3 = r0.hasNext()     // Catch:{ all -> 0x002c }
            if (r3 == 0) goto L_0x002e
            java.lang.Object r3 = r0.next()     // Catch:{ all -> 0x002c }
            com.bumptech.glide.r r3 = (com.bumptech.glide.r) r3     // Catch:{ all -> 0x002c }
            boolean r3 = r3.d(r5)     // Catch:{ all -> 0x002c }
            if (r3 == 0) goto L_0x0018
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            return
        L_0x002c:
            r5 = move-exception
            goto L_0x0039
        L_0x002e:
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x003b
            r0 = 0
            r5.setRequest(r0)
            r1.clear()
            return
        L_0x0039:
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            throw r5
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.r.clear(Q0.k):void");
    }
}
