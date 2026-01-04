package P0;

import Q0.j;
import Q0.k;
import R0.a;
import T0.g;
import T0.l;
import U0.i;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.e;
import com.bumptech.glide.f;
import java.util.ArrayList;
import java.util.Iterator;
import x0.C0783a;
import z0.C0827E;
import z0.C0831I;
import z0.s;
import z0.t;

public final class h implements d, j, g {

    /* renamed from: C  reason: collision with root package name */
    public static final boolean f1406C = Log.isLoggable("GlideRequest", 2);

    /* renamed from: A  reason: collision with root package name */
    public final RuntimeException f1407A;

    /* renamed from: B  reason: collision with root package name */
    public int f1408B;

    /* renamed from: a  reason: collision with root package name */
    public int f1409a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1410b;

    /* renamed from: c  reason: collision with root package name */
    public final i f1411c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1412d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f1413e;

    /* renamed from: f  reason: collision with root package name */
    public final f f1414f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f1415g;
    public final Class h;

    /* renamed from: i  reason: collision with root package name */
    public final a f1416i;

    /* renamed from: j  reason: collision with root package name */
    public final int f1417j;

    /* renamed from: k  reason: collision with root package name */
    public final int f1418k;

    /* renamed from: l  reason: collision with root package name */
    public final com.bumptech.glide.i f1419l;

    /* renamed from: m  reason: collision with root package name */
    public final k f1420m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f1421n;

    /* renamed from: o  reason: collision with root package name */
    public final a.C0004a f1422o;

    /* renamed from: p  reason: collision with root package name */
    public final g f1423p;

    /* renamed from: q  reason: collision with root package name */
    public C0831I f1424q;

    /* renamed from: r  reason: collision with root package name */
    public s f1425r;

    /* renamed from: s  reason: collision with root package name */
    public long f1426s;

    /* renamed from: t  reason: collision with root package name */
    public volatile t f1427t;

    /* renamed from: u  reason: collision with root package name */
    public Drawable f1428u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f1429v;

    /* renamed from: w  reason: collision with root package name */
    public Drawable f1430w;

    /* renamed from: x  reason: collision with root package name */
    public int f1431x;

    /* renamed from: y  reason: collision with root package name */
    public int f1432y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f1433z;

    /* JADX WARNING: type inference failed for: r0v2, types: [U0.i, java.lang.Object] */
    public h(Context context, f fVar, Object obj, Object obj2, Class cls, a aVar, int i2, int i3, com.bumptech.glide.i iVar, k kVar, ArrayList arrayList, e eVar, t tVar, a.C0004a aVar2) {
        String str;
        g gVar = T0.i.f1731a;
        if (f1406C) {
            str = String.valueOf(hashCode());
        } else {
            str = null;
        }
        this.f1410b = str;
        this.f1411c = new Object();
        this.f1412d = obj;
        this.f1414f = fVar;
        this.f1415g = obj2;
        this.h = cls;
        this.f1416i = aVar;
        this.f1417j = i2;
        this.f1418k = i3;
        this.f1419l = iVar;
        this.f1420m = kVar;
        this.f1421n = arrayList;
        this.f1413e = eVar;
        this.f1427t = tVar;
        this.f1422o = aVar2;
        this.f1423p = gVar;
        this.f1408B = 1;
        if (this.f1407A == null && fVar.h.f4183a.containsKey(e.a.class)) {
            this.f1407A = new RuntimeException("Glide request origin trace");
        }
    }

