package B0;

import U0.d;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import v0.c;
import v0.e;
import x0.C0785c;
import x0.C0789g;

public final class k implements c {

    /* renamed from: a  reason: collision with root package name */
    public final u f267a;

    /* renamed from: b  reason: collision with root package name */
    public final File f268b;

    /* renamed from: c  reason: collision with root package name */
    public final long f269c;

    /* renamed from: d  reason: collision with root package name */
    public final g f270d = new g(0);

    /* renamed from: e  reason: collision with root package name */
    public e f271e;

    public k(File file, long j2) {
        this.f268b = file;
        this.f269c = j2;
        this.f267a = new u();
    }

    public final File a(C0789g gVar) {
        String b3 = this.f267a.b(gVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + b3 + " for for Key: " + gVar);
        }
        try {
            q f2 = b().f(b3);
            if (f2 != null) {
                return ((File[]) f2.f279b)[0];
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    public final synchronized e b() {
        try {
            if (this.f271e == null) {
                this.f271e = e.h(this.f268b, this.f269c);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f271e;
    }

    public final synchronized void c() {
        this.f271e = null;
    }

    public synchronized void clear() {
        try {
            b().delete();
        } catch (IOException e2) {
            try {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e2);
                }
            } catch (Throwable th) {
                c();
                throw th;
            }
        }
        c();
    }

    public void delete(C0789g gVar) {
        try {
            b().m(this.f267a.b(gVar));
        } catch (IOException e2) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", e2);
            }
        }
    }

    public void put(C0789g gVar, b bVar) {
        e eVar;
        c d3;
        String b3 = this.f267a.b(gVar);
        g gVar2 = this.f270d;
        synchronized (gVar2) {
            try {
                eVar = (e) ((HashMap) gVar2.f262b).get(b3);
                if (eVar == null) {
                    eVar = ((f) gVar2.f263c).a();
                    ((HashMap) gVar2.f262b).put(b3, eVar);
                }
                eVar.f259b++;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        eVar.f258a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + b3 + " for for Key: " + gVar);
            }
            try {
                e b4 = b();
                if (b4.f(b3) == null) {
                    d3 = b4.d(b3);
                    if (d3 != null) {
                        d dVar = (d) bVar;
                        if (((C0785c) dVar.f1752a).a(dVar.f1753b, d3.a(0), (x0.k) dVar.f1754c)) {
                            d3.commit();
                        }
                        d3.abortUnlessCommitted();
                        this.f270d.p(b3);
                        return;
                    }
                    throw new IllegalStateException("Had two simultaneous puts for: ".concat(b3));
                }
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            } catch (Throwable th2) {
                d3.abortUnlessCommitted();
                throw th2;
            }
        } finally {
            this.f270d.p(b3);
        }
    }
}
