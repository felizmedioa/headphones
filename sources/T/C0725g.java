package t;

import E1.a;
import I.c;
import com.bumptech.glide.d;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: t.g  reason: case insensitive filesystem */
public abstract class C0725g implements a {

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f6915d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f6916e;

    /* renamed from: f  reason: collision with root package name */
    public static final d f6917f;

    /* renamed from: g  reason: collision with root package name */
    public static final Object f6918g = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f6919a;

    /* renamed from: b  reason: collision with root package name */
    public volatile C0721c f6920b;

    /* renamed from: c  reason: collision with root package name */
    public volatile C0724f f6921c;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: t.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: t.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: t.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "b"
            java.lang.String r1 = "a"
            java.lang.Class<t.f> r2 = t.C0724f.class
            java.lang.String r3 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r4 = "false"
            java.lang.String r3 = java.lang.System.getProperty(r3, r4)
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            f6915d = r3
            java.lang.Class<t.g> r3 = t.C0725g.class
            java.lang.String r4 = r3.getName()
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            f6916e = r4
            t.d r5 = new t.d     // Catch:{ all -> 0x0043 }
            java.lang.Class<java.lang.Thread> r4 = java.lang.Thread.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r4, r1)     // Catch:{ all -> 0x0043 }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r2, r0)     // Catch:{ all -> 0x0043 }
            java.lang.String r4 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r4)     // Catch:{ all -> 0x0043 }
            java.lang.Class<t.c> r2 = t.C0721c.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r0)     // Catch:{ all -> 0x0043 }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r0, r1)     // Catch:{ all -> 0x0043 }
            r5.<init>(r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0043 }
            r0 = 0
            goto L_0x0049
        L_0x0043:
            r0 = move-exception
            t.e r5 = new t.e
            r5.<init>()
        L_0x0049:
            f6917f = r5
            if (r0 == 0) goto L_0x0056
            java.util.logging.Logger r1 = f6916e
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "SafeAtomicHelper is broken!"
            r1.log(r2, r3, r0)
        L_0x0056:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            f6918g = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t.C0725g.<clinit>():void");
    }

    public static void b(C0725g gVar) {
        C0724f fVar;
        C0721c cVar;
        C0721c cVar2;
        C0721c cVar3;
        do {
            fVar = gVar.f6921c;
        } while (!f6917f.j(gVar, fVar, C0724f.f6912c));
        while (true) {
            cVar = null;
            if (fVar == null) {
                break;
            }
            Thread thread = fVar.f6913a;
            if (thread != null) {
                fVar.f6913a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f6914b;
        }
        do {
            cVar2 = gVar.f6920b;
        } while (!f6917f.h(gVar, cVar2, C0721c.f6903d));
        while (true) {
            cVar3 = cVar;
            cVar = cVar2;
            if (cVar == null) {
                break;
            }
            cVar2 = cVar.f6906c;
            cVar.f6906c = cVar3;
        }
        while (cVar3 != null) {
            C0721c cVar4 = cVar3.f6906c;
            c(cVar3.f6904a, cVar3.f6905b);
            cVar3 = cVar4;
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Level level = Level.SEVERE;
            f6916e.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e2);
        }
    }

    public static Object d(Object obj) {
        if (obj instanceof C0719a) {
            CancellationException cancellationException = ((C0719a) obj).f6902a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        } else if (obj instanceof C0720b) {
            ((C0720b) obj).getClass();
            throw new ExecutionException((Throwable) null);
        } else if (obj == f6918g) {
            return null;
        } else {
            return obj;
        }
    }

    public static Object e(C0725g gVar) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = gVar.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        String str;
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == this) {
                str = "this future";
            } else {
                str = String.valueOf(e2);
            }
            sb.append(str);
            sb.append("]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e4) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e4.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        C0721c cVar = this.f6920b;
        C0721c cVar2 = C0721c.f6903d;
        if (cVar != cVar2) {
            C0721c cVar3 = new C0721c(runnable, executor);
            do {
                cVar3.f6906c = cVar;
                if (!f6917f.h(this, cVar, cVar3)) {
                    cVar = this.f6920b;
                } else {
                    return;
                }
            } while (cVar != cVar2);
        }
        c(runnable, executor);
    }

    public final boolean cancel(boolean z2) {
        C0719a aVar;
        Object obj = this.f6919a;
        if (obj != null) {
            return false;
        }
        if (f6915d) {
            aVar = new C0719a(z2, new CancellationException("Future.cancel() was called."));
        } else if (z2) {
            aVar = C0719a.f6900b;
        } else {
            aVar = C0719a.f6901c;
        }
        if (!f6917f.i(this, obj, aVar)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void f(C0724f fVar) {
        fVar.f6913a = null;
        while (true) {
            C0724f fVar2 = this.f6921c;
            if (fVar2 != C0724f.f6912c) {
                C0724f fVar3 = null;
                while (fVar2 != null) {
                    C0724f fVar4 = fVar2.f6914b;
                    if (fVar2.f6913a != null) {
                        fVar3 = fVar2;
                    } else if (fVar3 != null) {
                        fVar3.f6914b = fVar4;
                        if (fVar3.f6913a == null) {
                        }
                    } else if (!f6917f.j(this, fVar2, fVar4)) {
                    }
                    fVar2 = fVar4;
                }
                return;
            }
            return;
        }
    }

    public final Object get(long j2, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j2);
        if (!Thread.interrupted()) {
            Object obj = this.f6919a;
            if (obj != null) {
                return d(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0;
            if (nanos >= 1000) {
                C0724f fVar = this.f6921c;
                C0724f fVar2 = C0724f.f6912c;
                if (fVar != fVar2) {
                    C0724f fVar3 = new C0724f();
                    do {
                        d dVar = f6917f;
                        dVar.R(fVar3, fVar);
                        if (dVar.j(this, fVar, fVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f6919a;
                                    if (obj2 != null) {
                                        return d(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    f(fVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            f(fVar3);
                        } else {
                            fVar = this.f6921c;
                        }
                    } while (fVar != fVar2);
                }
                return d(this.f6919a);
            }
            while (nanos > 0) {
                Object obj3 = this.f6919a;
                if (obj3 != null) {
                    return d(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String gVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String k2 = c.k(str, " (plus ");
                long j3 = -nanos;
                long convert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
                long nanos2 = j3 - timeUnit.toNanos(convert);
                int i2 = (convert > 0 ? 1 : (convert == 0 ? 0 : -1));
                boolean z2 = i2 == 0 || nanos2 > 1000;
                if (i2 > 0) {
                    String str2 = k2 + convert + " " + lowerCase;
                    if (z2) {
                        str2 = c.k(str2, ",");
                    }
                    k2 = c.k(str2, " ");
                }
                if (z2) {
                    k2 = k2 + nanos2 + " nanoseconds ";
                }
                str = c.k(k2, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(c.k(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(str + " for " + gVar);
        }
        throw new InterruptedException();
    }

    public final boolean isCancelled() {
        return this.f6919a instanceof C0719a;
    }

    public final boolean isDone() {
        if (this.f6919a != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f6919a instanceof C0719a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f6919a;
            if (obj2 != null) {
                return d(obj2);
            }
            C0724f fVar = this.f6921c;
            C0724f fVar2 = C0724f.f6912c;
            if (fVar != fVar2) {
                C0724f fVar3 = new C0724f();
                do {
                    d dVar = f6917f;
                    dVar.R(fVar3, fVar);
                    if (dVar.j(this, fVar, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f6919a;
                            } else {
                                f(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return d(obj);
                    }
                    fVar = this.f6921c;
                } while (fVar != fVar2);
            }
            return d(this.f6919a);
        }
        throw new InterruptedException();
    }
}
