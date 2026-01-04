package c2;

import I.c;
import Q1.g;
import Q1.l;
import Q1.r;
import S1.d;
import Y1.C0182b;
import Y1.C0184c;
import Y1.H;
import a2.w;
import a2.z;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

public final class a implements Executor, Closeable {
    public static final AtomicLongFieldUpdater h;

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f4103i;

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4104j;

    /* renamed from: k  reason: collision with root package name */
    public static final z f4105k = new z("NOT_IN_STACK");
    private volatile int _isTerminated;

    /* renamed from: a  reason: collision with root package name */
    public final int f4106a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4107b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4108c;
    private volatile long controlState;

    /* renamed from: d  reason: collision with root package name */
    public final String f4109d;

    /* renamed from: e  reason: collision with root package name */
    public final d f4110e;

    /* renamed from: f  reason: collision with root package name */
    public final d f4111f;

    /* renamed from: g  reason: collision with root package name */
    public final w f4112g;
    private volatile long parkedWorkersStack;

    /* renamed from: c2.a$a  reason: collision with other inner class name */
    public static final class C0012a {
        public C0012a(g gVar) {
        }
    }

    public final class b extends Thread {

        /* renamed from: i  reason: collision with root package name */
        public static final AtomicIntegerFieldUpdater f4113i = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl");

        /* renamed from: a  reason: collision with root package name */
        public final n f4114a = new n();

        /* renamed from: b  reason: collision with root package name */
        public final r f4115b = new r();

        /* renamed from: c  reason: collision with root package name */
        public int f4116c = 4;

        /* renamed from: d  reason: collision with root package name */
        public long f4117d;

        /* renamed from: e  reason: collision with root package name */
        public long f4118e;

        /* renamed from: f  reason: collision with root package name */
        public int f4119f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f4120g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker = a.f4105k;
        private volatile int workerCtl;

        public b(int i2) {
            setDaemon(true);
            d.f1691a.getClass();
            this.f4119f = d.f1692b.b();
            setIndexInArray(i2);
        }

