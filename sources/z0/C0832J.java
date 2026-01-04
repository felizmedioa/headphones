package z0;

import E0.J;
import E0.K;
import U0.h;
import com.bumptech.glide.load.data.d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import x0.C0783a;
import x0.C0789g;
import x0.o;

/* renamed from: z0.J  reason: case insensitive filesystem */
public final class C0832J implements C0841i, d {

    /* renamed from: a  reason: collision with root package name */
    public final n f7897a;

    /* renamed from: b  reason: collision with root package name */
    public final C0842j f7898b;

    /* renamed from: c  reason: collision with root package name */
    public int f7899c;

    /* renamed from: d  reason: collision with root package name */
    public int f7900d = -1;

    /* renamed from: e  reason: collision with root package name */
    public C0789g f7901e;

    /* renamed from: f  reason: collision with root package name */
    public List f7902f;

    /* renamed from: g  reason: collision with root package name */
    public int f7903g;
    public volatile J h;

    /* renamed from: i  reason: collision with root package name */
    public File f7904i;

    /* renamed from: j  reason: collision with root package name */
    public K f7905j;

    public C0832J(C0842j jVar, n nVar) {
        this.f7898b = jVar;
        this.f7897a = nVar;
    }

    public final boolean a() {
        boolean z2;
        boolean z3;
        boolean z4;
        h.beginSection("ResourceCacheGenerator.startNext");
        try {
            ArrayList a3 = this.f7898b.a();
            if (a3.isEmpty()) {
                h.endSection();
                return false;
            }
            List d3 = this.f7898b.d();
            if (!d3.isEmpty()) {
                while (true) {
                    List list = this.f7902f;
                    if (list != null) {
                        if (this.f7903g < list.size()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            this.h = null;
                            boolean z5 = false;
                            while (!z5) {
                                if (this.f7903g < this.f7902f.size()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (!z3) {
                                    break;
                                }
                                List list2 = this.f7902f;
                                int i2 = this.f7903g;
                                this.f7903g = i2 + 1;
                                File file = this.f7904i;
                                C0842j jVar = this.f7898b;
                                this.h = ((K) list2.get(i2)).b(file, jVar.f7948e, jVar.f7949f, jVar.f7951i);
                                if (this.h != null) {
                                    if (this.f7898b.c(this.h.f825c.a()) != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        this.h.f825c.loadData(this.f7898b.f7957o, this);
                                        z5 = true;
                                    }
                                }
                            }
                            h.endSection();
                            return z5;
                        }
                    }
                    int i3 = this.f7900d + 1;
                    this.f7900d = i3;
                    if (i3 >= d3.size()) {
                        int i4 = this.f7899c + 1;
                        this.f7899c = i4;
                        if (i4 >= a3.size()) {
                            h.endSection();
                            return false;
                        }
                        this.f7900d = 0;
                    }
                    C0789g gVar = (C0789g) a3.get(this.f7899c);
                    Class cls = (Class) d3.get(this.f7900d);
                    o f2 = this.f7898b.f(cls);
                    C0842j jVar2 = this.f7898b;
                    this.f7905j = new K(jVar2.f7946c.f4173a, gVar, jVar2.f7956n, jVar2.f7948e, jVar2.f7949f, f2, cls, jVar2.f7951i);
                    File a4 = jVar2.h.a().a(this.f7905j);
                    this.f7904i = a4;
                    if (a4 != null) {
                        this.f7901e = gVar;
                        this.f7902f = this.f7898b.f7946c.b().d(a4);
                        this.f7903g = 0;
                    }
                }
            } else if (File.class.equals(this.f7898b.f7953k)) {
                h.endSection();
                return false;
            } else {
                throw new IllegalStateException("Failed to find any load path from " + this.f7898b.f7947d.getClass() + " to " + this.f7898b.f7953k);
            }
        } catch (Throwable th) {
            h.endSection();
            throw th;
        }
    }

    public void cancel() {
        J j2 = this.h;
        if (j2 != null) {
            j2.f825c.cancel();
        }
    }

    public void onDataReady(Object obj) {
        this.f7897a.onDataFetcherReady(this.f7901e, obj, this.h.f825c, C0783a.f7582d, this.f7905j);
    }

    public void onLoadFailed(Exception exc) {
        this.f7897a.onDataFetcherFailed(this.f7905j, exc, this.h.f825c, C0783a.f7582d);
    }
}
