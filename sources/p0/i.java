package P0;

import I.c;

public class i implements e, d {

    /* renamed from: a  reason: collision with root package name */
    public final e f1434a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1435b;

    /* renamed from: c  reason: collision with root package name */
    public volatile d f1436c;

    /* renamed from: d  reason: collision with root package name */
    public volatile d f1437d;

    /* renamed from: e  reason: collision with root package name */
    public int f1438e = 3;

    /* renamed from: f  reason: collision with root package name */
    public int f1439f = 3;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1440g;

    public i(Object obj, e eVar) {
        this.f1435b = obj;
        this.f1434a = eVar;
    }

    public final boolean a() {
        boolean z2;
        synchronized (this.f1435b) {
            try {
                if (!this.f1437d.a()) {
                    if (!this.f1436c.a()) {
                        z2 = false;
                    }
                }
                z2 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public final e b() {
        e eVar;
        synchronized (this.f1435b) {
            try {
                e eVar2 = this.f1434a;
                if (eVar2 != null) {
                    eVar = eVar2.b();
                } else {
                    eVar = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public void begin() {
        synchronized (this.f1435b) {
            try {
                this.f1440g = true;
                if (!(this.f1438e == 4 || this.f1439f == 1)) {
                    this.f1439f = 1;
                    this.f1437d.begin();
                }
                if (this.f1440g && this.f1438e != 1) {
                    this.f1438e = 1;
                    this.f1436c.begin();
                }
                this.f1440g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(d dVar) {
        boolean z2;
        synchronized (this.f1435b) {
            try {
                e eVar = this.f1434a;
                if (eVar == null || eVar.c(this)) {
                    if (!dVar.equals(this.f1436c)) {
                        if (this.f1438e != 4) {
                        }
                    }
                    z2 = true;
                }
                z2 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public void clear() {
        synchronized (this.f1435b) {
            this.f1440g = false;
            this.f1438e = 3;
            this.f1439f = 3;
            this.f1437d.clear();
            this.f1436c.clear();
        }
    }

    public final boolean d(d dVar) {
        boolean z2;
        synchronized (this.f1435b) {
            try {
                e eVar = this.f1434a;
                if ((eVar == null || eVar.d(this)) && dVar.equals(this.f1436c) && !a()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public final boolean e(d dVar) {
        boolean z2;
        synchronized (this.f1435b) {
            try {
                e eVar = this.f1434a;
                if ((eVar == null || eVar.e(this)) && dVar.equals(this.f1436c) && this.f1438e != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public final boolean f() {
        boolean z2;
        synchronized (this.f1435b) {
            if (this.f1438e == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public final boolean g(d dVar) {
        if (dVar instanceof i) {
            i iVar = (i) dVar;
            if (this.f1436c != null ? this.f1436c.g(iVar.f1436c) : iVar.f1436c == null) {
                if (this.f1437d == null) {
                    if (iVar.f1437d == null) {
                        return true;
                    }
                } else if (this.f1437d.g(iVar.f1437d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean h() {
        boolean z2;
        synchronized (this.f1435b) {
            if (this.f1438e == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public final boolean isRunning() {
        boolean z2;
        synchronized (this.f1435b) {
            z2 = true;
            if (this.f1438e != 1) {
                z2 = false;
            }
        }
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onRequestFailed(P0.d r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f1435b
            monitor-enter(r0)
            P0.d r1 = r2.f1436c     // Catch:{ all -> 0x0010 }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x0010 }
            r1 = 5
            if (r3 != 0) goto L_0x0012
            r2.f1439f = r1     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r3 = move-exception
            goto L_0x001d
        L_0x0012:
            r2.f1438e = r1     // Catch:{ all -> 0x0010 }
            P0.e r3 = r2.f1434a     // Catch:{ all -> 0x0010 }
            if (r3 == 0) goto L_0x001b
            r3.onRequestFailed(r2)     // Catch:{ all -> 0x0010 }
        L_0x001b:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.i.onRequestFailed(P0.d):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0029, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onRequestSuccess(P0.d r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f1435b
            monitor-enter(r0)
            P0.d r1 = r2.f1437d     // Catch:{ all -> 0x0010 }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x0010 }
            r1 = 4
            if (r3 == 0) goto L_0x0012
            r2.f1439f = r1     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r3 = move-exception
            goto L_0x002a
        L_0x0012:
            r2.f1438e = r1     // Catch:{ all -> 0x0010 }
            P0.e r3 = r2.f1434a     // Catch:{ all -> 0x0010 }
            if (r3 == 0) goto L_0x001b
            r3.onRequestSuccess(r2)     // Catch:{ all -> 0x0010 }
        L_0x001b:
            int r3 = r2.f1439f     // Catch:{ all -> 0x0010 }
            boolean r3 = I.c.f(r3)     // Catch:{ all -> 0x0010 }
            if (r3 != 0) goto L_0x0028
            P0.d r3 = r2.f1437d     // Catch:{ all -> 0x0010 }
            r3.clear()     // Catch:{ all -> 0x0010 }
        L_0x0028:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.i.onRequestSuccess(P0.d):void");
    }

    public void pause() {
        synchronized (this.f1435b) {
            try {
                if (!c.f(this.f1439f)) {
                    this.f1439f = 2;
                    this.f1437d.pause();
                }
                if (!c.f(this.f1438e)) {
                    this.f1438e = 2;
                    this.f1436c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setRequests(d dVar, d dVar2) {
        this.f1436c = dVar;
        this.f1437d = dVar2;
    }
}
