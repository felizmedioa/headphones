package z0;

import H0.C0114q;
import I.c;
import T0.j;
import T0.l;
import U0.d;
import U0.e;
import U0.h;
import U0.i;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.f;
import com.bumptech.glide.load.data.g;
import java.util.ArrayList;
import java.util.List;
import x0.C0783a;
import x0.C0789g;
import x0.C0792j;
import x0.k;

public final class n implements C0840h, Runnable, Comparable, e {

    /* renamed from: A  reason: collision with root package name */
    public volatile C0841i f7968A;

    /* renamed from: B  reason: collision with root package name */
    public volatile boolean f7969B;

    /* renamed from: C  reason: collision with root package name */
    public volatile boolean f7970C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f7971D;

    /* renamed from: E  reason: collision with root package name */
    public int f7972E;

    /* renamed from: a  reason: collision with root package name */
    public final C0842j f7973a = new C0842j();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f7974b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final i f7975c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final j f7976d;

    /* renamed from: e  reason: collision with root package name */
    public final d f7977e;

    /* renamed from: f  reason: collision with root package name */
    public final d f7978f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public final C0844l f7979g = new Object();
    public f h;

    /* renamed from: i  reason: collision with root package name */
    public C0789g f7980i;

    /* renamed from: j  reason: collision with root package name */
    public com.bumptech.glide.i f7981j;

    /* renamed from: k  reason: collision with root package name */
    public C0823A f7982k;

    /* renamed from: l  reason: collision with root package name */
    public int f7983l;

    /* renamed from: m  reason: collision with root package name */
    public int f7984m;

    /* renamed from: n  reason: collision with root package name */
    public q f7985n;

    /* renamed from: o  reason: collision with root package name */
    public k f7986o;

    /* renamed from: p  reason: collision with root package name */
    public y f7987p;

    /* renamed from: q  reason: collision with root package name */
    public int f7988q;

    /* renamed from: r  reason: collision with root package name */
    public C0845m f7989r;

    /* renamed from: s  reason: collision with root package name */
    public long f7990s;

    /* renamed from: t  reason: collision with root package name */
    public Object f7991t;

    /* renamed from: u  reason: collision with root package name */
    public Thread f7992u;

    /* renamed from: v  reason: collision with root package name */
    public C0789g f7993v;

    /* renamed from: w  reason: collision with root package name */
    public C0789g f7994w;

    /* renamed from: x  reason: collision with root package name */
    public Object f7995x;

    /* renamed from: y  reason: collision with root package name */
    public C0783a f7996y;

    /* renamed from: z  reason: collision with root package name */
    public com.bumptech.glide.load.data.e f7997z;

    /* JADX WARNING: type inference failed for: r0v2, types: [U0.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v3, types: [U0.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, z0.l] */
    public n(j jVar, d dVar) {
        this.f7976d = jVar;
        this.f7977e = dVar;
    }

    public final i a() {
        return this.f7975c;
    }

    public final C0831I b(com.bumptech.glide.load.data.e eVar, Object obj, C0783a aVar) {
        if (obj == null) {
            eVar.cleanup();
            return null;
        }
        try {
            int i2 = l.f1736b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            C0831I c3 = c(obj, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                g("Decoded result " + c3, (String) null, elapsedRealtimeNanos);
            }
            return c3;
        } finally {
            eVar.cleanup();
        }
    }

    public final C0831I c(Object obj, C0783a aVar) {
        boolean z2;
        Class<?> cls = obj.getClass();
        C0842j jVar = this.f7973a;
        C0829G c3 = jVar.c(cls);
        k kVar = this.f7986o;
        if (Build.VERSION.SDK_INT >= 26) {
            if (aVar == C0783a.f7582d || jVar.f7960r) {
                z2 = true;
            } else {
                z2 = false;
            }
            C0792j jVar2 = C0114q.f1078i;
            Boolean bool = (Boolean) kVar.b(jVar2);
            if (bool == null || (bool.booleanValue() && !z2)) {
                kVar = new k();
                kVar.putAll(this.f7986o);
                kVar.f7596b.put(jVar2, Boolean.valueOf(z2));
            }
        }
        k kVar2 = kVar;
        g e2 = this.h.b().e(obj);
        try {
            C0831I a3 = c3.a(this.f7983l, this.f7984m, new B0.g(this, aVar, 17, false), e2, kVar2);
            e2.cleanup();
            return a3;
        } catch (Throwable th) {
            Throwable th2 = th;
            e2.cleanup();
            throw th2;
        }
    }

