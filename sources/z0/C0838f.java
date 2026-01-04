package z0;

import E0.J;
import E0.K;
import U0.h;
import com.bumptech.glide.load.data.d;
import java.io.File;
import java.util.List;
import x0.C0783a;
import x0.C0789g;

/* renamed from: z0.f  reason: case insensitive filesystem */
public final class C0838f implements C0841i, d {

    /* renamed from: a  reason: collision with root package name */
    public final List f7934a;

    /* renamed from: b  reason: collision with root package name */
    public final C0842j f7935b;

    /* renamed from: c  reason: collision with root package name */
    public final C0840h f7936c;

    /* renamed from: d  reason: collision with root package name */
    public int f7937d = -1;

    /* renamed from: e  reason: collision with root package name */
    public C0789g f7938e;

    /* renamed from: f  reason: collision with root package name */
    public List f7939f;

    /* renamed from: g  reason: collision with root package name */
    public int f7940g;
    public volatile J h;

    /* renamed from: i  reason: collision with root package name */
    public File f7941i;

    public C0838f(List list, C0842j jVar, C0840h hVar) {
        this.f7934a = list;
        this.f7935b = jVar;
        this.f7936c = hVar;
    }

    public final boolean a() {
        boolean z2;
        boolean z3;
        boolean z4;
        h.beginSection("DataCacheGenerator.startNext");
        while (true) {
            try {
                List list = this.f7939f;
                if (list != null) {
                    if (this.f7940g < list.size()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        this.h = null;
                        boolean z5 = false;
                        while (!z5) {
                            if (this.f7940g < this.f7939f.size()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                break;
                            }
                            List list2 = this.f7939f;
                            int i2 = this.f7940g;
                            this.f7940g = i2 + 1;
                            File file = this.f7941i;
                            C0842j jVar = this.f7935b;
                            this.h = ((K) list2.get(i2)).b(file, jVar.f7948e, jVar.f7949f, jVar.f7951i);
                            if (this.h != null) {
                                if (this.f7935b.c(this.h.f825c.a()) != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    this.h.f825c.loadData(this.f7935b.f7957o, this);
                                    z5 = true;
                                }
                            }
                        }
                        h.endSection();
                        return z5;
                    }
                }
                int i3 = this.f7937d + 1;
                this.f7937d = i3;
                if (i3 >= this.f7934a.size()) {
                    return false;
                }
                C0789g gVar = (C0789g) this.f7934a.get(this.f7937d);
                C0842j jVar2 = this.f7935b;
                File a3 = jVar2.h.a().a(new C0839g(gVar, jVar2.f7956n));
                this.f7941i = a3;
                if (a3 != null) {
                    this.f7938e = gVar;
                    this.f7939f = this.f7935b.f7946c.b().d(a3);
                    this.f7940g = 0;
                }
            } finally {
                h.endSection();
            }
        }
    }

    public void cancel() {
        J j2 = this.h;
        if (j2 != null) {
            j2.f825c.cancel();
        }
    }

    public void onDataReady(Object obj) {
        this.f7936c.onDataFetcherReady(this.f7938e, obj, this.h.f825c, C0783a.f7581c, this.f7938e);
    }

    public void onLoadFailed(Exception exc) {
        this.f7936c.onDataFetcherFailed(this.f7938e, exc, this.h.f825c, C0783a.f7581c);
    }
}
