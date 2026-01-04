package a2;

import I1.k;
import I1.l;
import Y1.B;
import Y1.C0192i;
import Y1.C0207y;
import Y1.J;
import Y1.K;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class j extends C0207y implements K {
    public static final AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers");

    /* renamed from: c  reason: collision with root package name */
    public final C0207y f2124c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2125d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ K f2126e;

    /* renamed from: f  reason: collision with root package name */
    public final p f2127f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f2128g;
    private volatile int runningWorkers;

    public final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public Runnable f2129a;

        public a(Runnable runnable) {
            this.f2129a = runnable;
        }

        public void run() {
            int i2 = 0;
            while (true) {
                try {
                    this.f2129a.run();
                } catch (Throwable th) {
                    B.handleCoroutineException(l.f1126a, th);
                }
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j.h;
                j jVar = j.this;
                Runnable d3 = jVar.d();
                if (d3 != null) {
                    this.f2129a = d3;
                    i2++;
                    if (i2 >= 16) {
                        C0207y yVar = jVar.f2124c;
                        if (yVar.c()) {
                            yVar.dispatch(jVar, this);
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    public j(C0207y yVar, int i2) {
        K k2;
        this.f2124c = yVar;
        this.f2125d = i2;
        if (yVar instanceof K) {
            k2 = (K) yVar;
        } else {
            k2 = null;
        }
        this.f2126e = k2 == null ? J.f1943a : k2;
        this.f2127f = new p(false);
        this.f2128g = new Object();
    }

    public final Runnable d() {
        while (true) {
            Runnable runnable = (Runnable) this.f2127f.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f2128g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f2127f.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public void dispatch(k kVar, Runnable runnable) {
        Runnable d3;
        this.f2127f.a(runnable);
        if (h.get(this) < this.f2125d && e() && (d3 = d()) != null) {
            this.f2124c.dispatch(this, new a(d3));
        }
    }

    public void dispatchYield(k kVar, Runnable runnable) {
        Runnable d3;
        this.f2127f.a(runnable);
        if (h.get(this) < this.f2125d && e() && (d3 = d()) != null) {
            this.f2124c.dispatchYield(this, new a(d3));
        }
    }

    public final boolean e() {
        synchronized (this.f2128g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
            if (atomicIntegerFieldUpdater.get(this) >= this.f2125d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    public void scheduleResumeAfterDelay(long j2, C0192i iVar) {
        this.f2126e.scheduleResumeAfterDelay(j2, iVar);
    }
}