    public void cancel() {
        this.f7970C = true;
        C0841i iVar = this.f7968A;
        if (iVar != null) {
            iVar.cancel();
        }
    }

    public final int compareTo(Object obj) {
        n nVar = (n) obj;
        int ordinal = this.f7981j.ordinal() - nVar.f7981j.ordinal();
        if (ordinal == 0) {
            return this.f7988q - nVar.f7988q;
        }
        return ordinal;
    }

    public final void d() {
        C0831I i2;
        boolean z2;
        boolean a3;
        if (Log.isLoggable("DecodeJob", 2)) {
            g("Retrieved data", "data: " + this.f7995x + ", cache key: " + this.f7993v + ", fetcher: " + this.f7997z, this.f7990s);
        }
        C0830H h2 = null;
        try {
            i2 = b(this.f7997z, this.f7995x, this.f7996y);
        } catch (C0827E e2) {
            C0789g gVar = this.f7994w;
            C0783a aVar = this.f7996y;
            e2.f7885b = gVar;
            e2.f7886c = aVar;
            e2.f7887d = null;
            this.f7974b.add(e2);
            i2 = null;
        }
        if (i2 != null) {
            C0783a aVar2 = this.f7996y;
            boolean z3 = this.f7971D;
            h.beginSection("DecodeJob.notifyEncodeAndRelease");
            try {
                if (i2 instanceof C0828F) {
                    ((C0828F) i2).initialize();
                }
                boolean z4 = false;
                if (((C0830H) this.f7978f.f1754c) != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    h2 = (C0830H) C0830H.f7892e.e();
                    h2.f7896d = false;
                    h2.f7895c = true;
                    h2.f7894b = i2;
                    i2 = h2;
                }
                m();
                this.f7987p.onResourceReady(i2, aVar2, z3);
                this.f7972E = 5;
                d dVar = this.f7978f;
                if (((C0830H) dVar.f1754c) != null) {
                    z4 = true;
                }
                if (z4) {
                    dVar.i(this.f7976d, this.f7986o);
                }
                if (h2 != null) {
                    h2.d();
                }
                C0844l lVar = this.f7979g;
                synchronized (lVar) {
                    lVar.f7962b = true;
                    a3 = lVar.a();
                }
                if (a3) {
                    j();
                }
                h.endSection();
            } catch (Throwable th) {
                h.endSection();
                throw th;
            }
        } else {
            k();
        }
    }

    public final C0841i e() {
        int a3 = A.g.a(this.f7972E);
        C0842j jVar = this.f7973a;
        if (a3 == 1) {
            return new C0832J(jVar, this);
        }
        if (a3 == 2) {
            return new C0838f(jVar.a(), jVar, this);
        }
        if (a3 == 3) {
            return new M(jVar, this);
        }
        if (a3 == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(c.q(this.f7972E)));
    }

    public final int f(int i2) {
        int a3 = A.g.a(i2);
        if (a3 != 0) {
            if (a3 != 1) {
                if (a3 == 2) {
                    return 4;
                }
                if (a3 == 3 || a3 == 5) {
                    return 6;
                }
                throw new IllegalArgumentException("Unrecognized stage: ".concat(c.q(i2)));
            } else if (this.f7985n.a()) {
                return 3;
            } else {
                return f(3);
            }
        } else if (this.f7985n.b()) {
            return 2;
        } else {
            return f(2);
        }
    }

