package a2;

import Q1.g;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class q {

    /* renamed from: e  reason: collision with root package name */
    public static final a f2138e = new a((g) null);

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2139f;

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f2140g;
    public static final z h = new z("REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;

    /* renamed from: a  reason: collision with root package name */
    public final int f2141a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2142b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2143c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReferenceArray f2144d;

    public static final class a {
        public a(g gVar) {
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f2145a;

        public b(int i2) {
            this.f2145a = i2;
        }
    }

    static {
        Class<q> cls = q.class;
        f2139f = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "_next");
        f2140g = AtomicLongFieldUpdater.newUpdater(cls, "_state");
    }

    public q(int i2, boolean z2) {
        this.f2141a = i2;
        this.f2142b = z2;
        int i3 = i2 - 1;
        this.f2143c = i3;
        this.f2144d = new AtomicReferenceArray(i2);
        if (i3 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        } else if ((i2 & i3) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable) {
        Runnable runnable2 = runnable;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2140g;
            long j2 = atomicLongFieldUpdater.get(this);
            a aVar = f2138e;
            if ((3458764513820540928L & j2) != 0) {
                aVar.getClass();
                if ((j2 & 2305843009213693952L) != 0) {
                    return 2;
                }
                return 1;
            }
            int i2 = (int) (1073741823 & j2);
            int i3 = (int) ((1152921503533105152L & j2) >> 30);
            int i4 = this.f2143c;
            if (((i3 + 2) & i4) == (i2 & i4)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f2144d;
            if (this.f2142b || atomicReferenceArray.get(i3 & i4) == null) {
                aVar.getClass();
                if (atomicLongFieldUpdater.compareAndSet(this, j2, (((long) ((i3 + 1) & 1073741823)) << 30) | (-1152921503533105153L & j2))) {
                    atomicReferenceArray.set(i3 & i4, runnable2);
                    q qVar = this;
                    while ((atomicLongFieldUpdater.get(qVar) & 1152921504606846976L) != 0) {
                        qVar = qVar.c();
                        AtomicReferenceArray atomicReferenceArray2 = qVar.f2144d;
                        int i5 = qVar.f2143c & i3;
                        Object obj = atomicReferenceArray2.get(i5);
                        if (!(obj instanceof b) || ((b) obj).f2145a != i3) {
                            qVar = null;
                            continue;
                        } else {
                            atomicReferenceArray2.set(i5, runnable2);
                            continue;
                        }
                        if (qVar == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i6 = this.f2141a;
                if (i6 < 1024 || ((i3 - i2) & 1073741823) > (i6 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        do {
            atomicLongFieldUpdater = f2140g;
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j2) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, 2305843009213693952L | j2));
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x006d A[LOOP:3: B:17:0x006d->B:20:0x0079, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final a2.q c() {
        /*
            r11 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f2140g
            long r2 = r0.get(r11)
            r4 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r6 = r2 & r4
            r8 = 0
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 == 0) goto L_0x0012
            r1 = r11
            goto L_0x001b
        L_0x0012:
            long r4 = r4 | r2
            r1 = r11
            boolean r2 = r0.compareAndSet(r1, r2, r4)
            if (r2 == 0) goto L_0x0000
            r2 = r4
        L_0x001b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f2139f
            java.lang.Object r5 = r4.get(r11)
            a2.q r5 = (a2.q) r5
            if (r5 == 0) goto L_0x0026
            return r5
        L_0x0026:
            a2.q r5 = new a2.q
            int r6 = r1.f2141a
            int r6 = r6 * 2
            boolean r7 = r1.f2142b
            r5.<init>(r6, r7)
            r6 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r6 = r6 & r2
            int r7 = (int) r6
            r8 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r8 = r8 & r2
            r6 = 30
            long r8 = r8 >> r6
            int r6 = (int) r8
        L_0x0040:
            int r8 = r1.f2143c
            r9 = r7 & r8
            r8 = r8 & r6
            if (r9 == r8) goto L_0x005f
            java.util.concurrent.atomic.AtomicReferenceArray r8 = r1.f2144d
            java.lang.Object r8 = r8.get(r9)
            if (r8 != 0) goto L_0x0054
            a2.q$b r8 = new a2.q$b
            r8.<init>(r7)
        L_0x0054:
            java.util.concurrent.atomic.AtomicReferenceArray r9 = r5.f2144d
            int r10 = r5.f2143c
            r10 = r10 & r7
            r9.set(r10, r8)
            int r7 = r7 + 1
            goto L_0x0040
        L_0x005f:
            a2.q$a r6 = f2138e
            r6.getClass()
            r6 = -1152921504606846977(0xefffffffffffffff, double:-3.1050361846014175E231)
            long r6 = r6 & r2
            r0.set(r5, r6)
        L_0x006d:
            r6 = 0
            boolean r6 = r4.compareAndSet(r11, r6, r5)
            if (r6 == 0) goto L_0x0075
            goto L_0x001b
        L_0x0075:
            java.lang.Object r6 = r4.get(r11)
            if (r6 == 0) goto L_0x006d
            goto L_0x001b
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.q.c():a2.q");
    }

    public final Object d() {
        q qVar = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2140g;
            long j2 = atomicLongFieldUpdater.get(qVar);
            if ((j2 & 1152921504606846976L) != 0) {
                return h;
            }
            int i2 = (int) (j2 & 1073741823);
            int i3 = qVar.f2143c;
            int i4 = ((int) ((1152921503533105152L & j2) >> 30)) & i3;
            int i5 = i3 & i2;
            if (i4 == i5) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = qVar.f2144d;
            Object obj = atomicReferenceArray.get(i5);
            boolean z2 = qVar.f2142b;
            if (obj == null) {
                if (z2) {
                    break;
                }
            } else if (obj instanceof b) {
                break;
            } else {
                f2138e.getClass();
                long j3 = (long) ((i2 + 1) & 1073741823);
                boolean z3 = z2;
                if (atomicLongFieldUpdater.compareAndSet(qVar, j2, (j2 & -1073741824) | j3)) {
                    atomicReferenceArray.set(i5, (Object) null);
                    return obj;
                }
                qVar = this;
                if (z3) {
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2140g;
                        long j4 = atomicLongFieldUpdater2.get(qVar);
                        int i6 = (int) (j4 & 1073741823);
                        if ((j4 & 1152921504606846976L) != 0) {
                            qVar = qVar.c();
                        } else {
                            q qVar2 = qVar;
                            qVar = qVar2;
                            if (atomicLongFieldUpdater2.compareAndSet(qVar2, j4, (j4 & -1073741824) | j3)) {
                                qVar.f2144d.set(qVar.f2143c & i6, (Object) null);
                                qVar = null;
                            } else {
                                continue;
                            }
                        }
                        if (qVar == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