    public final boolean a() {
        boolean z2;
        synchronized (this.f1412d) {
            if (this.f1408B == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public final Drawable b() {
        if (this.f1429v == null) {
            this.f1416i.getClass();
            this.f1429v = null;
        }
        return this.f1429v;
    }

    /* JADX WARNING: type inference failed for: r1v15, types: [P0.e, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00d2, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void begin() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f1412d
            monitor-enter(r0)
            boolean r1 = r8.f1433z     // Catch:{ all -> 0x002c }
            if (r1 != 0) goto L_0x00db
            U0.i r1 = r8.f1411c     // Catch:{ all -> 0x002c }
            r1.throwIfRecycled()     // Catch:{ all -> 0x002c }
            int r1 = T0.l.f1736b     // Catch:{ all -> 0x002c }
            long r1 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x002c }
            r8.f1426s = r1     // Catch:{ all -> 0x002c }
            java.lang.Object r1 = r8.f1415g     // Catch:{ all -> 0x002c }
            r2 = 3
            if (r1 != 0) goto L_0x004c
            int r1 = r8.f1417j     // Catch:{ all -> 0x002c }
            int r3 = r8.f1418k     // Catch:{ all -> 0x002c }
            boolean r1 = T0.s.h(r1, r3)     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x002f
            int r1 = r8.f1417j     // Catch:{ all -> 0x002c }
            r8.f1431x = r1     // Catch:{ all -> 0x002c }
            int r1 = r8.f1418k     // Catch:{ all -> 0x002c }
            r8.f1432y = r1     // Catch:{ all -> 0x002c }
            goto L_0x002f
        L_0x002c:
            r1 = move-exception
            goto L_0x00e3
        L_0x002f:
            android.graphics.drawable.Drawable r1 = r8.f1430w     // Catch:{ all -> 0x002c }
            if (r1 != 0) goto L_0x003b
            P0.a r1 = r8.f1416i     // Catch:{ all -> 0x002c }
            r1.getClass()     // Catch:{ all -> 0x002c }
            r1 = 0
            r8.f1430w = r1     // Catch:{ all -> 0x002c }
        L_0x003b:
            android.graphics.drawable.Drawable r1 = r8.f1430w     // Catch:{ all -> 0x002c }
            if (r1 != 0) goto L_0x0040
            r2 = 5
        L_0x0040:
            z0.E r1 = new z0.E     // Catch:{ all -> 0x002c }
            java.lang.String r3 = "Received null model"
            r1.<init>(r3)     // Catch:{ all -> 0x002c }
            r8.d(r1, r2)     // Catch:{ all -> 0x002c }
            monitor-exit(r0)     // Catch:{ all -> 0x002c }
            return
        L_0x004c:
            int r3 = r8.f1408B     // Catch:{ all -> 0x002c }
            r4 = 2
            if (r3 == r4) goto L_0x00d3
            r5 = 0
            r6 = 4
            if (r3 != r6) goto L_0x005e
            z0.I r1 = r8.f1424q     // Catch:{ all -> 0x002c }
            x0.a r2 = x0.C0783a.f7583e     // Catch:{ all -> 0x002c }
            r8.onResourceReady(r1, r2, r5)     // Catch:{ all -> 0x002c }
            monitor-exit(r0)     // Catch:{ all -> 0x002c }
            return
        L_0x005e:
            java.util.ArrayList r3 = r8.f1421n     // Catch:{ all -> 0x002c }
            if (r3 != 0) goto L_0x0063
            goto L_0x007b
        L_0x0063:
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x002c }
        L_0x0067:
            boolean r6 = r3.hasNext()     // Catch:{ all -> 0x002c }
            if (r6 == 0) goto L_0x007b
            java.lang.Object r6 = r3.next()     // Catch:{ all -> 0x002c }
            P0.c r6 = (P0.c) r6     // Catch:{ all -> 0x002c }
            boolean r7 = r6 instanceof P0.c     // Catch:{ all -> 0x002c }
            if (r7 == 0) goto L_0x0067
            r6.onRequestStarted(r1)     // Catch:{ all -> 0x002c }
            goto L_0x0067
        L_0x007b:
            r1 = -1
            r8.f1409a = r1     // Catch:{ all -> 0x002c }
            r8.f1408B = r2     // Catch:{ all -> 0x002c }
            int r1 = r8.f1417j     // Catch:{ all -> 0x002c }
            int r3 = r8.f1418k     // Catch:{ all -> 0x002c }
            boolean r1 = T0.s.h(r1, r3)     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x0092
            int r1 = r8.f1417j     // Catch:{ all -> 0x002c }
            int r3 = r8.f1418k     // Catch:{ all -> 0x002c }
            r8.onSizeReady(r1, r3)     // Catch:{ all -> 0x002c }
            goto L_0x0097
        L_0x0092:
            Q0.k r1 = r8.f1420m     // Catch:{ all -> 0x002c }
            r1.getSize(r8)     // Catch:{ all -> 0x002c }
        L_0x0097:
            int r1 = r8.f1408B     // Catch:{ all -> 0x002c }
            if (r1 == r4) goto L_0x009d
            if (r1 != r2) goto L_0x00b3
        L_0x009d:
            java.lang.Object r1 = r8.f1413e     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x00a7
            boolean r1 = r1.d(r8)     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x00a8
        L_0x00a7:
            r5 = 1
        L_0x00a8:
            if (r5 == 0) goto L_0x00b3
            Q0.k r1 = r8.f1420m     // Catch:{ all -> 0x002c }
            android.graphics.drawable.Drawable r2 = r8.b()     // Catch:{ all -> 0x002c }
            r1.onLoadStarted(r2)     // Catch:{ all -> 0x002c }
        L_0x00b3:
            boolean r1 = f1406C     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x00d1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x002c }
            r1.<init>()     // Catch:{ all -> 0x002c }
            java.lang.String r2 = "finished run method in "
            r1.append(r2)     // Catch:{ all -> 0x002c }
            long r2 = r8.f1426s     // Catch:{ all -> 0x002c }
            double r2 = T0.l.a(r2)     // Catch:{ all -> 0x002c }
            r1.append(r2)     // Catch:{ all -> 0x002c }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x002c }
            r8.c(r1)     // Catch:{ all -> 0x002c }
        L_0x00d1:
            monitor-exit(r0)     // Catch:{ all -> 0x002c }
            return
        L_0x00d3:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x002c }
            java.lang.String r2 = "Cannot restart a running request"
            r1.<init>(r2)     // Catch:{ all -> 0x002c }
            throw r1     // Catch:{ all -> 0x002c }
        L_0x00db:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002c }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x002c }
            throw r1     // Catch:{ all -> 0x002c }
        L_0x00e3:
            monitor-exit(r0)     // Catch:{ all -> 0x002c }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.h.begin():void");
    }

    public final void c(String str) {
        Log.v("GlideRequest", str + " this: " + this.f1410b);
    }

    /* JADX WARNING: type inference failed for: r1v11, types: [P0.e, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0051, code lost:
        if (r3 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0053, code lost:
        r5.f1427t.release(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f1412d
            monitor-enter(r0)
            boolean r1 = r5.f1433z     // Catch:{ all -> 0x0013 }
            if (r1 != 0) goto L_0x0061
            U0.i r1 = r5.f1411c     // Catch:{ all -> 0x0013 }
            r1.throwIfRecycled()     // Catch:{ all -> 0x0013 }
            int r1 = r5.f1408B     // Catch:{ all -> 0x0013 }
            r2 = 6
            if (r1 != r2) goto L_0x0015
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return
        L_0x0013:
            r1 = move-exception
            goto L_0x0069
        L_0x0015:
            boolean r1 = r5.f1433z     // Catch:{ all -> 0x0013 }
            if (r1 != 0) goto L_0x0059
            U0.i r1 = r5.f1411c     // Catch:{ all -> 0x0013 }
            r1.throwIfRecycled()     // Catch:{ all -> 0x0013 }
            Q0.k r1 = r5.f1420m     // Catch:{ all -> 0x0013 }
            r1.removeCallback(r5)     // Catch:{ all -> 0x0013 }
            z0.s r1 = r5.f1425r     // Catch:{ all -> 0x0013 }
            r3 = 0
            if (r1 == 0) goto L_0x002d
            r1.cancel()     // Catch:{ all -> 0x0013 }
            r5.f1425r = r3     // Catch:{ all -> 0x0013 }
        L_0x002d:
            z0.I r1 = r5.f1424q     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0034
            r5.f1424q = r3     // Catch:{ all -> 0x0013 }
            r3 = r1
        L_0x0034:
            java.lang.Object r1 = r5.f1413e     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x003e
            boolean r1 = r1.e(r5)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0047
        L_0x003e:
            Q0.k r1 = r5.f1420m     // Catch:{ all -> 0x0013 }
            android.graphics.drawable.Drawable r4 = r5.b()     // Catch:{ all -> 0x0013 }
            r1.onLoadCleared(r4)     // Catch:{ all -> 0x0013 }
        L_0x0047:
            java.lang.String r1 = "GlideRequest"
            int r4 = r5.f1409a     // Catch:{ all -> 0x0013 }
            U0.h.endSectionAsync(r1, r4)     // Catch:{ all -> 0x0013 }
            r5.f1408B = r2     // Catch:{ all -> 0x0013 }
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0058
            z0.t r0 = r5.f1427t
            r0.release(r3)
        L_0x0058:
            return
        L_0x0059:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0013 }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x0013 }
            throw r1     // Catch:{ all -> 0x0013 }
        L_0x0061:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0013 }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x0013 }
            throw r1     // Catch:{ all -> 0x0013 }
        L_0x0069:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.h.clear():void");
    }

    /* JADX WARNING: type inference failed for: r8v2, types: [P0.e, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v4, types: [P0.e, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v0, types: [P0.e, java.lang.Object] */
    public final void d(C0827E e2, int i2) {
        boolean z2;
        Drawable drawable;
        this.f1411c.throwIfRecycled();
        synchronized (this.f1412d) {
            try {
                e2.setOrigin(this.f1407A);
                int i3 = this.f1414f.f4180i;
                if (i3 <= i2) {
                    Log.w("Glide", "Load failed for [" + this.f1415g + "] with dimensions [" + this.f1431x + "x" + this.f1432y + "]", e2);
                    if (i3 <= 4) {
                        e2.logRootCauses("Glide");
                    }
                }
                this.f1425r = null;
                this.f1408B = 5;
                ? r8 = this.f1413e;
                if (r8 != 0) {
                    r8.onRequestFailed(this);
                }
                boolean z3 = true;
                this.f1433z = true;
                ArrayList arrayList = this.f1421n;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    z2 = false;
                    while (it.hasNext()) {
                        c cVar = (c) it.next();
                        ? r5 = this.f1413e;
                        if (r5 != 0) {
                            boolean a3 = r5.b().a();
                        }
                        z2 |= cVar.a();
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    ? r2 = this.f1413e;
                    if (r2 != 0) {
                        if (!r2.d(this)) {
                            z3 = false;
                        }
                    }
                    if (z3) {
                        if (this.f1415g == null) {
                            if (this.f1430w == null) {
                                this.f1416i.getClass();
                                this.f1430w = null;
                            }
                            drawable = this.f1430w;
                        } else {
                            drawable = null;
                        }
                        if (drawable == null) {
                            if (this.f1428u == null) {
                                this.f1416i.getClass();
                                this.f1428u = null;
                            }
                            drawable = this.f1428u;
                        }
                        if (drawable == null) {
                            drawable = b();
                        }
                        this.f1420m.onLoadFailed(drawable);
                    }
                }
                this.f1433z = false;
                U0.h.endSectionAsync("GlideRequest", this.f1409a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [P0.e, java.lang.Object] */
    public final void e(C0831I i2, Object obj, C0783a aVar, boolean z2) {
        boolean z3;
        ? r6 = this.f1413e;
        if (r6 != 0) {
            boolean a3 = r6.b().a();
        }
        this.f1408B = 4;
        this.f1424q = i2;
        if (this.f1414f.f4180i <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + aVar + " for " + this.f1415g + " with size [" + this.f1431x + "x" + this.f1432y + "] in " + l.a(this.f1426s) + " ms");
        }
        if (r6 != 0) {
            r6.onRequestSuccess(this);
        }
        this.f1433z = true;
        try {
            ArrayList arrayList = this.f1421n;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                z3 = false;
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    z3 = z3 | cVar.c() | cVar.b();
                }
            } else {
                z3 = false;
            }
            if (!z3) {
                this.f1422o.getClass();
                this.f1420m.onResourceReady(obj, a.f1521a);
            }
            this.f1433z = false;
            U0.h.endSectionAsync("GlideRequest", this.f1409a);
        } catch (Throwable th) {
            this.f1433z = false;
            throw th;
        }
    }

    public final boolean f() {
        boolean z2;
        synchronized (this.f1412d) {
            if (this.f1408B == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public final boolean g(d dVar) {
        int i2;
        int i3;
        Object obj;
        Class cls;
        a aVar;
        com.bumptech.glide.i iVar;
        int i4;
        int i5;
        int i6;
        Object obj2;
        Class cls2;
        a aVar2;
        com.bumptech.glide.i iVar2;
        int i7;
        boolean z2;
        boolean z3;
        d dVar2 = dVar;
        if (!(dVar2 instanceof h)) {
            return false;
        }
        synchronized (this.f1412d) {
            try {
                i2 = this.f1417j;
                i3 = this.f1418k;
                obj = this.f1415g;
                cls = this.h;
                aVar = this.f1416i;
                iVar = this.f1419l;
                ArrayList arrayList = this.f1421n;
                if (arrayList != null) {
                    i4 = arrayList.size();
                } else {
                    i4 = 0;
                }
            } finally {
                while (true) {
                }
            }
        }
        h hVar = (h) dVar2;
        synchronized (hVar.f1412d) {
            try {
                i5 = hVar.f1417j;
                i6 = hVar.f1418k;
                obj2 = hVar.f1415g;
                cls2 = hVar.h;
                aVar2 = hVar.f1416i;
                iVar2 = hVar.f1419l;
                ArrayList arrayList2 = hVar.f1421n;
                if (arrayList2 != null) {
                    i7 = arrayList2.size();
                } else {
                    i7 = 0;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (i2 != i5 || i3 != i6) {
            return false;
        }
        char[] cArr = T0.s.f1748a;
        if (obj != null) {
            z2 = obj.equals(obj2);
        } else if (obj2 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || !cls.equals(cls2)) {
            return false;
        }
        if (aVar != null) {
            z3 = aVar.e(aVar2);
        } else if (aVar2 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && iVar == iVar2 && i4 == i7) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        boolean z2;
        synchronized (this.f1412d) {
            if (this.f1408B == 6) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public final boolean isRunning() {
        boolean z2;
        synchronized (this.f1412d) {
            int i2 = this.f1408B;
            if (i2 != 2) {
                if (i2 != 3) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        return z2;
    }

    public void onLoadFailed(C0827E e2) {
        d(e2, 5);
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [P0.e, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005c, code lost:
        r6.f1427t.release(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0061, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onResourceReady(z0.C0831I r7, x0.C0783a r8, boolean r9) {
        /*
            r6 = this;
            java.lang.String r0 = "Expected to receive an object of "
            java.lang.String r1 = "Expected to receive a Resource<R> with an object of "
            U0.i r2 = r6.f1411c
            r2.throwIfRecycled()
            r2 = 0
            java.lang.Object r3 = r6.f1412d     // Catch:{ all -> 0x00b7 }
            monitor-enter(r3)     // Catch:{ all -> 0x00b7 }
            r6.f1425r = r2     // Catch:{ all -> 0x002e }
            if (r7 != 0) goto L_0x0031
            z0.E r7 = new z0.E     // Catch:{ all -> 0x002e }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x002e }
            r8.<init>(r1)     // Catch:{ all -> 0x002e }
            java.lang.Class r9 = r6.h     // Catch:{ all -> 0x002e }
            r8.append(r9)     // Catch:{ all -> 0x002e }
            java.lang.String r9 = " inside, but instead got null."
            r8.append(r9)     // Catch:{ all -> 0x002e }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x002e }
            r7.<init>(r8)     // Catch:{ all -> 0x002e }
            r6.onLoadFailed(r7)     // Catch:{ all -> 0x002e }
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            return
        L_0x002e:
            r7 = move-exception
            goto L_0x00b5
        L_0x0031:
            java.lang.Object r1 = r7.get()     // Catch:{ all -> 0x002e }
            if (r1 == 0) goto L_0x006b
            java.lang.Class r4 = r6.h     // Catch:{ all -> 0x002e }
            java.lang.Class r5 = r1.getClass()     // Catch:{ all -> 0x002e }
            boolean r4 = r4.isAssignableFrom(r5)     // Catch:{ all -> 0x002e }
            if (r4 != 0) goto L_0x0044
            goto L_0x006b
        L_0x0044:
            java.lang.Object r0 = r6.f1413e     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x0066
            boolean r0 = r0.c(r6)     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x004f
            goto L_0x0066
        L_0x004f:
            r6.f1424q = r2     // Catch:{ all -> 0x0062 }
            r8 = 4
            r6.f1408B = r8     // Catch:{ all -> 0x0062 }
            java.lang.String r8 = "GlideRequest"
            int r9 = r6.f1409a     // Catch:{ all -> 0x0062 }
            U0.h.endSectionAsync(r8, r9)     // Catch:{ all -> 0x0062 }
            monitor-exit(r3)     // Catch:{ all -> 0x0062 }
        L_0x005c:
            z0.t r8 = r6.f1427t
            r8.release(r7)
            return
        L_0x0062:
            r8 = move-exception
            r2 = r7
            r7 = r8
            goto L_0x00b5
        L_0x0066:
            r6.e(r7, r1, r8, r9)     // Catch:{ all -> 0x002e }
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            return
        L_0x006b:
            r6.f1424q = r2     // Catch:{ all -> 0x0062 }
            z0.E r8 = new z0.E     // Catch:{ all -> 0x0062 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0062 }
            r9.<init>(r0)     // Catch:{ all -> 0x0062 }
            java.lang.Class r0 = r6.h     // Catch:{ all -> 0x0062 }
            r9.append(r0)     // Catch:{ all -> 0x0062 }
            java.lang.String r0 = " but instead got "
            r9.append(r0)     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x0085
            java.lang.Class r0 = r1.getClass()     // Catch:{ all -> 0x0062 }
            goto L_0x0087
        L_0x0085:
            java.lang.String r0 = ""
        L_0x0087:
            r9.append(r0)     // Catch:{ all -> 0x0062 }
            java.lang.String r0 = "{"
            r9.append(r0)     // Catch:{ all -> 0x0062 }
            r9.append(r1)     // Catch:{ all -> 0x0062 }
            java.lang.String r0 = "} inside Resource{"
            r9.append(r0)     // Catch:{ all -> 0x0062 }
            r9.append(r7)     // Catch:{ all -> 0x0062 }
            java.lang.String r0 = "}."
            r9.append(r0)     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x00a4
            java.lang.String r0 = ""
            goto L_0x00a6
        L_0x00a4:
            java.lang.String r0 = " To indicate failure return a null Resource object, rather than a Resource object containing null data."
        L_0x00a6:
            r9.append(r0)     // Catch:{ all -> 0x0062 }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x0062 }
            r8.<init>(r9)     // Catch:{ all -> 0x0062 }
            r6.onLoadFailed(r8)     // Catch:{ all -> 0x0062 }
            monitor-exit(r3)     // Catch:{ all -> 0x0062 }
            goto L_0x005c
        L_0x00b5:
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            throw r7     // Catch:{ all -> 0x00b7 }
        L_0x00b7:
            r7 = move-exception
            if (r2 == 0) goto L_0x00bf
            z0.t r8 = r6.f1427t
            r8.release(r2)
        L_0x00bf:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.h.onResourceReady(z0.I, x0.a, boolean):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: P0.h} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onSizeReady(int r22, int r23) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r23
            java.lang.String r3 = "finished onSizeReady in "
            java.lang.String r4 = "finished setup for calling load in "
            java.lang.String r5 = "Got onSizeReady in "
            U0.i r6 = r1.f1411c
            r6.throwIfRecycled()
            java.lang.Object r6 = r1.f1412d
            monitor-enter(r6)
            boolean r20 = f1406C     // Catch:{ all -> 0x002e }
            if (r20 == 0) goto L_0x0033
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x002e }
            r7.<init>(r5)     // Catch:{ all -> 0x002e }
            long r8 = r1.f1426s     // Catch:{ all -> 0x002e }
            double r8 = T0.l.a(r8)     // Catch:{ all -> 0x002e }
            r7.append(r8)     // Catch:{ all -> 0x002e }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x002e }
            r1.c(r5)     // Catch:{ all -> 0x002e }
            goto L_0x0033
        L_0x002e:
            r0 = move-exception
            r3 = r1
            r1 = r6
            goto L_0x00fc
        L_0x0033:
            int r5 = r1.f1408B     // Catch:{ all -> 0x002e }
            r7 = 3
            if (r5 == r7) goto L_0x003a
            monitor-exit(r6)     // Catch:{ all -> 0x002e }
            return
        L_0x003a:
            r5 = 2
            r1.f1408B = r5     // Catch:{ all -> 0x002e }
            P0.a r7 = r1.f1416i     // Catch:{ all -> 0x002e }
            r7.getClass()     // Catch:{ all -> 0x002e }
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r8) goto L_0x0049
            goto L_0x0050
        L_0x0049:
            float r0 = (float) r0     // Catch:{ all -> 0x002e }
            float r0 = r0 * r7
            int r0 = java.lang.Math.round(r0)     // Catch:{ all -> 0x002e }
        L_0x0050:
            r1.f1431x = r0     // Catch:{ all -> 0x002e }
            if (r2 != r8) goto L_0x0056
            r0 = r2
            goto L_0x005d
        L_0x0056:
            float r0 = (float) r2     // Catch:{ all -> 0x002e }
            float r7 = r7 * r0
            int r0 = java.lang.Math.round(r7)     // Catch:{ all -> 0x002e }
        L_0x005d:
            r1.f1432y = r0     // Catch:{ all -> 0x002e }
            if (r20 == 0) goto L_0x0076
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x002e }
            r0.<init>(r4)     // Catch:{ all -> 0x002e }
            long r7 = r1.f1426s     // Catch:{ all -> 0x002e }
            double r7 = T0.l.a(r7)     // Catch:{ all -> 0x002e }
            r0.append(r7)     // Catch:{ all -> 0x002e }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x002e }
            r1.c(r0)     // Catch:{ all -> 0x002e }
        L_0x0076:
            z0.t r2 = r1.f1427t     // Catch:{ all -> 0x002e }
            r0 = r3
            com.bumptech.glide.f r3 = r1.f1414f     // Catch:{ all -> 0x002e }
            java.lang.Object r4 = r1.f1415g     // Catch:{ all -> 0x002e }
            P0.a r7 = r1.f1416i     // Catch:{ all -> 0x002e }
            r8 = 2
            x0.g r5 = r7.f1390g     // Catch:{ all -> 0x002e }
            r9 = r6
            int r6 = r1.f1431x     // Catch:{ all -> 0x00f9 }
            int r10 = r1.f1432y     // Catch:{ all -> 0x00f9 }
            r11 = 2
            java.lang.Class r8 = r7.f1394l     // Catch:{ all -> 0x00f9 }
            r12 = r9
            java.lang.Class r9 = r1.h     // Catch:{ all -> 0x00f5 }
            r13 = r10
            com.bumptech.glide.i r10 = r1.f1419l     // Catch:{ all -> 0x00f5 }
            r14 = 2
            z0.q r11 = r7.f1385b     // Catch:{ all -> 0x00f5 }
            r15 = r12
            T0.d r12 = r7.f1393k     // Catch:{ all -> 0x00f1 }
            r16 = r13
            boolean r13 = r7.h     // Catch:{ all -> 0x00f1 }
            r17 = 2
            boolean r14 = r7.f1398p     // Catch:{ all -> 0x00f1 }
            r18 = r15
            x0.k r15 = r7.f1392j     // Catch:{ all -> 0x00ec }
            r22 = r0
            boolean r0 = r7.f1387d     // Catch:{ all -> 0x00ec }
            boolean r7 = r7.f1399q     // Catch:{ all -> 0x00ec }
            r19 = r0
            T0.g r0 = r1.f1423p     // Catch:{ all -> 0x00ec }
            r17 = r18
            r18 = r1
            r1 = r17
            r17 = r7
            r7 = r16
            r16 = r19
            r19 = r0
            r0 = 2
            z0.s r2 = r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x00e8 }
            r3 = r18
            r3.f1425r = r2     // Catch:{ all -> 0x00cb }
            int r2 = r3.f1408B     // Catch:{ all -> 0x00cb }
            if (r2 == r0) goto L_0x00cd
            r0 = 0
            r3.f1425r = r0     // Catch:{ all -> 0x00cb }
            goto L_0x00cd
        L_0x00cb:
            r0 = move-exception
            goto L_0x00fc
        L_0x00cd:
            if (r20 == 0) goto L_0x00e6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00cb }
            r2 = r22
            r0.<init>(r2)     // Catch:{ all -> 0x00cb }
            long r4 = r3.f1426s     // Catch:{ all -> 0x00cb }
            double r4 = T0.l.a(r4)     // Catch:{ all -> 0x00cb }
            r0.append(r4)     // Catch:{ all -> 0x00cb }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00cb }
            r3.c(r0)     // Catch:{ all -> 0x00cb }
        L_0x00e6:
            monitor-exit(r1)     // Catch:{ all -> 0x00cb }
            return
        L_0x00e8:
            r0 = move-exception
            r3 = r18
            goto L_0x00fc
        L_0x00ec:
            r0 = move-exception
            r3 = r1
            r1 = r18
            goto L_0x00fc
        L_0x00f1:
            r0 = move-exception
            r3 = r1
            r1 = r15
            goto L_0x00fc
        L_0x00f5:
            r0 = move-exception
            r3 = r1
            r1 = r12
            goto L_0x00fc
        L_0x00f9:
            r0 = move-exception
            r3 = r1
            r1 = r9
        L_0x00fc:
            monitor-exit(r1)     // Catch:{ all -> 0x00cb }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.h.onSizeReady(int, int):void");
    }

    public void pause() {
        synchronized (this.f1412d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f1412d) {
            obj = this.f1415g;
            cls = this.h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
