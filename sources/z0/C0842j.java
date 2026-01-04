package z0;

import E0.J;
import E0.K;
import O0.a;
import O0.b;
import O0.e;
import T0.d;
import T0.j;
import T0.p;
import com.bumptech.glide.f;
import com.bumptech.glide.i;
import com.bumptech.glide.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import s.C0705h;
import x0.C0785c;
import x0.C0789g;
import x0.k;
import x0.o;

/* renamed from: z0.j  reason: case insensitive filesystem */
public final class C0842j {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7944a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f7945b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public f f7946c;

    /* renamed from: d  reason: collision with root package name */
    public Object f7947d;

    /* renamed from: e  reason: collision with root package name */
    public int f7948e;

    /* renamed from: f  reason: collision with root package name */
    public int f7949f;

    /* renamed from: g  reason: collision with root package name */
    public Class f7950g;
    public j h;

    /* renamed from: i  reason: collision with root package name */
    public k f7951i;

    /* renamed from: j  reason: collision with root package name */
    public d f7952j;

    /* renamed from: k  reason: collision with root package name */
    public Class f7953k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f7954l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f7955m;

    /* renamed from: n  reason: collision with root package name */
    public C0789g f7956n;

    /* renamed from: o  reason: collision with root package name */
    public i f7957o;

    /* renamed from: p  reason: collision with root package name */
    public q f7958p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f7959q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f7960r;

    public final ArrayList a() {
        boolean z2 = this.f7955m;
        ArrayList arrayList = this.f7945b;
        if (!z2) {
            this.f7955m = true;
            arrayList.clear();
            ArrayList b3 = b();
            int size = b3.size();
            for (int i2 = 0; i2 < size; i2++) {
                J j2 = (J) b3.get(i2);
                if (!arrayList.contains(j2.f823a)) {
                    arrayList.add(j2.f823a);
                }
                int i3 = 0;
                while (true) {
                    List list = j2.f824b;
                    if (i3 >= list.size()) {
                        break;
                    }
                    if (!arrayList.contains(list.get(i3))) {
                        arrayList.add(list.get(i3));
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z2 = this.f7954l;
        ArrayList arrayList = this.f7944a;
        if (!z2) {
            this.f7954l = true;
            arrayList.clear();
            List d3 = this.f7946c.b().d(this.f7947d);
            int size = d3.size();
            for (int i2 = 0; i2 < size; i2++) {
                J b3 = ((K) d3.get(i2)).b(this.f7947d, this.f7948e, this.f7949f, this.f7951i);
                if (b3 != null) {
                    arrayList.add(b3);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: finally extract failed */
    public final C0829G c(Class cls) {
        C0829G g2;
        Class cls2;
        com.bumptech.glide.j b3 = this.f7946c.b();
        Class cls3 = this.f7950g;
        Class cls4 = this.f7953k;
        O0.d dVar = b3.f4196i;
        p pVar = (p) dVar.f1334b.getAndSet((Object) null);
        if (pVar == null) {
            pVar = new p();
        }
        pVar.set(cls, cls3, cls4);
        synchronized (dVar.f1333a) {
            try {
                g2 = (C0829G) dVar.f1333a.getOrDefault(pVar, (Object) null);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        dVar.f1334b.set(pVar);
        b3.f4196i.getClass();
        if (O0.d.f1332c.equals(g2)) {
            return null;
        }
        if (g2 != null) {
            return g2;
        }
        C0829G g3 = null;
        ArrayList b4 = b3.b(cls, cls3, cls4);
        if (b4.isEmpty()) {
            cls2 = cls;
        } else {
            cls2 = cls;
            g3 = new C0829G(cls2, cls3, cls4, b4, b3.f4197j);
        }
        C0829G g4 = g3;
        b3.f4196i.put(cls2, cls3, cls4, g4);
        return g4;
    }

    public final List d() {
        List list;
        com.bumptech.glide.j b3 = this.f7946c.b();
        Class<?> cls = this.f7947d.getClass();
        Class cls2 = this.f7950g;
        Class cls3 = this.f7953k;
        e eVar = b3.h;
        p pVar = (p) eVar.f1335a.getAndSet((Object) null);
        if (pVar == null) {
            pVar = new p(cls, cls2, cls3);
        } else {
            pVar.set(cls, cls2, cls3);
        }
        synchronized (eVar.f1336b) {
            list = (List) eVar.f1336b.getOrDefault(pVar, (Object) null);
        }
        eVar.f1335a.set(pVar);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = b3.f4189a.a(cls).iterator();
        while (it.hasNext()) {
            Iterator it2 = b3.f4191c.b((Class) it.next(), cls2).iterator();
            while (it2.hasNext()) {
                Class cls4 = (Class) it2.next();
                if (!b3.f4194f.b(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                    arrayList.add(cls4);
                }
            }
        }
        b3.h.put(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
        return arrayList;
    }

    public final C0785c e(Object obj) {
        C0785c cVar;
        b bVar = this.f7946c.b().f4190b;
        Class<?> cls = obj.getClass();
        synchronized (bVar) {
            Iterator it = bVar.f1330a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    cVar = null;
                    break;
                }
                a aVar = (a) it.next();
                if (aVar.f1328a.isAssignableFrom(cls)) {
                    cVar = aVar.f1329b;
                    break;
                }
            }
        }
        if (cVar != null) {
            return cVar;
        }
        throw new j.e(obj.getClass());
    }

    public final o f(Class cls) {
        o oVar = (o) this.f7952j.getOrDefault(cls, (Object) null);
        if (oVar == null) {
            Iterator it = ((C0705h) this.f7952j.entrySet()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    oVar = (o) entry.getValue();
                    break;
                }
            }
        }
        if (oVar != null) {
            return oVar;
        }
        if (!this.f7952j.isEmpty() || !this.f7959q) {
            return G0.e.f957b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
