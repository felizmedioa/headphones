package Y1;

import F1.m;
import Q1.l;
import Y1.U;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public final class I extends U implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: i  reason: collision with root package name */
    public static final I f1941i;

    /* renamed from: j  reason: collision with root package name */
    public static final long f1942j;

    /* JADX WARNING: type inference failed for: r0v0, types: [Y1.U, Y1.T, Y1.I] */
    static {
        Long l2;
        ? u2 = new U();
        f1941i = u2;
        T.incrementUseCount$default(u2, false, 1, (Object) null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        f1942j = timeUnit.toNanos(l2.longValue());
    }

    public static boolean o() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            return true;
        }
        return false;
    }

    public final Thread e() {
        Thread thread = _thread;
        if (thread == null) {
            return n();
        }
        return thread;
    }

    public void enqueue(Runnable runnable) {
        if (debugStatus != 4) {
            super.enqueue(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void ensureStarted$kotlinx_coroutines_core() {
        debugStatus = 0;
        n();
        while (debugStatus == 0) {
            l.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        }
    }

    public final void i(long j2, U.b bVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void m() {
        if (o()) {
            debugStatus = 3;
            U.f1953f.set(this, (Object) null);
            U.f1954g.set(this, (Object) null);
            l.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final synchronized Thread n() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0015, code lost:
        _thread = null;
        m();
        r0 = Y1.C0184c.f1966a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001c, code lost:
        if (r0 == null) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        r0.unregisterTimeLoopThread();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0025, code lost:
        if (k() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0027, code lost:
        e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0037, code lost:
        r3 = Long.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003d, code lost:
        java.lang.Thread.interrupted();
        r5 = l();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        if (r5 != Long.MAX_VALUE) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004a, code lost:
        r9 = Y1.C0184c.f1966a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004c, code lost:
        if (r9 == null) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004e, code lost:
        r9 = r9.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0055, code lost:
        r9 = java.lang.System.nanoTime();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x005b, code lost:
        if (r3 != Long.MAX_VALUE) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x005f, code lost:
        r3 = f1942j + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0060, code lost:
        r9 = r3 - r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0064, code lost:
        if (r9 > 0) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0066, code lost:
        _thread = null;
        m();
        r0 = Y1.C0184c.f1966a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x006d, code lost:
        if (r0 == null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x006f, code lost:
        r0.unregisterTimeLoopThread();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0076, code lost:
        if (k() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0078, code lost:
        e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x007b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x007e, code lost:
        if (r5 <= r9) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0080, code lost:
        r5 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0082, code lost:
        r3 = Long.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0085, code lost:
        if (r5 <= 0) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x008b, code lost:
        if (o() == false) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x008d, code lost:
        _thread = null;
        m();
        r0 = Y1.C0184c.f1966a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0094, code lost:
        if (r0 == null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0096, code lost:
        r0.unregisterTimeLoopThread();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x009d, code lost:
        if (k() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x009f, code lost:
        e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        r7 = Y1.C0184c.f1966a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00a5, code lost:
        if (r7 == null) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00a7, code lost:
        r7.parkNanos(r12, r5);
        r7 = F1.m.f942c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00ad, code lost:
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00ae, code lost:
        if (r7 != null) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00b0, code lost:
        java.util.concurrent.locks.LockSupport.parkNanos(r12, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r12 = this;
            Y1.x0 r0 = Y1.x0.f2020a
            r0.setEventLoop$kotlinx_coroutines_core(r12)
            Y1.b r0 = Y1.C0184c.f1966a
            if (r0 == 0) goto L_0x000c
            r0.registerTimeLoopThread()
        L_0x000c:
            r0 = 0
            monitor-enter(r12)     // Catch:{ all -> 0x0053 }
            boolean r1 = o()     // Catch:{ all -> 0x00b4 }
            if (r1 == 0) goto L_0x002b
            monitor-exit(r12)     // Catch:{ all -> 0x0053 }
            _thread = r0
            r12.m()
            Y1.b r0 = Y1.C0184c.f1966a
            if (r0 == 0) goto L_0x0021
            r0.unregisterTimeLoopThread()
        L_0x0021:
            boolean r0 = r12.k()
            if (r0 != 0) goto L_0x00a2
            r12.e()
            return
        L_0x002b:
            r1 = 1
            debugStatus = r1     // Catch:{ all -> 0x00b4 }
            java.lang.String r1 = "null cannot be cast to non-null type java.lang.Object"
            Q1.l.checkNotNull(r12, r1)     // Catch:{ all -> 0x00b4 }
            r12.notifyAll()     // Catch:{ all -> 0x00b4 }
            monitor-exit(r12)     // Catch:{ all -> 0x0053 }
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3 = r1
        L_0x003d:
            java.lang.Thread.interrupted()     // Catch:{ all -> 0x0053 }
            long r5 = r12.l()     // Catch:{ all -> 0x0053 }
            r7 = 0
            int r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r9 != 0) goto L_0x0082
            Y1.b r9 = Y1.C0184c.f1966a     // Catch:{ all -> 0x0053 }
            if (r9 == 0) goto L_0x0055
            long r9 = r9.a()     // Catch:{ all -> 0x0053 }
            goto L_0x0059
        L_0x0053:
            r1 = move-exception
            goto L_0x00b7
        L_0x0055:
            long r9 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0053 }
        L_0x0059:
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 != 0) goto L_0x0060
            long r3 = f1942j     // Catch:{ all -> 0x0053 }
            long r3 = r3 + r9
        L_0x0060:
            long r9 = r3 - r9
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 > 0) goto L_0x007c
            _thread = r0
            r12.m()
            Y1.b r0 = Y1.C0184c.f1966a
            if (r0 == 0) goto L_0x0072
            r0.unregisterTimeLoopThread()
        L_0x0072:
            boolean r0 = r12.k()
            if (r0 != 0) goto L_0x00a2
            r12.e()
            return
        L_0x007c:
            int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r11 <= 0) goto L_0x0083
            r5 = r9
            goto L_0x0083
        L_0x0082:
            r3 = r1
        L_0x0083:
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x003d
            boolean r7 = o()     // Catch:{ all -> 0x0053 }
            if (r7 == 0) goto L_0x00a3
            _thread = r0
            r12.m()
            Y1.b r0 = Y1.C0184c.f1966a
            if (r0 == 0) goto L_0x0099
            r0.unregisterTimeLoopThread()
        L_0x0099:
            boolean r0 = r12.k()
            if (r0 != 0) goto L_0x00a2
            r12.e()
        L_0x00a2:
            return
        L_0x00a3:
            Y1.b r7 = Y1.C0184c.f1966a     // Catch:{ all -> 0x0053 }
            if (r7 == 0) goto L_0x00ad
            r7.parkNanos(r12, r5)     // Catch:{ all -> 0x0053 }
            F1.m r7 = F1.m.f942c     // Catch:{ all -> 0x0053 }
            goto L_0x00ae
        L_0x00ad:
            r7 = r0
        L_0x00ae:
            if (r7 != 0) goto L_0x003d
            java.util.concurrent.locks.LockSupport.parkNanos(r12, r5)     // Catch:{ all -> 0x0053 }
            goto L_0x003d
        L_0x00b4:
            r1 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x00b4 }
            throw r1     // Catch:{ all -> 0x0053 }
        L_0x00b7:
            _thread = r0
            r12.m()
            Y1.b r0 = Y1.C0184c.f1966a
            if (r0 == 0) goto L_0x00c3
            r0.unregisterTimeLoopThread()
        L_0x00c3:
            boolean r0 = r12.k()
            if (r0 != 0) goto L_0x00cc
            r12.e()
        L_0x00cc:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.I.run():void");
    }

    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final synchronized void shutdownForTests(long j2) {
        m mVar;
        try {
            long currentTimeMillis = System.currentTimeMillis() + j2;
            if (!o()) {
                debugStatus = 2;
            }
            while (debugStatus != 3 && _thread != null) {
                Thread thread = _thread;
                if (thread != null) {
                    C0182b bVar = C0184c.f1966a;
                    if (bVar != null) {
                        bVar.unpark(thread);
                        mVar = m.f942c;
                    } else {
                        mVar = null;
                    }
                    if (mVar == null) {
                        LockSupport.unpark(thread);
                    }
                }
                if (currentTimeMillis - System.currentTimeMillis() <= 0) {
                    break;
                }
                l.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                wait(j2);
            }
            debugStatus = 0;
        } finally {
            while (true) {
            }
        }
    }
}