    public final void g(String str, String str2, long j2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(l.a(j2));
        sb.append(", load key: ");
        sb.append(this.f7982k);
        if (str2 != null) {
            str3 = ", ".concat(str2);
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    public final void h() {
        boolean a3;
        m();
        this.f7987p.onLoadFailed(new C0827E("Failed to load resource", (List<Throwable>) new ArrayList(this.f7974b)));
        C0844l lVar = this.f7979g;
        synchronized (lVar) {
            lVar.f7963c = true;
            a3 = lVar.a();
        }
        if (a3) {
            j();
        }
    }

    public final void i() {
        boolean a3;
        C0844l lVar = this.f7979g;
        synchronized (lVar) {
            lVar.f7961a = true;
            a3 = lVar.a();
        }
        if (a3) {
            j();
        }
    }

    public final void j() {
        C0844l lVar = this.f7979g;
        synchronized (lVar) {
            lVar.f7962b = false;
            lVar.f7961a = false;
            lVar.f7963c = false;
        }
        d dVar = this.f7978f;
        dVar.f1752a = null;
        dVar.f1753b = null;
        dVar.f1754c = null;
        C0842j jVar = this.f7973a;
        jVar.f7946c = null;
        jVar.f7947d = null;
        jVar.f7956n = null;
        jVar.f7950g = null;
        jVar.f7953k = null;
        jVar.f7951i = null;
        jVar.f7957o = null;
        jVar.f7952j = null;
        jVar.f7958p = null;
        jVar.f7944a.clear();
        jVar.f7954l = false;
        jVar.f7945b.clear();
        jVar.f7955m = false;
        this.f7969B = false;
        this.h = null;
        this.f7980i = null;
        this.f7986o = null;
        this.f7981j = null;
        this.f7982k = null;
        this.f7987p = null;
        this.f7972E = 0;
        this.f7968A = null;
        this.f7992u = null;
        this.f7993v = null;
        this.f7995x = null;
        this.f7996y = null;
        this.f7997z = null;
        this.f7990s = 0;
        this.f7970C = false;
        this.f7991t = null;
        this.f7974b.clear();
        this.f7977e.a(this);
    }

    public final void k() {
        this.f7992u = Thread.currentThread();
        int i2 = l.f1736b;
        this.f7990s = SystemClock.elapsedRealtimeNanos();
        boolean z2 = false;
        while (!this.f7970C && this.f7968A != null && !(z2 = this.f7968A.a())) {
            this.f7972E = f(this.f7972E);
            this.f7968A = e();
            if (this.f7972E == 4) {
                this.f7989r = C0845m.f7965b;
                this.f7987p.reschedule(this);
                return;
            }
        }
        if ((this.f7972E == 6 || this.f7970C) && !z2) {
            h();
        }
    }

    public final void l() {
        int ordinal = this.f7989r.ordinal();
        if (ordinal == 0) {
            this.f7972E = f(1);
            this.f7968A = e();
            k();
        } else if (ordinal == 1) {
            k();
        } else if (ordinal == 2) {
            d();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f7989r);
        }
    }

    public final void m() {
        Throwable th;
        this.f7975c.throwIfRecycled();
        if (this.f7969B) {
            if (this.f7974b.isEmpty()) {
                th = null;
            } else {
                ArrayList arrayList = this.f7974b;
                th = (Throwable) arrayList.get(arrayList.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f7969B = true;
    }

    public void onDataFetcherFailed(C0789g gVar, Exception exc, com.bumptech.glide.load.data.e eVar, C0783a aVar) {
        eVar.cleanup();
        C0827E e2 = new C0827E("Fetching data failed", (Throwable) exc);
        Class a3 = eVar.a();
        e2.f7885b = gVar;
        e2.f7886c = aVar;
        e2.f7887d = a3;
        this.f7974b.add(e2);
        if (Thread.currentThread() != this.f7992u) {
            this.f7989r = C0845m.f7965b;
            this.f7987p.reschedule(this);
            return;
        }
        k();
    }

    public void onDataFetcherReady(C0789g gVar, Object obj, com.bumptech.glide.load.data.e eVar, C0783a aVar, C0789g gVar2) {
        this.f7993v = gVar;
        this.f7995x = obj;
        this.f7997z = eVar;
        this.f7996y = aVar;
        this.f7994w = gVar2;
        boolean z2 = false;
        if (gVar != this.f7973a.a().get(0)) {
            z2 = true;
        }
        this.f7971D = z2;
        if (Thread.currentThread() != this.f7992u) {
            this.f7989r = C0845m.f7966c;
            this.f7987p.reschedule(this);
            return;
        }
        h.beginSection("DecodeJob.decodeFromRetrievedData");
        try {
            d();
        } finally {
            h.endSection();
        }
    }

    public void reschedule() {
        this.f7989r = C0845m.f7965b;
        this.f7987p.reschedule(this);
    }

    public void run() {
        h.beginSectionFormat("DecodeJob#run(reason=%s, model=%s)", this.f7989r, this.f7991t);
        com.bumptech.glide.load.data.e eVar = this.f7997z;
        try {
            if (this.f7970C) {
                h();
                if (eVar != null) {
                    eVar.cleanup();
                }
                h.endSection();
                return;
            }
            l();
            if (eVar != null) {
                eVar.cleanup();
            }
            h.endSection();
        } catch (C0837e e2) {
            throw e2;
        } catch (Throwable th) {
            if (eVar != null) {
                eVar.cleanup();
            }
            h.endSection();
            throw th;
        }
    }
}
