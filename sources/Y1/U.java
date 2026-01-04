package Y1;

import F1.m;
import G1.f;
import I1.k;
import Q1.l;
import a2.D;
import a2.E;
import a2.q;
import a2.z;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

public abstract class U extends V implements K {

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1953f;

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1954g;
    public static final AtomicIntegerFieldUpdater h;
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    public final class a extends b {

        /* renamed from: c  reason: collision with root package name */
        public final C0192i f1955c;

        public a(long j2, C0192i iVar) {
            super(j2);
            this.f1955c = iVar;
        }

        public void run() {
            this.f1955c.resumeUndispatched(U.this, m.f942c);
        }

        public final String toString() {
            return super.toString() + this.f1955c;
        }
    }

    public static abstract class b implements Runnable, Comparable, P, E {
        private volatile Object _heap;

        /* renamed from: a  reason: collision with root package name */
        public long f1957a;

        /* renamed from: b  reason: collision with root package name */
        public int f1958b = -1;

        public b(long j2) {
            this.f1957a = j2;
        }

        public final D a() {
            Object obj = this._heap;
            if (obj instanceof D) {
                return (D) obj;
            }
            return null;
        }

        public final int b(long j2, c cVar, U u2) {
            b bVar;
            boolean z2;
            synchronized (this) {
                if (this._heap == W.f1960a) {
                    return 2;
                }
                synchronized (cVar) {
                    try {
                        E[] eArr = cVar.f2106a;
                        if (eArr != null) {
                            bVar = eArr[0];
                        } else {
                            bVar = null;
                        }
                        b bVar2 = bVar;
                        if (U.h.get(u2) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            return 1;
                        }
                        if (bVar2 == null) {
                            cVar.f1959c = j2;
                        } else {
                            long j3 = bVar2.f1957a;
                            if (j3 - j2 < 0) {
                                j2 = j3;
                            }
                            if (j2 - cVar.f1959c > 0) {
                                cVar.f1959c = j2;
                            }
                        }
                        long j4 = this.f1957a;
                        long j5 = cVar.f1959c;
                        if (j4 - j5 < 0) {
                            this.f1957a = j5;
                        }
                        cVar.addImpl(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final int compareTo(Object obj) {
            int i2 = ((this.f1957a - ((b) obj).f1957a) > 0 ? 1 : ((this.f1957a - ((b) obj).f1957a) == 0 ? 0 : -1));
            if (i2 > 0) {
                return 1;
            }
            if (i2 < 0) {
                return -1;
            }
            return 0;
        }

        public final void dispose() {
            c cVar;
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    z zVar = W.f1960a;
                    if (obj != zVar) {
                        if (obj instanceof c) {
                            cVar = (c) obj;
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                            cVar.b(this);
                        }
                        this._heap = zVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void setHeap(D d3) {
            if (this._heap != W.f1960a) {
                this._heap = d3;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.");
        }

        public void setIndex(int i2) {
            this.f1958b = i2;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f1957a + ']';
        }
    }

    public static final class c extends D {

        /* renamed from: c  reason: collision with root package name */
        public long f1959c;

        public c(long j2) {
            this.f1959c = j2;
        }
    }

    static {
        Class<U> cls = U.class;
        Class<Object> cls2 = Object.class;
        f1953f = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_queue");
        f1954g = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_delayed");
        h = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleted");
    }

    public final void dispatch(k kVar, Runnable runnable) {
        enqueue(runnable);
    }

    public void enqueue(Runnable runnable) {
        m mVar;
        if (j(runnable)) {
            Thread e2 = e();
            if (Thread.currentThread() != e2) {
                C0182b bVar = C0184c.f1966a;
                if (bVar != null) {
                    bVar.unpark(e2);
                    mVar = m.f942c;
                } else {
                    mVar = null;
                }
                if (mVar == null) {
                    LockSupport.unpark(e2);
                    return;
                }
                return;
            }
            return;
        }
        I.f1941i.enqueue(runnable);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0071, code lost:
        return true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043 A[LOOP:2: B:18:0x0043->B:21:0x004e, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean j(java.lang.Runnable r7) {
        /*
            r6 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1953f
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = h
            int r2 = r2.get(r6)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0012
            r2 = 1
            goto L_0x0013
        L_0x0012:
            r2 = 0
        L_0x0013:
            if (r2 == 0) goto L_0x0016
            goto L_0x0055
        L_0x0016:
            if (r1 != 0) goto L_0x0027
        L_0x0018:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L_0x0020
            goto L_0x0071
        L_0x0020:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L_0x0018
            goto L_0x0000
        L_0x0027:
            boolean r2 = r1 instanceof a2.q
            if (r2 == 0) goto L_0x0051
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }"
            Q1.l.checkNotNull(r1, r2)
            r2 = r1
            a2.q r2 = (a2.q) r2
            int r5 = r2.a(r7)
            if (r5 == 0) goto L_0x0071
            if (r5 == r4) goto L_0x003f
            r0 = 2
            if (r5 == r0) goto L_0x0055
            goto L_0x0000
        L_0x003f:
            a2.q r2 = r2.c()
        L_0x0043:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L_0x004a
            goto L_0x0000
        L_0x004a:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L_0x0043
            goto L_0x0000
        L_0x0051:
            a2.z r2 = Y1.W.f1961b
            if (r1 != r2) goto L_0x0056
        L_0x0055:
            return r3
        L_0x0056:
            a2.q r2 = new a2.q
            r3 = 8
            r2.<init>(r3, r4)
            java.lang.String r3 = "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }"
            Q1.l.checkNotNull(r1, r3)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r7)
        L_0x006b:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L_0x0072
        L_0x0071:
            return r4
        L_0x0072:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L_0x006b
            goto L_0x0000
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.U.j(java.lang.Runnable):boolean");
    }

    public final boolean k() {
        boolean z2;
        c cVar;
        f fVar = this.f1952e;
        if (fVar != null) {
            z2 = fVar.isEmpty();
        } else {
            z2 = true;
        }
        if (!z2 || ((cVar = (c) f1954g.get(this)) != null && D.f2105b.get(cVar) != 0)) {
            return false;
        }
        Object obj = f1953f.get(this);
        if (obj != null) {
            if (obj instanceof q) {
                long j2 = q.f2140g.get((q) obj);
                if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                    return true;
                }
                return false;
            } else if (obj == W.f1961b) {
                return true;
            }
        }
        return true;
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00e6, code lost:
        if (r4 == false) goto L_0x0115;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0081 A[LOOP:2: B:42:0x0081->B:45:0x008c, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x00a2 A[EDGE_INSN: B:90:0x00a2->B:51:0x00a2 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long l() {
        /*
            r11 = this;
            boolean r0 = r11.d()
            r1 = 0
            if (r0 == 0) goto L_0x000a
            goto L_0x0115
        L_0x000a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1954g
            java.lang.Object r0 = r0.get(r11)
            Y1.U$c r0 = (Y1.U.c) r0
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L_0x005c
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = a2.D.f2105b
            int r5 = r5.get(r0)
            if (r5 != 0) goto L_0x001f
            goto L_0x005c
        L_0x001f:
            Y1.b r5 = Y1.C0184c.f1966a
            if (r5 == 0) goto L_0x0028
            long r5 = r5.a()
            goto L_0x002c
        L_0x0028:
            long r5 = java.lang.System.nanoTime()
        L_0x002c:
            monitor-enter(r0)
            a2.E[] r7 = r0.f2106a     // Catch:{ all -> 0x0049 }
            if (r7 == 0) goto L_0x0034
            r7 = r7[r4]     // Catch:{ all -> 0x0049 }
            goto L_0x0035
        L_0x0034:
            r7 = r3
        L_0x0035:
            if (r7 != 0) goto L_0x003a
            monitor-exit(r0)
            r7 = r3
            goto L_0x0055
        L_0x003a:
            Y1.U$b r7 = (Y1.U.b) r7     // Catch:{ all -> 0x0049 }
            long r8 = r7.f1957a     // Catch:{ all -> 0x0049 }
            long r8 = r5 - r8
            int r10 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r10 < 0) goto L_0x004b
            boolean r7 = r11.j(r7)     // Catch:{ all -> 0x0049 }
            goto L_0x004c
        L_0x0049:
            r1 = move-exception
            goto L_0x005a
        L_0x004b:
            r7 = 0
        L_0x004c:
            if (r7 == 0) goto L_0x0053
            a2.E r7 = r0.c(r4)     // Catch:{ all -> 0x0049 }
            goto L_0x0054
        L_0x0053:
            r7 = r3
        L_0x0054:
            monitor-exit(r0)
        L_0x0055:
            Y1.U$b r7 = (Y1.U.b) r7
            if (r7 != 0) goto L_0x002c
            goto L_0x005c
        L_0x005a:
            monitor-exit(r0)
            throw r1
        L_0x005c:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1953f
            java.lang.Object r5 = r0.get(r11)
            if (r5 != 0) goto L_0x0065
            goto L_0x00a2
        L_0x0065:
            boolean r6 = r5 instanceof a2.q
            if (r6 == 0) goto L_0x008f
            java.lang.String r6 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }"
            Q1.l.checkNotNull(r5, r6)
            r6 = r5
            a2.q r6 = (a2.q) r6
            java.lang.Object r7 = r6.d()
            a2.z r8 = a2.q.h
            if (r7 == r8) goto L_0x007d
            r3 = r7
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            goto L_0x00a2
        L_0x007d:
            a2.q r6 = r6.c()
        L_0x0081:
            boolean r7 = r0.compareAndSet(r11, r5, r6)
            if (r7 == 0) goto L_0x0088
            goto L_0x005c
        L_0x0088:
            java.lang.Object r7 = r0.get(r11)
            if (r7 == r5) goto L_0x0081
            goto L_0x005c
        L_0x008f:
            a2.z r6 = Y1.W.f1961b
            if (r5 != r6) goto L_0x0094
            goto L_0x00a2
        L_0x0094:
            boolean r6 = r0.compareAndSet(r11, r5, r3)
            if (r6 == 0) goto L_0x0118
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }"
            Q1.l.checkNotNull(r5, r0)
            r3 = r5
            java.lang.Runnable r3 = (java.lang.Runnable) r3
        L_0x00a2:
            if (r3 == 0) goto L_0x00a8
            r3.run()
            return r1
        L_0x00a8:
            G1.f r0 = r11.f1952e
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 != 0) goto L_0x00b3
        L_0x00b1:
            r7 = r5
            goto L_0x00bb
        L_0x00b3:
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00ba
            goto L_0x00b1
        L_0x00ba:
            r7 = r1
        L_0x00bb:
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x00c0
            goto L_0x0115
        L_0x00c0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1953f
            java.lang.Object r0 = r0.get(r11)
            if (r0 == 0) goto L_0x00ee
            boolean r3 = r0 instanceof a2.q
            if (r3 == 0) goto L_0x00e9
            a2.q r0 = (a2.q) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = a2.q.f2140g
            long r7 = r3.get(r0)
            r9 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r9 = r9 & r7
            int r0 = (int) r9
            r9 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r7 = r7 & r9
            r3 = 30
            long r7 = r7 >> r3
            int r3 = (int) r7
            if (r0 != r3) goto L_0x00e6
            r4 = 1
        L_0x00e6:
            if (r4 != 0) goto L_0x00ee
            goto L_0x0115
        L_0x00e9:
            a2.z r3 = Y1.W.f1961b
            if (r0 != r3) goto L_0x0115
            goto L_0x0117
        L_0x00ee:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1954g
            java.lang.Object r0 = r0.get(r11)
            Y1.U$c r0 = (Y1.U.c) r0
            if (r0 == 0) goto L_0x0117
            a2.E r0 = r0.a()
            Y1.U$b r0 = (Y1.U.b) r0
            if (r0 != 0) goto L_0x0101
            goto L_0x0117
        L_0x0101:
            long r3 = r0.f1957a
            Y1.b r0 = Y1.C0184c.f1966a
            if (r0 == 0) goto L_0x010c
            long r5 = r0.a()
            goto L_0x0110
        L_0x010c:
            long r5 = java.lang.System.nanoTime()
        L_0x0110:
            long r3 = r3 - r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0116
        L_0x0115:
            return r1
        L_0x0116:
            return r3
        L_0x0117:
            return r5
        L_0x0118:
            java.lang.Object r6 = r0.get(r11)
            if (r6 == r5) goto L_0x0094
            goto L_0x005c
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.U.l():long");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0020 A[LOOP:0: B:10:0x0020->B:13:0x002b, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void schedule(long r6, Y1.U.b r8) {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = h
            int r0 = r0.get(r5)
            r1 = 1
            if (r0 == 0) goto L_0x000b
            r0 = 1
            goto L_0x000c
        L_0x000b:
            r0 = 0
        L_0x000c:
            r2 = 0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f1954g
            if (r0 == 0) goto L_0x0013
            r0 = 1
            goto L_0x003a
        L_0x0013:
            java.lang.Object r0 = r3.get(r5)
            Y1.U$c r0 = (Y1.U.c) r0
            if (r0 != 0) goto L_0x0036
            Y1.U$c r4 = new Y1.U$c
            r4.<init>(r6)
        L_0x0020:
            boolean r0 = r3.compareAndSet(r5, r2, r4)
            if (r0 == 0) goto L_0x0027
            goto L_0x002d
        L_0x0027:
            java.lang.Object r0 = r3.get(r5)
            if (r0 == 0) goto L_0x0020
        L_0x002d:
            java.lang.Object r0 = r3.get(r5)
            Q1.l.checkNotNull(r0)
            Y1.U$c r0 = (Y1.U.c) r0
        L_0x0036:
            int r0 = r8.b(r6, r0, r5)
        L_0x003a:
            if (r0 == 0) goto L_0x004e
            if (r0 == r1) goto L_0x004a
            r6 = 2
            if (r0 != r6) goto L_0x0042
            goto L_0x0078
        L_0x0042:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "unexpected result"
            r6.<init>(r7)
            throw r6
        L_0x004a:
            r5.i(r6, r8)
            return
        L_0x004e:
            java.lang.Object r6 = r3.get(r5)
            Y1.U$c r6 = (Y1.U.c) r6
            if (r6 == 0) goto L_0x005d
            a2.E r6 = r6.a()
            Y1.U$b r6 = (Y1.U.b) r6
            goto L_0x005e
        L_0x005d:
            r6 = r2
        L_0x005e:
            if (r6 != r8) goto L_0x0078
            java.lang.Thread r6 = r5.e()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            if (r7 == r6) goto L_0x0078
            Y1.b r7 = Y1.C0184c.f1966a
            if (r7 == 0) goto L_0x0073
            r7.unpark(r6)
            F1.m r2 = F1.m.f942c
        L_0x0073:
            if (r2 != 0) goto L_0x0078
            java.util.concurrent.locks.LockSupport.unpark(r6)
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.U.schedule(long, Y1.U$b):void");
    }

    public void scheduleResumeAfterDelay(long j2, C0192i iVar) {
        long j3;
        z zVar = W.f1960a;
        long j4 = 0;
        if (j2 > 0) {
            if (j2 >= 9223372036854L) {
                j4 = Long.MAX_VALUE;
            } else {
                j4 = 1000000 * j2;
            }
        }
        if (j4 < 4611686018427387903L) {
            C0182b bVar = C0184c.f1966a;
            if (bVar != null) {
                j3 = bVar.a();
            } else {
                j3 = System.nanoTime();
            }
            a aVar = new a(j4 + j3, iVar);
            schedule(j3, aVar);
            C0194k.disposeOnCancellation(iVar, aVar);
        }
    }

    public void shutdown() {
        long j2;
        E e2;
        x0.f2020a.resetEventLoop$kotlinx_coroutines_core();
        h.set(this, 1);
        loop0:
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1953f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof q)) {
                    if (obj != W.f1961b) {
                        q qVar = new q(8, true);
                        l.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                        qVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, qVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((q) obj).b();
                break;
            }
            z zVar = W.f1961b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, zVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                }
            }
            break loop0;
        }
        do {
        } while (l() <= 0);
        C0182b bVar = C0184c.f1966a;
        if (bVar != null) {
            j2 = bVar.a();
        } else {
            j2 = System.nanoTime();
        }
        while (true) {
            c cVar = (c) f1954g.get(this);
            if (cVar != null) {
                synchronized (cVar) {
                    if (D.f2105b.get(cVar) > 0) {
                        e2 = cVar.c(0);
                    } else {
                        e2 = null;
                    }
                }
                b bVar2 = (b) e2;
                if (bVar2 != null) {
                    i(j2, bVar2);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
