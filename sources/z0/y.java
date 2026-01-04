package z0;

import B0.s;
import C0.g;
import P0.h;
import T0.q;
import U0.d;
import U0.e;
import U0.i;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import x0.C0783a;

public final class y implements C0843k, e {

    /* renamed from: w  reason: collision with root package name */
    public static final s f8028w = new s(19);

    /* renamed from: a  reason: collision with root package name */
    public final x f8029a = new x(new ArrayList(2));

    /* renamed from: b  reason: collision with root package name */
    public final i f8030b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final t f8031c;

    /* renamed from: d  reason: collision with root package name */
    public final d f8032d;

    /* renamed from: e  reason: collision with root package name */
    public final s f8033e;

    /* renamed from: f  reason: collision with root package name */
    public final t f8034f;

    /* renamed from: g  reason: collision with root package name */
    public final g f8035g;
    public final g h;

    /* renamed from: i  reason: collision with root package name */
    public final g f8036i;

    /* renamed from: j  reason: collision with root package name */
    public final AtomicInteger f8037j = new AtomicInteger();

    /* renamed from: k  reason: collision with root package name */
    public C0823A f8038k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f8039l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f8040m;

    /* renamed from: n  reason: collision with root package name */
    public C0831I f8041n;

    /* renamed from: o  reason: collision with root package name */
    public C0783a f8042o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f8043p;

    /* renamed from: q  reason: collision with root package name */
    public C0827E f8044q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f8045r;

    /* renamed from: s  reason: collision with root package name */
    public C0825C f8046s;

    /* renamed from: t  reason: collision with root package name */
    public n f8047t;

    /* renamed from: u  reason: collision with root package name */
    public volatile boolean f8048u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f8049v;

    /* JADX WARNING: type inference failed for: r0v1, types: [U0.i, java.lang.Object] */
    public y(g gVar, g gVar2, g gVar3, g gVar4, t tVar, t tVar2, d dVar) {
        s sVar = f8028w;
        this.f8035g = gVar;
        this.h = gVar2;
        this.f8036i = gVar4;
        this.f8034f = tVar;
        this.f8031c = tVar2;
        this.f8032d = dVar;
        this.f8033e = sVar;
    }

    public final i a() {
        return this.f8030b;
    }

