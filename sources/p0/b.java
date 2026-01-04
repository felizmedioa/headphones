package P0;

public final class b implements e, d {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1400a;

    /* renamed from: b  reason: collision with root package name */
    public final e f1401b;

    /* renamed from: c  reason: collision with root package name */
    public volatile d f1402c;

    /* renamed from: d  reason: collision with root package name */
    public volatile d f1403d;

    /* renamed from: e  reason: collision with root package name */
    public int f1404e = 3;

    /* renamed from: f  reason: collision with root package name */
    public int f1405f = 3;

    public b(Object obj, e eVar) {
        this.f1400a = obj;
        this.f1401b = eVar;
    }

    public final boolean a() {
        boolean z2;
        synchronized (this.f1400a) {
            try {
                if (!this.f1402c.a()) {
                    if (!this.f1403d.a()) {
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
        synchronized (this.f1400a) {
            try {
                e eVar2 = this.f1401b;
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
        synchronized (this.f1400a) {
            try {
                if (this.f1404e != 1) {
                    this.f1404e = 1;
                    this.f1402c.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(d dVar) {
        boolean z2;
        synchronized (this.f1400a) {
            e eVar = this.f1401b;
            if (eVar != null) {
                if (!eVar.c(this)) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        return z2;
    }

    public void clear() {
        synchronized (this.f1400a) {
            try {
                this.f1404e = 3;
                this.f1402c.clear();
                if (this.f1405f != 3) {
                    this.f1405f = 3;
                    this.f1403d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(d dVar) {
        boolean z2;
        boolean z3;
        int i2;
        synchronized (this.f1400a) {
            e eVar = this.f1401b;
            z2 = false;
            if (eVar == null || eVar.d(this)) {
                if (this.f1404e != 5) {
                    z3 = dVar.equals(this.f1402c);
                } else if (!dVar.equals(this.f1403d) || !((i2 = this.f1405f) == 4 || i2 == 5)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final boolean e(d dVar) {
        boolean z2;
        synchronized (this.f1400a) {
            e eVar = this.f1401b;
            if ((eVar == null || eVar.e(this)) && dVar.equals(this.f1402c)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public final boolean f() {
        boolean z2;
        synchronized (this.f1400a) {
            try {
                if (this.f1404e != 4) {
                    if (this.f1405f != 4) {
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

    public final boolean g(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (!this.f1402c.g(bVar.f1402c) || !this.f1403d.g(bVar.f1403d)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean h() {
        boolean z2;
        synchronized (this.f1400a) {
            try {
                if (this.f1404e == 3 && this.f1405f == 3) {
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

    public final boolean isRunning() {
        boolean z2;
        synchronized (this.f1400a) {
            try {
                z2 = true;
                if (this.f1404e != 1) {
                    if (this.f1405f != 1) {
                        z2 = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onRequestFailed(P0.d r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f1400a
            monitor-enter(r0)
            P0.d r1 = r2.f1403d     // Catch:{ all -> 0x001b }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x001b }
            r1 = 5
            if (r3 != 0) goto L_0x001f
            r2.f1404e = r1     // Catch:{ all -> 0x001b }
            int r3 = r2.f1405f     // Catch:{ all -> 0x001b }
            r1 = 1
            if (r3 == r1) goto L_0x001d
            r2.f1405f = r1     // Catch:{ all -> 0x001b }
            P0.d r3 = r2.f1403d     // Catch:{ all -> 0x001b }
            r3.begin()     // Catch:{ all -> 0x001b }
            goto L_0x001d
        L_0x001b:
            r3 = move-exception
            goto L_0x002a
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            return
        L_0x001f:
            r2.f1405f = r1     // Catch:{ all -> 0x001b }
            P0.e r3 = r2.f1401b     // Catch:{ all -> 0x001b }
            if (r3 == 0) goto L_0x0028
            r3.onRequestFailed(r2)     // Catch:{ all -> 0x001b }
        L_0x0028:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            return
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x001b }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.b.onRequestFailed(P0.d):void");
    }

    public void onRequestSuccess(d dVar) {
        synchronized (this.f1400a) {
            try {
                if (dVar.equals(this.f1402c)) {
                    this.f1404e = 4;
                } else if (dVar.equals(this.f1403d)) {
                    this.f1405f = 4;
                }
                e eVar = this.f1401b;
                if (eVar != null) {
                    eVar.onRequestSuccess(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void pause() {
        synchronized (this.f1400a) {
            try {
                if (this.f1404e == 1) {
                    this.f1404e = 2;
                    this.f1402c.pause();
                }
                if (this.f1405f == 1) {
                    this.f1405f = 2;
                    this.f1403d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setRequests(d dVar, d dVar2) {
        this.f1402c = dVar;
        this.f1403d = dVar2;
    }
}
