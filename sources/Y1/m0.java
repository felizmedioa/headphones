package Y1;

import F1.m;
import I1.e;
import I1.i;
import I1.j;
import I1.k;
import P1.p;
import Q1.g;
import Q1.l;
import a2.n;
import a2.u;
import a2.v;
import a2.z;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class m0 implements f0, C0199p, u0 {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1981a;

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1982b;
    private volatile Object _parentHandle;
    private volatile Object _state;

    public static final class a extends l0 {

        /* renamed from: e  reason: collision with root package name */
        public final m0 f1983e;

        /* renamed from: f  reason: collision with root package name */
        public final b f1984f;

        /* renamed from: g  reason: collision with root package name */
        public final C0198o f1985g;
        public final Object h;

        public a(m0 m0Var, b bVar, C0198o oVar, Object obj) {
            this.f1983e = m0Var;
            this.f1984f = bVar;
            this.f1985g = oVar;
            this.h = obj;
        }

        public final /* bridge */ /* synthetic */ Object g(Object obj) {
            invoke((Throwable) obj);
            return m.f942c;
        }

        public void invoke(Throwable th) {
            m0.access$continueCompleting(this.f1983e, this.f1984f, this.f1985g, this.h);
        }
    }

    public static final class b implements C0181a0 {

        /* renamed from: b  reason: collision with root package name */
        public static final AtomicIntegerFieldUpdater f1986b;

        /* renamed from: c  reason: collision with root package name */
        public static final AtomicReferenceFieldUpdater f1987c;

        /* renamed from: d  reason: collision with root package name */
        public static final AtomicReferenceFieldUpdater f1988d;
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;

        /* renamed from: a  reason: collision with root package name */
        public final r0 f1989a;

        static {
            Class<b> cls = b.class;
            f1986b = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleting");
            Class<Object> cls2 = Object.class;
            f1987c = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_rootCause");
            f1988d = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_exceptionsHolder");
        }

        public b(r0 r0Var, boolean z2, Throwable th) {
            this.f1989a = r0Var;
            this._isCompleting = z2 ? 1 : 0;
            this._rootCause = th;
        }

        public final boolean a() {
            if (b() == null) {
                return true;
            }
            return false;
        }

        public final void addExceptionLocked(Throwable th) {
            Throwable b3 = b();
            if (b3 == null) {
                setRootCause(th);
            } else if (th != b3) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1988d;
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    atomicReferenceFieldUpdater.set(this, th);
                } else if (obj instanceof Throwable) {
                    if (th != obj) {
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(obj);
                        arrayList.add(th);
                        atomicReferenceFieldUpdater.set(this, arrayList);
                    }
                } else if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th);
                } else {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
            }
        }

        public final Throwable b() {
            return (Throwable) f1987c.get(this);
        }

        public final boolean c() {
            if (b() != null) {
                return true;
            }
            return false;
        }

        public final ArrayList d(Throwable th) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1988d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else if (obj instanceof ArrayList) {
                arrayList = (ArrayList) obj;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            Throwable b3 = b();
            if (b3 != null) {
                arrayList.add(0, b3);
            }
            if (th != null && !th.equals(b3)) {
                arrayList.add(th);
            }
            atomicReferenceFieldUpdater.set(this, p0.f2003e);
            return arrayList;
        }

        public final r0 e() {
            return this.f1989a;
        }

        public final void setCompleting(boolean z2) {
            f1986b.set(this, z2 ? 1 : 0);
        }

        public final void setRootCause(Throwable th) {
            f1987c.set(this, th);
        }

        public final String toString() {
            boolean z2;
            StringBuilder sb = new StringBuilder("Finishing[cancelling=");
            sb.append(c());
            sb.append(", completing=");
            if (f1986b.get(this) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            sb.append(", rootCause=");
            sb.append(b());
            sb.append(", exceptions=");
            sb.append(f1988d.get(this));
            sb.append(", list=");
            sb.append(this.f1989a);
            sb.append(']');
            return sb.toString();
        }
    }

    public final class c extends l0 {
        public c(d2.a aVar) {
        }

        public final /* bridge */ /* synthetic */ Object g(Object obj) {
            invoke((Throwable) obj);
            return m.f942c;
        }

        public void invoke(Throwable th) {
            C0183b0 b0Var;
            Object v2 = m0.this.v();
            if (!(v2 instanceof r)) {
                z zVar = p0.f1999a;
                if (v2 instanceof C0183b0) {
                    b0Var = (C0183b0) v2;
                } else {
                    b0Var = null;
                }
                if (b0Var != null) {
                    C0181a0 a0Var = b0Var.f1965a;
                }
            }
            throw null;
        }
    }

    public final class d extends l0 {
        public d(m0 m0Var, d2.a aVar) {
        }

        public final /* bridge */ /* synthetic */ Object g(Object obj) {
            invoke((Throwable) obj);
            return m.f942c;
        }

        public void invoke(Throwable th) {
            throw null;
        }
    }

    static {
        Class<m0> cls = m0.class;
        Class<Object> cls2 = Object.class;
        f1981a = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state");
        f1982b = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle");
    }

    public m0(boolean z2) {
        S s2;
        if (z2) {
            s2 = p0.f2005g;
        } else {
            s2 = p0.f2004f;
        }
        this._state = s2;
    }

    public static String F(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.c()) {
                return "Cancelling";
            }
            if (b.f1986b.get(bVar) != 0) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof C0181a0) {
            if (((C0181a0) obj).a()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof r) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static final void access$continueCompleting(m0 m0Var, b bVar, C0198o oVar, Object obj) {
        m0Var.getClass();
        C0198o z2 = z(oVar);
        if (z2 != null) {
            do {
                if (e0.a(z2.f1993e, new a(m0Var, bVar, z2, obj), 1) == s0.f2015a) {
                    z2 = z(z2);
                } else {
                    return;
                }
            } while (z2 != null);
        }
        m0Var.j(m0Var.q(bVar, obj));
    }

    public static final void access$onAwaitInternalRegFunc(m0 m0Var, d2.a aVar, Object obj) {
        Object v2;
        C0183b0 b0Var;
        do {
            v2 = m0Var.v();
            if (!(v2 instanceof C0181a0)) {
                if (!(v2 instanceof r)) {
                    z zVar = p0.f1999a;
                    if (v2 instanceof C0183b0) {
                        b0Var = (C0183b0) v2;
                    } else {
                        b0Var = null;
                    }
                    if (b0Var != null) {
                        C0181a0 a0Var = b0Var.f1965a;
                    }
                }
                aVar.b();
                return;
            }
        } while (m0Var.E(v2) < 0);
        m0Var.x(false, true, new c(aVar));
        aVar.a();
    }

    public static final void access$registerSelectForOnJoin(m0 m0Var, d2.a aVar, Object obj) {
        Object v2;
        do {
            v2 = m0Var.v();
            if (!(v2 instanceof C0181a0)) {
                aVar.b();
                return;
            }
        } while (m0Var.E(v2) < 0);
        m0Var.x(false, true, new d(m0Var, aVar));
        aVar.a();
    }

    public static C0198o z(n nVar) {
        while (nVar.m()) {
            nVar = nVar.l();
        }
        while (true) {
            nVar = nVar.k();
            if (!nVar.m()) {
                if (nVar instanceof C0198o) {
                    return (C0198o) nVar;
                }
                if (nVar instanceof r0) {
                    return null;
                }
            }
        }
    }

    public final void A(r0 r0Var, Throwable th) {
        Object j2 = r0Var.j();
        l.checkNotNull(j2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0203u uVar = null;
        for (n nVar = (n) j2; !l.a(nVar, r0Var); nVar = nVar.k()) {
            if (nVar instanceof h0) {
                l0 l0Var = (l0) nVar;
                try {
                    l0Var.invoke(th);
                } catch (Throwable th2) {
                    if (uVar != null) {
                        F1.a.addSuppressed(uVar, th2);
                    } else {
                        uVar = new C0203u("Exception in completion handler " + l0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (uVar != null) {
            handleOnCompletionException$kotlinx_coroutines_core(uVar);
        }
        m(th);
    }

    public final void D(l0 l0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        r0 r0Var = new r0();
        l0Var.getClass();
        n.f2133b.lazySet(r0Var, l0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = n.f2132a;
        atomicReferenceFieldUpdater2.lazySet(r0Var, l0Var);
        loop0:
        while (true) {
            if (l0Var.j() != l0Var) {
                break;
            }
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(l0Var, l0Var, r0Var)) {
                    r0Var.i(l0Var);
                    break loop0;
                } else if (atomicReferenceFieldUpdater2.get(l0Var) != l0Var) {
                }
            }
        }
        n k2 = l0Var.k();
        do {
            atomicReferenceFieldUpdater = f1981a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, l0Var, k2) || atomicReferenceFieldUpdater.get(this) != l0Var) {
            }
            atomicReferenceFieldUpdater = f1981a;
            return;
        } while (atomicReferenceFieldUpdater.get(this) != l0Var);
    }

    public final int E(Object obj) {
        boolean z2 = obj instanceof S;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1981a;
        if (z2) {
            if (((S) obj).f1949a) {
                return 0;
            }
            S s2 = p0.f2005g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, s2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        } else if (!(obj instanceof Z)) {
            return 0;
        } else {
            r0 r0Var = ((Z) obj).f1963a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, r0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00af, code lost:
        if (r5 == null) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00b1, code lost:
        A(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00b6, code lost:
        if ((r8 instanceof Y1.C0198o) == false) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00b8, code lost:
        r0 = (Y1.C0198o) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00bc, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00bd, code lost:
        if (r0 != null) goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00bf, code lost:
        r8 = r8.e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00c3, code lost:
        if (r8 == null) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00c5, code lost:
        r2 = z(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x00ca, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x00cb, code lost:
        if (r2 == null) goto L_0x00e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x00da, code lost:
        if (Y1.e0.a(r2.f1993e, new Y1.m0.a(r7, r1, r2, r9), 1) == Y1.s0.f2015a) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x00de, code lost:
        return Y1.p0.f2000b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x00df, code lost:
        r2 = z(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x00e3, code lost:
        if (r2 != null) goto L_0x00cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x00e9, code lost:
        return q(r1, r9);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object G(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof Y1.C0181a0
            if (r0 != 0) goto L_0x0007
            a2.z r8 = Y1.p0.f1999a
            return r8
        L_0x0007:
            boolean r0 = r8 instanceof Y1.S
            if (r0 != 0) goto L_0x000f
            boolean r0 = r8 instanceof Y1.l0
            if (r0 == 0) goto L_0x0043
        L_0x000f:
            boolean r0 = r8 instanceof Y1.C0198o
            if (r0 != 0) goto L_0x0043
            boolean r0 = r9 instanceof Y1.r
            if (r0 != 0) goto L_0x0043
            r0 = r8
            Y1.a0 r0 = (Y1.C0181a0) r0
            a2.z r8 = Y1.p0.f1999a
            boolean r8 = r9 instanceof Y1.C0181a0
            if (r8 == 0) goto L_0x002a
            Y1.b0 r8 = new Y1.b0
            r1 = r9
            Y1.a0 r1 = (Y1.C0181a0) r1
            r8.<init>(r1)
            r1 = r8
            goto L_0x002b
        L_0x002a:
            r1 = r9
        L_0x002b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = f1981a
            boolean r2 = r8.compareAndSet(r7, r0, r1)
            if (r2 == 0) goto L_0x003a
            r7.B(r9)
            r7.o(r0, r9)
            return r9
        L_0x003a:
            java.lang.Object r8 = r8.get(r7)
            if (r8 == r0) goto L_0x002b
            a2.z r8 = Y1.p0.f2001c
            return r8
        L_0x0043:
            Y1.a0 r8 = (Y1.C0181a0) r8
            Y1.r0 r0 = r7.u(r8)
            if (r0 != 0) goto L_0x004e
            a2.z r8 = Y1.p0.f2001c
            return r8
        L_0x004e:
            boolean r1 = r8 instanceof Y1.m0.b
            r2 = 0
            if (r1 == 0) goto L_0x0057
            r1 = r8
            Y1.m0$b r1 = (Y1.m0.b) r1
            goto L_0x0058
        L_0x0057:
            r1 = r2
        L_0x0058:
            r3 = 0
            if (r1 != 0) goto L_0x0060
            Y1.m0$b r1 = new Y1.m0$b
            r1.<init>(r0, r3, r2)
        L_0x0060:
            Q1.r r4 = new Q1.r
            r4.<init>()
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = Y1.m0.b.f1986b     // Catch:{ all -> 0x008e }
            int r5 = r5.get(r1)     // Catch:{ all -> 0x008e }
            r6 = 1
            if (r5 == 0) goto L_0x0070
            r3 = 1
        L_0x0070:
            if (r3 == 0) goto L_0x0076
            a2.z r8 = Y1.p0.f1999a     // Catch:{ all -> 0x008e }
            monitor-exit(r1)
            return r8
        L_0x0076:
            r1.setCompleting(r6)     // Catch:{ all -> 0x008e }
            if (r1 == r8) goto L_0x0090
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f1981a     // Catch:{ all -> 0x008e }
        L_0x007d:
            boolean r5 = r3.compareAndSet(r7, r8, r1)     // Catch:{ all -> 0x008e }
            if (r5 == 0) goto L_0x0084
            goto L_0x0090
        L_0x0084:
            java.lang.Object r5 = r3.get(r7)     // Catch:{ all -> 0x008e }
            if (r5 == r8) goto L_0x007d
            a2.z r8 = Y1.p0.f2001c     // Catch:{ all -> 0x008e }
            monitor-exit(r1)
            return r8
        L_0x008e:
            r8 = move-exception
            goto L_0x00ea
        L_0x0090:
            boolean r3 = r1.c()     // Catch:{ all -> 0x008e }
            boolean r5 = r9 instanceof Y1.r     // Catch:{ all -> 0x008e }
            if (r5 == 0) goto L_0x009c
            r5 = r9
            Y1.r r5 = (Y1.r) r5     // Catch:{ all -> 0x008e }
            goto L_0x009d
        L_0x009c:
            r5 = r2
        L_0x009d:
            if (r5 == 0) goto L_0x00a4
            java.lang.Throwable r5 = r5.f2012a     // Catch:{ all -> 0x008e }
            r1.addExceptionLocked(r5)     // Catch:{ all -> 0x008e }
        L_0x00a4:
            java.lang.Throwable r5 = r1.b()     // Catch:{ all -> 0x008e }
            if (r3 != 0) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r5 = r2
        L_0x00ac:
            r4.f1509a = r5     // Catch:{ all -> 0x008e }
            monitor-exit(r1)
            if (r5 == 0) goto L_0x00b4
            r7.A(r0, r5)
        L_0x00b4:
            boolean r0 = r8 instanceof Y1.C0198o
            if (r0 == 0) goto L_0x00bc
            r0 = r8
            Y1.o r0 = (Y1.C0198o) r0
            goto L_0x00bd
        L_0x00bc:
            r0 = r2
        L_0x00bd:
            if (r0 != 0) goto L_0x00ca
            Y1.r0 r8 = r8.e()
            if (r8 == 0) goto L_0x00cb
            Y1.o r2 = z(r8)
            goto L_0x00cb
        L_0x00ca:
            r2 = r0
        L_0x00cb:
            if (r2 == 0) goto L_0x00e5
        L_0x00cd:
            Y1.m0$a r8 = new Y1.m0$a
            r8.<init>(r7, r1, r2, r9)
            Y1.p r0 = r2.f1993e
            Y1.P r8 = Y1.e0.a(r0, r8, r6)
            Y1.s0 r0 = Y1.s0.f2015a
            if (r8 == r0) goto L_0x00df
            a2.z r8 = Y1.p0.f2000b
            return r8
        L_0x00df:
            Y1.o r2 = z(r2)
            if (r2 != 0) goto L_0x00cd
        L_0x00e5:
            java.lang.Object r8 = r7.q(r1, r9)
            return r8
        L_0x00ea:
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.m0.G(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public boolean a() {
        Object v2 = v();
        if (!(v2 instanceof C0181a0) || !((C0181a0) v2).a()) {
            return false;
        }
        return true;
    }

    public final i b(j jVar) {
        return H.p(this, jVar);
    }

    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    public void cancelInternal(Throwable th) {
        l(th);
    }

    public final k f(j jVar) {
        return H.D(this, jVar);
    }

    public final k g(k kVar) {
        return H.F(kVar, this);
    }

    public final j getKey() {
        return C0208z.f2024b;
    }

    public final Object h(Object obj, p pVar) {
        l.checkNotNullParameter(pVar, "operation");
        return pVar.f(obj, this);
    }

    public final boolean i(C0181a0 a0Var, r0 r0Var, l0 l0Var) {
        char c3;
        n0 n0Var = new n0(l0Var, this, a0Var);
        do {
            n l2 = r0Var.l();
            n.f2133b.lazySet(l0Var, l2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n.f2132a;
            atomicReferenceFieldUpdater.lazySet(l0Var, r0Var);
            n0Var.f2136c = r0Var;
            while (true) {
                if (!atomicReferenceFieldUpdater.compareAndSet(l2, r0Var, n0Var)) {
                    if (atomicReferenceFieldUpdater.get(l2) != r0Var) {
                        c3 = 0;
                        break;
                    }
                } else if (n0Var.a(l2) == null) {
                    c3 = 1;
                } else {
                    c3 = 2;
                }
            }
            if (c3 == 1) {
                return true;
            }
        } while (c3 != 2);
        return false;
    }

    public void k(Object obj) {
        j(obj);
    }

    public final boolean l(Object obj) {
        boolean z2;
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        z zVar = p0.f1999a;
        Throwable th = null;
        Throwable th2 = null;
        loop0:
        while (true) {
            Object v2 = v();
            if (!(v2 instanceof b)) {
                if (!(v2 instanceof C0181a0)) {
                    obj2 = p0.f2002d;
                    break;
                }
                if (th2 == null) {
                    th2 = p(obj);
                }
                C0181a0 a0Var = (C0181a0) v2;
                if (a0Var.a()) {
                    r0 u2 = u(a0Var);
                    if (u2 == null) {
                        continue;
                    } else {
                        b bVar = new b(u2, false, th2);
                        do {
                            atomicReferenceFieldUpdater = f1981a;
                            if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, bVar)) {
                                A(u2, th2);
                                obj2 = p0.f1999a;
                                break loop0;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == a0Var);
                    }
                } else {
                    Object G2 = G(v2, new r(th2, false, 2, (g) null));
                    if (G2 == p0.f1999a) {
                        throw new IllegalStateException(("Cannot happen in " + v2).toString());
                    } else if (G2 != p0.f2001c) {
                        obj2 = G2;
                        break;
                    }
                }
            } else {
                synchronized (v2) {
                    try {
                        b bVar2 = (b) v2;
                        bVar2.getClass();
                        if (b.f1988d.get(bVar2) == p0.f2003e) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            obj2 = p0.f2002d;
                        } else {
                            boolean c3 = ((b) v2).c();
                            if (obj != null || !c3) {
                                if (th2 == null) {
                                    th2 = p(obj);
                                }
                                ((b) v2).addExceptionLocked(th2);
                            }
                            Throwable b3 = ((b) v2).b();
                            if (!c3) {
                                th = b3;
                            }
                            if (th != null) {
                                A(((b) v2).f1989a, th);
                            }
                            obj2 = p0.f1999a;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        if (obj2 == p0.f1999a || obj2 == p0.f2000b) {
            return true;
        }
        if (obj2 == p0.f2002d) {
            return false;
        }
        j(obj2);
        return true;
    }

    public final boolean m(Throwable th) {
        if (y()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        C0197n nVar = (C0197n) f1982b.get(this);
        if (nVar == null || nVar == s0.f2015a) {
            return z2;
        }
        if (nVar.d(th) || z2) {
            return true;
        }
        return false;
    }

    public String n() {
        return "Job was cancelled";
    }

    public final void o(C0181a0 a0Var, Object obj) {
        r rVar;
        Throwable th;
        C0197n nVar = (C0197n) f1982b.get(this);
        if (nVar != null) {
            nVar.dispose();
            setParentHandle$kotlinx_coroutines_core(s0.f2015a);
        }
        C0203u uVar = null;
        if (obj instanceof r) {
            rVar = (r) obj;
        } else {
            rVar = null;
        }
        if (rVar != null) {
            th = rVar.f2012a;
        } else {
            th = null;
        }
        if (a0Var instanceof l0) {
            try {
                ((l0) a0Var).invoke(th);
            } catch (Throwable th2) {
                handleOnCompletionException$kotlinx_coroutines_core(new C0203u("Exception in completion handler " + a0Var + " for " + this, th2));
            }
        } else {
            r0 e2 = a0Var.e();
            if (e2 != null) {
                Object j2 = e2.j();
                l.checkNotNull(j2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                for (n nVar2 = (n) j2; !l.a(nVar2, e2); nVar2 = nVar2.k()) {
                    if (nVar2 instanceof l0) {
                        l0 l0Var = (l0) nVar2;
                        try {
                            l0Var.invoke(th);
                        } catch (Throwable th3) {
                            if (uVar != null) {
                                F1.a.addSuppressed(uVar, th3);
                            } else {
                                uVar = new C0203u("Exception in completion handler " + l0Var + " for " + this, th3);
                            }
                        }
                    }
                }
                if (uVar != null) {
                    handleOnCompletionException$kotlinx_coroutines_core(uVar);
                }
            }
        }
    }

    public final Throwable p(Object obj) {
        boolean z2;
        Throwable th;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = obj instanceof Throwable;
        }
        CancellationException cancellationException = null;
        if (z2) {
            Throwable th2 = (Throwable) obj;
            if (th2 == null) {
                return new g0(n(), (Throwable) null, this);
            }
            return th2;
        }
        l.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        m0 m0Var = (m0) ((u0) obj);
        Object v2 = m0Var.v();
        if (v2 instanceof b) {
            th = ((b) v2).b();
        } else if (v2 instanceof r) {
            th = ((r) v2).f2012a;
        } else if (!(v2 instanceof C0181a0)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + v2).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        }
        if (cancellationException == null) {
            return new g0("Parent job is ".concat(F(v2)), th, m0Var);
        }
        return cancellationException;
    }

    public final void parentCancelled(u0 u0Var) {
        l(u0Var);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0094 A[LOOP:1: B:40:0x0094->B:43:0x009f, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(Y1.m0.b r9, java.lang.Object r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof Y1.r
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r10
            Y1.r r0 = (Y1.r) r0
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x000f
            java.lang.Throwable r0 = r0.f2012a
            goto L_0x0010
        L_0x000f:
            r0 = r1
        L_0x0010:
            monitor-enter(r9)
            r9.c()     // Catch:{ all -> 0x00a5 }
            java.util.ArrayList r2 = r9.d(r0)     // Catch:{ all -> 0x00a5 }
            java.lang.Throwable r3 = r8.t(r9, r2)     // Catch:{ all -> 0x00a5 }
            r4 = 1
            if (r3 == 0) goto L_0x0055
            int r5 = r2.size()     // Catch:{ all -> 0x00a5 }
            if (r5 > r4) goto L_0x0026
            goto L_0x0055
        L_0x0026:
            int r5 = r2.size()     // Catch:{ all -> 0x00a5 }
            java.util.IdentityHashMap r6 = new java.util.IdentityHashMap     // Catch:{ all -> 0x00a5 }
            r6.<init>(r5)     // Catch:{ all -> 0x00a5 }
            java.util.Set r5 = java.util.Collections.newSetFromMap(r6)     // Catch:{ all -> 0x00a5 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x00a5 }
        L_0x0037:
            boolean r6 = r2.hasNext()     // Catch:{ all -> 0x00a5 }
            if (r6 == 0) goto L_0x0055
            java.lang.Object r6 = r2.next()     // Catch:{ all -> 0x00a5 }
            java.lang.Throwable r6 = (java.lang.Throwable) r6     // Catch:{ all -> 0x00a5 }
            if (r6 == r3) goto L_0x0037
            if (r6 == r3) goto L_0x0037
            boolean r7 = r6 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x00a5 }
            if (r7 != 0) goto L_0x0037
            boolean r7 = r5.add(r6)     // Catch:{ all -> 0x00a5 }
            if (r7 == 0) goto L_0x0037
            F1.a.addSuppressed(r3, r6)     // Catch:{ all -> 0x00a5 }
            goto L_0x0037
        L_0x0055:
            monitor-exit(r9)
            r2 = 0
            if (r3 != 0) goto L_0x005a
            goto L_0x0063
        L_0x005a:
            if (r3 != r0) goto L_0x005d
            goto L_0x0063
        L_0x005d:
            Y1.r r10 = new Y1.r
            r0 = 2
            r10.<init>(r3, r2, r0, r1)
        L_0x0063:
            if (r3 == 0) goto L_0x0081
            boolean r0 = r8.m(r3)
            if (r0 != 0) goto L_0x0071
            boolean r0 = r8.w(r3)
            if (r0 == 0) goto L_0x0081
        L_0x0071:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
            Q1.l.checkNotNull(r10, r0)
            r0 = r10
            Y1.r r0 = (Y1.r) r0
            r0.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Y1.r.f2011b
            r1.compareAndSet(r0, r2, r4)
        L_0x0081:
            r8.B(r10)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f1981a
            boolean r1 = r10 instanceof Y1.C0181a0
            if (r1 == 0) goto L_0x0093
            Y1.b0 r1 = new Y1.b0
            r2 = r10
            Y1.a0 r2 = (Y1.C0181a0) r2
            r1.<init>(r2)
            goto L_0x0094
        L_0x0093:
            r1 = r10
        L_0x0094:
            boolean r2 = r0.compareAndSet(r8, r9, r1)
            if (r2 == 0) goto L_0x009b
            goto L_0x00a1
        L_0x009b:
            java.lang.Object r2 = r0.get(r8)
            if (r2 == r9) goto L_0x0094
        L_0x00a1:
            r8.o(r9, r10)
            return r10
        L_0x00a5:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.m0.q(Y1.m0$b, java.lang.Object):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.util.concurrent.CancellationException} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.concurrent.CancellationException r() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.v()
            boolean r1 = r0 instanceof Y1.m0.b
            r2 = 0
            java.lang.String r3 = "Job is still new or active: "
            if (r1 == 0) goto L_0x004c
            Y1.m0$b r0 = (Y1.m0.b) r0
            java.lang.Throwable r0 = r0.b()
            if (r0 == 0) goto L_0x0036
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " is cancelling"
            java.lang.String r1 = r1.concat(r3)
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L_0x0028
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x0028:
            if (r2 != 0) goto L_0x0035
            Y1.g0 r2 = new Y1.g0
            if (r1 != 0) goto L_0x0032
            java.lang.String r1 = r4.n()
        L_0x0032:
            r2.<init>(r1, r0, r4)
        L_0x0035:
            return r2
        L_0x0036:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x004c:
            boolean r1 = r0 instanceof Y1.C0181a0
            if (r1 != 0) goto L_0x0080
            boolean r1 = r0 instanceof Y1.r
            if (r1 == 0) goto L_0x006c
            Y1.r r0 = (Y1.r) r0
            java.lang.Throwable r0 = r0.f2012a
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L_0x005f
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x005f:
            if (r2 != 0) goto L_0x006b
            Y1.g0 r1 = new Y1.g0
            java.lang.String r2 = r4.n()
            r1.<init>(r2, r0, r4)
            return r1
        L_0x006b:
            return r2
        L_0x006c:
            Y1.g0 r0 = new Y1.g0
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " has completed normally"
            java.lang.String r1 = r1.concat(r3)
            r0.<init>(r1, r2, r4)
            return r0
        L_0x0080:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.m0.r():java.util.concurrent.CancellationException");
    }

    public final void removeNode$kotlinx_coroutines_core(l0 l0Var) {
        while (true) {
            Object v2 = v();
            if (v2 instanceof l0) {
                if (v2 == l0Var) {
                    S s2 = p0.f2005g;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1981a;
                        if (!atomicReferenceFieldUpdater.compareAndSet(this, v2, s2)) {
                            if (atomicReferenceFieldUpdater.get(this) != v2) {
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if ((v2 instanceof C0181a0) && ((C0181a0) v2).e() != null) {
                while (true) {
                    Object j2 = l0Var.j();
                    if (j2 instanceof v) {
                        n nVar = ((v) j2).f2149a;
                        return;
                    } else if (j2 == l0Var) {
                        n nVar2 = (n) j2;
                        return;
                    } else {
                        l.checkNotNull(j2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        n nVar3 = (n) j2;
                        nVar3.getClass();
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = n.f2134c;
                        v vVar = (v) atomicReferenceFieldUpdater2.get(nVar3);
                        if (vVar == null) {
                            vVar = new v(nVar3);
                            atomicReferenceFieldUpdater2.lazySet(nVar3, vVar);
                        }
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = n.f2132a;
                            if (atomicReferenceFieldUpdater3.compareAndSet(l0Var, j2, vVar)) {
                                nVar3.h();
                                return;
                            } else if (atomicReferenceFieldUpdater3.get(l0Var) != j2) {
                            }
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public final W1.g s() {
        o0 o0Var = new o0(this, (e) null);
        l.checkNotNullParameter(o0Var, "block");
        return new W1.g(o0Var);
    }

    public final void setParentHandle$kotlinx_coroutines_core(C0197n nVar) {
        f1982b.set(this, nVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Throwable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Throwable t(Y1.m0.b r4, java.util.ArrayList r5) {
        /*
            r3 = this;
            boolean r0 = r5.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x0018
            boolean r4 = r4.c()
            if (r4 == 0) goto L_0x0017
            Y1.g0 r4 = new Y1.g0
            java.lang.String r5 = r3.n()
            r4.<init>(r5, r1, r3)
            return r4
        L_0x0017:
            return r1
        L_0x0018:
            java.util.Iterator r4 = r5.iterator()
        L_0x001c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x002e
            java.lang.Object r0 = r4.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r2 = r2 instanceof java.util.concurrent.CancellationException
            if (r2 != 0) goto L_0x001c
            goto L_0x002f
        L_0x002e:
            r0 = r1
        L_0x002f:
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L_0x0034
            return r0
        L_0x0034:
            r4 = 0
            java.lang.Object r4 = r5.get(r4)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r0 = r4 instanceof Y1.y0
            if (r0 == 0) goto L_0x005c
            java.util.Iterator r5 = r5.iterator()
        L_0x0043:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0057
            java.lang.Object r0 = r5.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            if (r2 == r4) goto L_0x0043
            boolean r2 = r2 instanceof Y1.y0
            if (r2 == 0) goto L_0x0043
            r1 = r0
        L_0x0057:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 == 0) goto L_0x005c
            return r1
        L_0x005c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.m0.t(Y1.m0$b, java.util.ArrayList):java.lang.Throwable");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + F(v()) + '}');
        sb.append('@');
        sb.append(H.t(this));
        return sb.toString();
    }

    public final r0 u(C0181a0 a0Var) {
        r0 e2 = a0Var.e();
        if (e2 != null) {
            return e2;
        }
        if (a0Var instanceof S) {
            return new r0();
        }
        if (a0Var instanceof l0) {
            D((l0) a0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + a0Var).toString());
    }

    public final Object v() {
        while (true) {
            Object obj = f1981a.get(this);
            if (!(obj instanceof u)) {
                return obj;
            }
            ((u) obj).a(this);
        }
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final P x(boolean z2, boolean z3, l0 l0Var) {
        l0 l0Var2;
        r rVar;
        Throwable th;
        boolean z4;
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable th2 = null;
        if (z2) {
            if (l0Var instanceof h0) {
                l0Var2 = (h0) l0Var;
            } else {
                l0Var2 = null;
            }
            if (l0Var2 == null) {
                l0Var2 = new C0187d0(l0Var);
            }
        } else {
            l0Var2 = l0Var;
        }
        l0Var2.setJob(this);
        loop0:
        while (true) {
            Object v2 = v();
            if (v2 instanceof S) {
                S s2 = (S) v2;
                if (!s2.f1949a) {
                    r0 r0Var = new r0();
                    if (s2.f1949a) {
                        obj = r0Var;
                    } else {
                        obj = new Z(r0Var);
                    }
                    do {
                        atomicReferenceFieldUpdater = f1981a;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, s2, obj)) {
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == s2);
                } else {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1981a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, v2, l0Var2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != v2) {
                        }
                    }
                    break loop0;
                }
            } else if (v2 instanceof C0181a0) {
                r0 e2 = ((C0181a0) v2).e();
                if (e2 == null) {
                    l.checkNotNull(v2, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    D((l0) v2);
                } else {
                    P p2 = s0.f2015a;
                    if (!z2 || !(v2 instanceof b)) {
                        th = null;
                    } else {
                        synchronized (v2) {
                            try {
                                th = ((b) v2).b();
                                if (th != null) {
                                    if (l0Var instanceof C0198o) {
                                        b bVar = (b) v2;
                                        bVar.getClass();
                                        if (b.f1986b.get(bVar) != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (!z4) {
                                        }
                                    }
                                }
                                if (i((C0181a0) v2, e2, l0Var2)) {
                                    if (th == null) {
                                        return l0Var2;
                                    }
                                    p2 = l0Var2;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                    if (th != null) {
                        if (z3) {
                            l0Var.g(th);
                        }
                        return p2;
                    } else if (i((C0181a0) v2, e2, l0Var2)) {
                        break;
                    }
                }
            } else {
                if (z3) {
                    if (v2 instanceof r) {
                        rVar = (r) v2;
                    } else {
                        rVar = null;
                    }
                    if (rVar != null) {
                        th2 = rVar.f2012a;
                    }
                    l0Var.g(th2);
                }
                return s0.f2015a;
            }
        }
        return l0Var2;
    }

    public boolean y() {
        return false;
    }

    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new g0(n(), (Throwable) null, this);
        }
        cancelInternal(cancellationException);
    }

    public void B(Object obj) {
    }

    public void handleOnCompletionException$kotlinx_coroutines_core(Throwable th) {
        throw th;
    }

    public void j(Object obj) {
    }

    public static /* synthetic */ void getOnJoin$annotations() {
    }

    public void C() {
    }
}