    public final synchronized void b(h hVar, T0.g gVar) {
        try {
            this.f8030b.throwIfRecycled();
            x xVar = this.f8029a;
            xVar.getClass();
            xVar.f8027a.add(new w(hVar, gVar));
            if (this.f8043p) {
                d(1);
                gVar.execute(new v(this, hVar));
            } else if (this.f8045r) {
                d(1);
                gVar.execute(new u(this, hVar));
            } else {
                q.checkArgument(!this.f8048u, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final void c() {
        boolean z2;
        C0825C c3;
        synchronized (this) {
            try {
                this.f8030b.throwIfRecycled();
                q.checkArgument(e(), "Not yet complete!");
                int decrementAndGet = this.f8037j.decrementAndGet();
                if (decrementAndGet >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q.checkArgument(z2, "Can't decrement below 0");
                if (decrementAndGet == 0) {
                    c3 = this.f8046s;
                    h();
                } else {
                    c3 = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (c3 != null) {
            c3.d();
        }
    }

    public final synchronized void d(int i2) {
        C0825C c3;
        q.checkArgument(e(), "Not yet complete!");
        if (this.f8037j.getAndAdd(i2) == 0 && (c3 = this.f8046s) != null) {
            c3.a();
        }
    }

    public final boolean e() {
        if (this.f8045r || this.f8043p || this.f8048u) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        r4.f8034f.onEngineJobComplete(r4, r1, (z0.C0825C) null);
        r0 = r3.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r0.hasNext() == false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0049, code lost:
        r1 = (z0.w) r0.next();
        r1.f8026b.execute(new z0.u(r4, r1.f8025a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005c, code lost:
        c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005f, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r4 = this;
            monitor-enter(r4)
            U0.i r0 = r4.f8030b     // Catch:{ all -> 0x000f }
            r0.throwIfRecycled()     // Catch:{ all -> 0x000f }
            boolean r0 = r4.f8048u     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0011
            r4.h()     // Catch:{ all -> 0x000f }
            monitor-exit(r4)     // Catch:{ all -> 0x000f }
            return
        L_0x000f:
            r0 = move-exception
            goto L_0x0070
        L_0x0011:
            z0.x r0 = r4.f8029a     // Catch:{ all -> 0x000f }
            java.util.ArrayList r0 = r0.f8027a     // Catch:{ all -> 0x000f }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x0068
            boolean r0 = r4.f8045r     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x0060
            r0 = 1
            r4.f8045r = r0     // Catch:{ all -> 0x000f }
            z0.A r1 = r4.f8038k     // Catch:{ all -> 0x000f }
            z0.x r2 = r4.f8029a     // Catch:{ all -> 0x000f }
            r2.getClass()     // Catch:{ all -> 0x000f }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x000f }
            java.util.ArrayList r2 = r2.f8027a     // Catch:{ all -> 0x000f }
            r3.<init>(r2)     // Catch:{ all -> 0x000f }
            int r2 = r3.size()     // Catch:{ all -> 0x000f }
            int r2 = r2 + r0
            r4.d(r2)     // Catch:{ all -> 0x000f }
            monitor-exit(r4)     // Catch:{ all -> 0x000f }
            z0.t r0 = r4.f8034f
            r2 = 0
            r0.onEngineJobComplete(r4, r1, r2)
            java.util.Iterator r0 = r3.iterator()
        L_0x0043:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x005c
            java.lang.Object r1 = r0.next()
            z0.w r1 = (z0.w) r1
            java.util.concurrent.Executor r2 = r1.f8026b
            z0.u r3 = new z0.u
            P0.h r1 = r1.f8025a
            r3.<init>(r4, r1)
            r2.execute(r3)
            goto L_0x0043
        L_0x005c:
            r4.c()
            return
        L_0x0060:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x000f }
            java.lang.String r1 = "Already failed once"
            r0.<init>(r1)     // Catch:{ all -> 0x000f }
            throw r0     // Catch:{ all -> 0x000f }
        L_0x0068:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x000f }
            java.lang.String r1 = "Received an exception without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x000f }
            throw r0     // Catch:{ all -> 0x000f }
        L_0x0070:
            monitor-exit(r4)     // Catch:{ all -> 0x000f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.y.f():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0055, code lost:
        r7.f8034f.onEngineJobComplete(r7, r0, r1);
        r0 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0062, code lost:
        if (r0.hasNext() == false) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0064, code lost:
        r1 = (z0.w) r0.next();
        r1.f8026b.execute(new z0.v(r7, r1.f8025a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0077, code lost:
        c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r7 = this;
            monitor-enter(r7)
            U0.i r0 = r7.f8030b     // Catch:{ all -> 0x0014 }
            r0.throwIfRecycled()     // Catch:{ all -> 0x0014 }
            boolean r0 = r7.f8048u     // Catch:{ all -> 0x0014 }
            if (r0 == 0) goto L_0x0016
            z0.I r0 = r7.f8041n     // Catch:{ all -> 0x0014 }
            r0.recycle()     // Catch:{ all -> 0x0014 }
            r7.h()     // Catch:{ all -> 0x0014 }
            monitor-exit(r7)     // Catch:{ all -> 0x0014 }
            return
        L_0x0014:
            r0 = move-exception
            goto L_0x008b
        L_0x0016:
            z0.x r0 = r7.f8029a     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r0 = r0.f8027a     // Catch:{ all -> 0x0014 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x0083
            boolean r0 = r7.f8043p     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x007b
            B0.s r0 = r7.f8033e     // Catch:{ all -> 0x0014 }
            z0.I r2 = r7.f8041n     // Catch:{ all -> 0x0014 }
            boolean r3 = r7.f8039l     // Catch:{ all -> 0x0014 }
            z0.A r5 = r7.f8038k     // Catch:{ all -> 0x0014 }
            z0.t r6 = r7.f8031c     // Catch:{ all -> 0x0014 }
            r0.getClass()     // Catch:{ all -> 0x0014 }
            z0.C r1 = new z0.C     // Catch:{ all -> 0x0014 }
            r4 = 1
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0014 }
            r7.f8046s = r1     // Catch:{ all -> 0x0014 }
            r0 = 1
            r7.f8043p = r0     // Catch:{ all -> 0x0014 }
            z0.x r1 = r7.f8029a     // Catch:{ all -> 0x0014 }
            r1.getClass()     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r1 = r1.f8027a     // Catch:{ all -> 0x0014 }
            r2.<init>(r1)     // Catch:{ all -> 0x0014 }
            int r1 = r2.size()     // Catch:{ all -> 0x0014 }
            int r1 = r1 + r0
            r7.d(r1)     // Catch:{ all -> 0x0014 }
            z0.A r0 = r7.f8038k     // Catch:{ all -> 0x0014 }
            z0.C r1 = r7.f8046s     // Catch:{ all -> 0x0014 }
            monitor-exit(r7)     // Catch:{ all -> 0x0014 }
            z0.t r3 = r7.f8034f
            r3.onEngineJobComplete(r7, r0, r1)
            java.util.Iterator r0 = r2.iterator()
        L_0x005e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0077
            java.lang.Object r1 = r0.next()
            z0.w r1 = (z0.w) r1
            java.util.concurrent.Executor r2 = r1.f8026b
            z0.v r3 = new z0.v
            P0.h r1 = r1.f8025a
            r3.<init>(r7, r1)
            r2.execute(r3)
            goto L_0x005e
        L_0x0077:
            r7.c()
            return
        L_0x007b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0014 }
            java.lang.String r1 = "Already have resource"
            r0.<init>(r1)     // Catch:{ all -> 0x0014 }
            throw r0     // Catch:{ all -> 0x0014 }
        L_0x0083:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0014 }
            java.lang.String r1 = "Received a resource without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x0014 }
            throw r0     // Catch:{ all -> 0x0014 }
        L_0x008b:
            monitor-exit(r7)     // Catch:{ all -> 0x0014 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.y.g():void");
    }

    public final synchronized void h() {
        if (this.f8038k != null) {
            this.f8029a.f8027a.clear();
            this.f8038k = null;
            this.f8046s = null;
            this.f8041n = null;
            this.f8045r = false;
            this.f8048u = false;
            this.f8043p = false;
            this.f8049v = false;
            this.f8047t.i();
            this.f8047t = null;
            this.f8044q = null;
            this.f8042o = null;
            this.f8032d.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void i(h hVar) {
        try {
            this.f8030b.throwIfRecycled();
            x xVar = this.f8029a;
            xVar.f8027a.remove(new w(hVar, T0.i.f1732b));
            if (this.f8029a.f8027a.isEmpty()) {
                if (!e()) {
                    this.f8048u = true;
                    this.f8047t.cancel();
                    this.f8034f.onEngineJobCancelled(this, this.f8038k);
                }
                if (!this.f8043p) {
                    if (this.f8045r) {
                    }
                }
                if (this.f8037j.get() == 0) {
                    h();
                }
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public void onLoadFailed(C0827E e2) {
        synchronized (this) {
            this.f8044q = e2;
        }
        f();
    }

    public void onResourceReady(C0831I i2, C0783a aVar, boolean z2) {
        synchronized (this) {
            this.f8041n = i2;
            this.f8042o = aVar;
            this.f8049v = z2;
        }
        g();
    }

    public void reschedule(n nVar) {
        g gVar;
        if (this.f8040m) {
            gVar = this.f8036i;
        } else {
            gVar = this.h;
        }
        gVar.execute(nVar);
    }

    public synchronized void start(n nVar) {
        g gVar;
        this.f8047t = nVar;
        int f2 = nVar.f(1);
        if (f2 != 2) {
            if (f2 != 3) {
                if (this.f8040m) {
                    gVar = this.f8036i;
                } else {
                    gVar = this.h;
                }
                gVar.execute(nVar);
            }
        }
        gVar = this.f8035g;
        gVar.execute(nVar);
    }
}
