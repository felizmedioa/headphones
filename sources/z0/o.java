package z0;

import B0.g;
import E0.J;
import M0.e;
import R.d;
import T0.q;
import android.util.Log;
import com.bumptech.glide.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import x0.C0783a;
import x0.C0789g;
import x0.k;
import x0.m;
import x0.n;

public class o {

    /* renamed from: a  reason: collision with root package name */
    public final Class f7998a;

    /* renamed from: b  reason: collision with root package name */
    public final List f7999b;

    /* renamed from: c  reason: collision with root package name */
    public final e f8000c;

    /* renamed from: d  reason: collision with root package name */
    public final d f8001d;

    /* renamed from: e  reason: collision with root package name */
    public final String f8002e;

    public o(Class<Object> cls, Class<Object> cls2, Class<Object> cls3, List<? extends m> list, e eVar, d dVar) {
        this.f7998a = cls;
        this.f7999b = list;
        this.f8000c = eVar;
        this.f8001d = dVar;
        this.f8002e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: finally extract failed */
    public final C0831I a(int i2, int i3, g gVar, com.bumptech.glide.load.data.g gVar2, k kVar) {
        x0.o oVar;
        C0830H h;
        int i4;
        boolean z2;
        Object obj;
        boolean z3;
        String str;
        g gVar3 = gVar;
        d dVar = this.f8001d;
        Object e2 = dVar.e();
        q.b(e2, "Argument must not be null");
        List list = (List) e2;
        try {
            C0831I b3 = b(gVar2, i2, i3, kVar, list);
            dVar.a(list);
            n nVar = (n) gVar3.f263c;
            nVar.getClass();
            Class<?> cls = b3.get().getClass();
            C0783a aVar = C0783a.f7582d;
            C0783a aVar2 = (C0783a) gVar3.f262b;
            C0842j jVar = nVar.f7973a;
            n nVar2 = null;
            if (aVar2 != aVar) {
                x0.o f2 = jVar.f(cls);
                oVar = f2;
                h = f2.a(nVar.h, b3, nVar.f7983l, nVar.f7984m);
            } else {
                h = b3;
                oVar = null;
            }
            if (!b3.equals(h)) {
                b3.recycle();
            }
            if (jVar.f7946c.b().f4192d.a(h.c()) != null) {
                j b4 = jVar.f7946c.b();
                b4.getClass();
                nVar2 = b4.f4192d.a(h.c());
                if (nVar2 != null) {
                    i4 = nVar2.b(nVar.f7986o);
                } else {
                    throw new j.d(h.c());
                }
            } else {
                i4 = 3;
            }
            n nVar3 = nVar2;
            C0789g gVar4 = nVar.f7993v;
            ArrayList b5 = jVar.b();
            int size = b5.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z2 = false;
                    break;
                } else if (((J) b5.get(i5)).f823a.equals(gVar4)) {
                    z2 = true;
                    break;
                } else {
                    i5++;
                }
            }
            if (nVar.f7985n.d(!z2, aVar2, i4)) {
                if (nVar3 != null) {
                    int a3 = A.g.a(i4);
                    if (a3 == 0) {
                        z3 = true;
                        obj = new C0839g(nVar.f7993v, nVar.f7980i);
                    } else if (a3 == 1) {
                        z3 = true;
                        obj = new K(jVar.f7946c.f4173a, nVar.f7993v, nVar.f7980i, nVar.f7983l, nVar.f7984m, oVar, cls, nVar.f7986o);
                    } else {
                        if (i4 == 1) {
                            str = "SOURCE";
                        } else if (i4 == 2) {
                            str = "TRANSFORMED";
                        } else if (i4 != 3) {
                            str = "null";
                        } else {
                            str = "NONE";
                        }
                        throw new IllegalArgumentException("Unknown strategy: ".concat(str));
                    }
                    C0830H h2 = (C0830H) C0830H.f7892e.e();
                    h2.f7896d = false;
                    h2.f7895c = z3;
                    h2.f7894b = h;
                    U0.d dVar2 = nVar.f7978f;
                    dVar2.f1752a = obj;
                    dVar2.f1753b = nVar3;
                    dVar2.f1754c = h2;
                    h = h2;
                } else {
                    throw new j.d(h.get().getClass());
                }
            }
            return this.f8000c.a(h, kVar);
        } catch (Throwable th) {
            dVar.a(list);
            throw th;
        }
    }

    public final C0831I b(com.bumptech.glide.load.data.g gVar, int i2, int i3, k kVar, List list) {
        List list2 = this.f7999b;
        int size = list2.size();
        C0831I i4 = null;
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = (m) list2.get(i5);
            try {
                if (mVar.b(gVar.a(), kVar)) {
                    i4 = mVar.a(gVar.a(), i2, i3, kVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + mVar, e2);
                }
                list.add(e2);
            }
            if (i4 != null) {
                break;
            }
        }
        if (i4 != null) {
            return i4;
        }
        throw new C0827E(this.f8002e, (List<Throwable>) new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f7998a + ", decoders=" + this.f7999b + ", transcoder=" + this.f8000c + '}';
    }
}