        public final h a(boolean z2) {
            h e2;
            h e3;
            a aVar;
            long j2;
            int i2 = this.f4116c;
            boolean z3 = true;
            h hVar = null;
            n nVar = this.f4114a;
            a aVar2 = a.this;
            if (i2 != 1) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = a.f4103i;
                do {
                    aVar = a.this;
                    j2 = atomicLongFieldUpdater.get(aVar);
                    if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                        nVar.getClass();
                        loop1:
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n.f4141b;
                            h hVar2 = (h) atomicReferenceFieldUpdater.get(nVar);
                            if (hVar2 != null && ((j) hVar2.f4130b).f4131a == 1) {
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(nVar, hVar2, (Object) null)) {
                                        hVar = hVar2;
                                        break loop1;
                                    } else if (atomicReferenceFieldUpdater.get(nVar) != hVar2) {
                                    }
                                }
                            }
                        }
                        int i3 = n.f4143d.get(nVar);
                        int i4 = n.f4142c.get(nVar);
                        while (true) {
                            if (i3 != i4 && n.f4144e.get(nVar) != 0) {
                                i4--;
                                h c3 = nVar.c(i4, true);
                                if (c3 != null) {
                                    hVar = c3;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (hVar != null) {
                            return hVar;
                        }
                        h hVar3 = (h) aVar2.f4111f.c();
                        if (hVar3 == null) {
                            return g(1);
                        }
                        return hVar3;
                    }
                } while (!a.f4103i.compareAndSet(aVar, j2, j2 - 4398046511104L));
                this.f4116c = 1;
            }
            if (z2) {
                if (d(aVar2.f4106a * 2) != 0) {
                    z3 = false;
                }
                if (z3 && (e3 = e()) != null) {
                    return e3;
                }
                nVar.getClass();
                h hVar4 = (h) n.f4141b.getAndSet(nVar, (Object) null);
                if (hVar4 == null) {
                    hVar4 = nVar.b();
                }
                if (hVar4 != null) {
                    return hVar4;
                }
                if (!z3 && (e2 = e()) != null) {
                    return e2;
                }
            } else {
                h e4 = e();
                if (e4 != null) {
                    return e4;
                }
            }
            return g(3);
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i2) {
            int i3 = this.f4119f;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >> 17);
            int i6 = i5 ^ (i5 << 5);
            this.f4119f = i6;
            int i7 = i2 - 1;
            if ((i7 & i2) == 0) {
                return i6 & i7;
            }
            return (i6 & Integer.MAX_VALUE) % i2;
        }

        public final h e() {
            int d3 = d(2);
            a aVar = a.this;
            if (d3 == 0) {
                h hVar = (h) aVar.f4110e.c();
                if (hVar != null) {
                    return hVar;
                }
                return (h) aVar.f4111f.c();
            }
            h hVar2 = (h) aVar.f4111f.c();
            if (hVar2 != null) {
                return hVar2;
            }
            return (h) aVar.f4110e.c();
        }

        public final boolean f(int i2) {
            int i3 = this.f4116c;
            boolean z2 = true;
            if (i3 != 1) {
                z2 = false;
            }
            if (z2) {
                a.f4103i.addAndGet(a.this, 4398046511104L);
            }
            if (i3 != i2) {
                this.f4116c = i2;
            }
            return z2;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a4, code lost:
            r7 = -2;
            r23 = r6;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final c2.h g(int r26) {
            /*
                r25 = this;
                r0 = r25
                r1 = r26
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = c2.a.f4103i
                c2.a r3 = c2.a.this
                long r4 = r2.get(r3)
                r6 = 2097151(0x1fffff, double:1.0361303E-317)
                long r4 = r4 & r6
                int r2 = (int) r4
                r4 = 2
                r5 = 0
                if (r2 >= r4) goto L_0x0016
                return r5
            L_0x0016:
                int r6 = r0.d(r2)
                r10 = 0
                r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L_0x0020:
                if (r10 >= r2) goto L_0x00f9
                r15 = 1
                int r6 = r6 + r15
                if (r6 <= r2) goto L_0x0027
                r6 = 1
            L_0x0027:
                a2.w r4 = r3.f4112g
                java.lang.Object r4 = r4.b(r6)
                c2.a$b r4 = (c2.a.b) r4
                if (r4 == 0) goto L_0x00ea
                if (r4 == r0) goto L_0x00ea
                r7 = 3
                c2.n r4 = r4.f4114a
                if (r1 != r7) goto L_0x0044
                c2.h r7 = r4.b()
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r18 = 0
                goto L_0x007a
            L_0x0044:
                r4.getClass()
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = c2.n.f4143d
                int r7 = r7.get(r4)
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = c2.n.f4142c
                int r8 = r8.get(r4)
                if (r1 != r15) goto L_0x005c
                r9 = 1
                goto L_0x005d
            L_0x005c:
                r9 = 0
            L_0x005d:
                if (r7 == r8) goto L_0x0077
                r18 = 0
                if (r9 == 0) goto L_0x006d
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = c2.n.f4144e
                int r13 = r13.get(r4)
                if (r13 != 0) goto L_0x006d
            L_0x006b:
                r7 = r5
                goto L_0x007a
            L_0x006d:
                int r13 = r7 + 1
                c2.h r7 = r4.c(r7, r9)
                if (r7 != 0) goto L_0x007a
                r7 = r13
                goto L_0x005d
            L_0x0077:
                r18 = 0
                goto L_0x006b
            L_0x007a:
                Q1.r r13 = r0.f4115b
                if (r7 == 0) goto L_0x0087
                r13.f1509a = r7
                r23 = r6
                r7 = -1
                r20 = -1
                goto L_0x00cc
            L_0x0087:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = c2.n.f4141b
                java.lang.Object r14 = r7.get(r4)
                c2.h r14 = (c2.h) r14
                if (r14 != 0) goto L_0x0094
                r20 = -1
                goto L_0x00a4
            L_0x0094:
                r20 = -1
                c2.i r8 = r14.f4130b
                c2.j r8 = (c2.j) r8
                int r8 = r8.f4131a
                if (r8 != r15) goto L_0x00a0
                r8 = 1
                goto L_0x00a1
            L_0x00a0:
                r8 = 2
            L_0x00a1:
                r8 = r8 & r1
                if (r8 != 0) goto L_0x00a9
            L_0x00a4:
                r7 = -2
                r23 = r6
                goto L_0x00cc
            L_0x00a9:
                c2.e r8 = c2.l.f4138f
                r8.getClass()
                long r8 = java.lang.System.nanoTime()
                r23 = r6
                long r5 = r14.f4129a
                long r8 = r8 - r5
                long r5 = c2.l.f4134b
                int r24 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r24 >= 0) goto L_0x00c1
                long r5 = r5 - r8
                r7 = r5
                r5 = 0
                goto L_0x00cc
            L_0x00c1:
                r5 = 0
                boolean r6 = r7.compareAndSet(r4, r14, r5)
                if (r6 == 0) goto L_0x00e0
                r13.f1509a = r14
                r7 = r20
            L_0x00cc:
                int r4 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
                if (r4 != 0) goto L_0x00d7
                java.lang.Object r1 = r13.f1509a
                c2.h r1 = (c2.h) r1
                r13.f1509a = r5
                return r1
            L_0x00d7:
                int r4 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
                if (r4 <= 0) goto L_0x00f1
                long r11 = java.lang.Math.min(r11, r7)
                goto L_0x00f1
            L_0x00e0:
                java.lang.Object r5 = r7.get(r4)
                if (r5 == r14) goto L_0x00c1
                r6 = r23
                r5 = 0
                goto L_0x0087
            L_0x00ea:
                r23 = r6
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L_0x00f1:
                int r10 = r10 + 1
                r6 = r23
                r4 = 2
                r5 = 0
                goto L_0x0020
            L_0x00f9:
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r18 = 0
                int r1 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
                if (r1 == 0) goto L_0x0105
                goto L_0x0107
            L_0x0105:
                r11 = r18
            L_0x0107:
                r0.f4118e = r11
                r22 = 0
                return r22
            */
            throw new UnsupportedOperationException("Method not decompiled: c2.a.b.g(int):c2.h");
        }

        public void run() {
            boolean z2;
            long j2;
            boolean z3;
            AtomicLongFieldUpdater atomicLongFieldUpdater;
            long j3;
            int i2;
            loop0:
            while (true) {
                boolean z4 = false;
                while (true) {
                    a aVar = a.this;
                    aVar.getClass();
                    if (a.f4104j.get(aVar) == 0 && this.f4116c != 5) {
                        h a3 = a(this.f4120g);
                        if (a3 == null) {
                            this.f4120g = false;
                            if (this.f4118e != 0) {
                                if (z4) {
                                    f(3);
                                    Thread.interrupted();
                                    LockSupport.parkNanos(this.f4118e);
                                    this.f4118e = 0;
                                    break;
                                }
                                z4 = true;
                            } else {
                                Object obj = this.nextParkedWorker;
                                z zVar = a.f4105k;
                                if (obj != zVar) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                long j4 = 2097151;
                                if (z2) {
                                    f4113i.set(this, -1);
                                    while (this.nextParkedWorker != a.f4105k) {
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4113i;
                                        if (atomicIntegerFieldUpdater.get(this) != -1) {
                                            break;
                                        }
                                        a aVar2 = a.this;
                                        aVar2.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = a.f4104j;
                                        if (atomicIntegerFieldUpdater2.get(aVar2) != 0 || this.f4116c == 5) {
                                            break;
                                        }
                                        f(3);
                                        Thread.interrupted();
                                        if (this.f4117d == 0) {
                                            j2 = j4;
                                            this.f4117d = System.nanoTime() + a.this.f4108c;
                                        } else {
                                            j2 = j4;
                                        }
                                        LockSupport.parkNanos(a.this.f4108c);
                                        if (System.nanoTime() - this.f4117d >= 0) {
                                            this.f4117d = 0;
                                            a aVar3 = a.this;
                                            synchronized (aVar3.f4112g) {
                                                try {
                                                    if (atomicIntegerFieldUpdater2.get(aVar3) != 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    if (!z3) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = a.f4103i;
                                                        if (((int) (atomicLongFieldUpdater2.get(aVar3) & j2)) > aVar3.f4106a) {
                                                            if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                int i3 = this.indexInArray;
                                                                setIndexInArray(0);
                                                                aVar3.parkedWorkersStackTopUpdate(this, i3, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(aVar3) & j2);
                                                                if (andDecrement != i3) {
                                                                    Object b3 = aVar3.f4112g.b(andDecrement);
                                                                    l.checkNotNull(b3);
                                                                    b bVar = (b) b3;
                                                                    aVar3.f4112g.setSynchronized(i3, bVar);
                                                                    bVar.setIndexInArray(i3);
                                                                    aVar3.parkedWorkersStackTopUpdate(bVar, andDecrement, i3);
                                                                }
                                                                aVar3.f4112g.setSynchronized(andDecrement, (Object) null);
                                                                this.f4116c = 5;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        }
                                        j4 = j2;
                                    }
                                } else {
                                    a aVar4 = a.this;
                                    aVar4.getClass();
                                    if (this.nextParkedWorker == zVar) {
                                        do {
                                            atomicLongFieldUpdater = a.h;
                                            j3 = atomicLongFieldUpdater.get(aVar4);
                                            i2 = this.indexInArray;
                                            setNextParkedWorker(aVar4.f4112g.b((int) (j3 & 2097151)));
                                        } while (!atomicLongFieldUpdater.compareAndSet(aVar4, j3, ((j3 + 2097152) & -2097152) | ((long) i2)));
                                    }
                                }
                            }
                        } else {
                            this.f4118e = 0;
                            int i4 = ((j) a3.f4130b).f4131a;
                            this.f4117d = 0;
                            if (this.f4116c == 3) {
                                this.f4116c = 2;
                            }
                            a aVar5 = a.this;
                            if (i4 != 0 && f(2)) {
                                aVar5.signalCpuWork();
                            }
                            aVar5.runSafely(a3);
                            if (i4 != 0) {
                                a.f4103i.addAndGet(aVar5, -2097152);
                                if (this.f4116c != 5) {
                                    this.f4116c = 4;
                                }
                            }
                        }
                    }
                }
            }
            f(5);
        }

        public final void setIndexInArray(int i2) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f4109d);
            sb.append("-worker-");
            if (i2 == 0) {
                str = "TERMINATED";
            } else {
                str = String.valueOf(i2);
            }
            sb.append(str);
            setName(sb.toString());
            this.indexInArray = i2;
        }

        public final void setNextParkedWorker(Object obj) {
            this.nextParkedWorker = obj;
        }
    }

    static {
        new C0012a((g) null);
        Class<a> cls = a.class;
        h = AtomicLongFieldUpdater.newUpdater(cls, "parkedWorkersStack");
        f4103i = AtomicLongFieldUpdater.newUpdater(cls, "controlState");
        f4104j = AtomicIntegerFieldUpdater.newUpdater(cls, "_isTerminated");
    }

    public a(int i2, int i3, long j2, String str) {
        this.f4106a = i2;
        this.f4107b = i3;
        this.f4108c = j2;
        this.f4109d = str;
        if (i2 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i2 + " should be at least 1").toString());
        } else if (i3 < i2) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should be greater than or equals to core pool size " + i2).toString());
        } else if (i3 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should not exceed maximal supported number of threads 2097150").toString());
        } else if (j2 > 0) {
            this.f4110e = new d();
            this.f4111f = new d();
            this.f4112g = new w((i2 + 1) * 2);
            this.controlState = ((long) i2) << 42;
            this._isTerminated = 0;
        } else {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
    }

    public static /* synthetic */ void dispatch$default(a aVar, Runnable runnable, i iVar, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            iVar = l.f4139g;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        aVar.dispatch(runnable, iVar, z2);
    }

    public final int a() {
        boolean z2;
        synchronized (this.f4112g) {
            try {
                if (f4104j.get(this) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f4103i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.f4106a) {
                    return 0;
                }
                if (i2 >= this.f4107b) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.f4112g.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(i4);
                this.f4112g.setSynchronized(i4, bVar);
                if (i4 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    int i5 = i3 + 1;
                    bVar.start();
                    return i5;
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.f4106a;
        if (i2 < i3) {
            int a3 = a();
            if (a3 == 1 && i3 > 1) {
                a();
            }
            if (a3 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        z zVar;
        int i2;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = h;
            long j2 = atomicLongFieldUpdater.get(this);
            b bVar = (b) this.f4112g.b((int) (2097151 & j2));
            if (bVar == null) {
                bVar = null;
            } else {
                long j3 = (2097152 + j2) & -2097152;
                Object c3 = bVar.c();
                while (true) {
                    zVar = f4105k;
                    if (c3 == zVar) {
                        i2 = -1;
                        break;
                    } else if (c3 == null) {
                        i2 = 0;
                        break;
                    } else {
                        b bVar2 = (b) c3;
                        i2 = bVar2.b();
                        if (i2 != 0) {
                            break;
                        }
                        c3 = bVar2.c();
                    }
                }
                if (i2 >= 0) {
                    if (atomicLongFieldUpdater.compareAndSet(this, j2, j3 | ((long) i2))) {
                        bVar.setNextParkedWorker(zVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (bVar == null) {
                return false;
            }
            if (b.f4113i.compareAndSet(bVar, -1, 0)) {
                LockSupport.unpark(bVar);
                return true;
            }
        }
    }

    public void close() {
        shutdown(10000);
    }

    public final void dispatch(Runnable runnable, i iVar, boolean z2) {
        h hVar;
        boolean z3;
        long j2;
        b bVar;
        boolean z4;
        int i2;
        C0182b bVar2 = C0184c.f1966a;
        if (bVar2 != null) {
            bVar2.trackTask();
        }
        l.f4138f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof h) {
            hVar = (h) runnable;
            hVar.f4129a = nanoTime;
            hVar.f4130b = iVar;
        } else {
            hVar = new k(runnable, nanoTime, iVar);
        }
        boolean z5 = false;
        if (((j) hVar.f4130b).f4131a == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            j2 = f4103i.addAndGet(this, 2097152);
        } else {
            j2 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof b) {
            bVar = (b) currentThread;
        } else {
            bVar = null;
        }
        if (bVar == null || !l.a(a.this, this)) {
            bVar = null;
        }
        if (!(bVar == null || (i2 = bVar.f4116c) == 5 || (((j) hVar.f4130b).f4131a == 0 && i2 == 2))) {
            bVar.f4120g = true;
            n nVar = bVar.f4114a;
            if (z2) {
                hVar = nVar.a(hVar);
            } else {
                nVar.getClass();
                h hVar2 = (h) n.f4141b.getAndSet(nVar, hVar);
                if (hVar2 == null) {
                    hVar = null;
                } else {
                    hVar = nVar.a(hVar2);
                }
            }
        }
        if (hVar != null) {
            if (((j) hVar.f4130b).f4131a == 1) {
                z4 = this.f4111f.a(hVar);
            } else {
                z4 = this.f4110e.a(hVar);
            }
            if (!z4) {
                throw new RejectedExecutionException(c.m(new StringBuilder(), this.f4109d, " was terminated"));
            }
        }
        if (z2 && bVar != null) {
            z5 = true;
        }
        if (z3) {
            if (!z5 && !c() && !b(j2)) {
                c();
            }
        } else if (!z5) {
            signalCpuWork();
        }
    }

    public void execute(Runnable runnable) {
        dispatch$default(this, runnable, (i) null, false, 6, (Object) null);
    }

    public final void parkedWorkersStackTopUpdate(b bVar, int i2, int i3) {
        while (true) {
            long j2 = h.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & -2097152;
            if (i4 == i2) {
                if (i3 == 0) {
                    Object c3 = bVar.c();
                    while (true) {
                        if (c3 == f4105k) {
                            i4 = -1;
                            break;
                        } else if (c3 == null) {
                            i4 = 0;
                            break;
                        } else {
                            b bVar2 = (b) c3;
                            i4 = bVar2.b();
                            if (i4 != 0) {
                                break;
                            }
                            c3 = bVar2.c();
                        }
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                if (h.compareAndSet(this, j2, j3 | ((long) i4))) {
                    return;
                }
            }
        }
    }

    public final void runSafely(h hVar) {
        try {
            hVar.run();
            C0182b bVar = C0184c.f1966a;
            if (bVar != null) {
                bVar.unTrackTask();
            }
        } catch (Throwable th) {
            C0182b bVar2 = C0184c.f1966a;
            if (bVar2 != null) {
                bVar2.unTrackTask();
            }
            throw th;
        }
    }

    public final void shutdown(long j2) {
        b bVar;
        int i2;
        h hVar;
        if (f4104j.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            b bVar2 = null;
            if (currentThread instanceof b) {
                bVar = (b) currentThread;
            } else {
                bVar = null;
            }
            if (bVar != null && l.a(a.this, this)) {
                bVar2 = bVar;
            }
            synchronized (this.f4112g) {
                i2 = (int) (f4103i.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object b3 = this.f4112g.b(i3);
                    l.checkNotNull(b3);
                    b bVar3 = (b) b3;
                    if (bVar3 != bVar2) {
                        while (bVar3.isAlive()) {
                            LockSupport.unpark(bVar3);
                            bVar3.join(j2);
                        }
                        bVar3.f4114a.offloadAllWorkTo(this.f4111f);
                    }
                    if (i3 == i2) {
                        break;
                    }
                    i3++;
                }
            }
            this.f4111f.close();
            this.f4110e.close();
            while (true) {
                if (bVar2 != null) {
                    hVar = bVar2.a(true);
                    if (hVar != null) {
                        continue;
                        runSafely(hVar);
                    }
                }
                hVar = (h) this.f4110e.c();
                if (hVar == null && (hVar = (h) this.f4111f.c()) == null) {
                    break;
                }
                runSafely(hVar);
            }
            if (bVar2 != null) {
                bVar2.f(5);
            }
            h.set(this, 0);
            f4103i.set(this, 0);
        }
    }

    public final void signalCpuWork() {
        if (!c() && !b(f4103i.get(this))) {
            c();
        }
    }

    public final String toString() {
        int i2;
        ArrayList arrayList = new ArrayList();
        w wVar = this.f4112g;
        int a3 = wVar.a();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < a3; i8++) {
            b bVar = (b) wVar.b(i8);
            if (bVar != null) {
                n nVar = bVar.f4114a;
                nVar.getClass();
                if (n.f4141b.get(nVar) != null) {
                    i2 = (n.f4142c.get(nVar) - n.f4143d.get(nVar)) + 1;
                } else {
                    i2 = n.f4142c.get(nVar) - n.f4143d.get(nVar);
                }
                int a4 = A.g.a(bVar.f4116c);
                if (a4 == 0) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (a4 == 1) {
                    i4++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i2);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (a4 == 2) {
                    i5++;
                } else if (a4 == 3) {
                    i6++;
                    if (i2 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i2);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (a4 == 4) {
                    i7++;
                }
            }
        }
        long j2 = f4103i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f4109d);
        sb4.append('@');
        sb4.append(H.t(this));
        sb4.append("[Pool Size {core = ");
        int i9 = this.f4106a;
        sb4.append(i9);
        sb4.append(", max = ");
        sb4.append(this.f4107b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i3);
        sb4.append(", blocking = ");
        sb4.append(i4);
        sb4.append(", parked = ");
        sb4.append(i5);
        sb4.append(", dormant = ");
        sb4.append(i6);
        sb4.append(", terminated = ");
        sb4.append(i7);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f4110e.b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f4111f.b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i9 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i2, int i3, long j2, String str, int i4, g gVar) {
        this(i2, i3, (i4 & 4) != 0 ? l.f4137e : j2, (i4 & 8) != 0 ? l.f4133a : str);
    }
}
