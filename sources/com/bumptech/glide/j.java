package com.bumptech.glide;

import B0.s;
import E0.K;
import E0.M;
import E0.O;
import M0.g;
import O0.f;
import O0.h;
import T0.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import x0.m;
import z0.o;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public final O f4189a;

    /* renamed from: b  reason: collision with root package name */
    public final O0.b f4190b;

    /* renamed from: c  reason: collision with root package name */
    public final f f4191c;

    /* renamed from: d  reason: collision with root package name */
    public final h f4192d;

    /* renamed from: e  reason: collision with root package name */
    public final com.bumptech.glide.load.data.j f4193e;

    /* renamed from: f  reason: collision with root package name */
    public final g f4194f;

    /* renamed from: g  reason: collision with root package name */
    public final O0.c f4195g;
    public final O0.e h = new O0.e();

    /* renamed from: i  reason: collision with root package name */
    public final O0.d f4196i = new O0.d();

    /* renamed from: j  reason: collision with root package name */
    public final U0.d f4197j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> c(M m2, List<K> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m2);
        }

        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public j() {
        U0.d dVar = new U0.d((Object) new R.f(20), (Object) new s(6), new Object());
        this.f4197j = dVar;
        this.f4189a = new O(dVar);
        this.f4190b = new O0.b();
        this.f4191c = new f();
        this.f4192d = new h();
        this.f4193e = new com.bumptech.glide.load.data.j();
        this.f4194f = new g();
        this.f4195g = new O0.c();
        List<String> asList = Arrays.asList(new String[]{"Animation", "Bitmap", "BitmapDrawable"});
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        for (String add : asList) {
            arrayList.add(add);
        }
        arrayList.add("legacy_append");
        this.f4191c.setBucketPriorityList(arrayList);
    }

    public final void a(String str, m mVar, Class cls, Class cls2) {
        this.f4191c.append(str, mVar, cls, cls2);
    }

    /* JADX INFO: finally extract failed */
    public final ArrayList b(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList;
        boolean z2;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f4191c.b(cls, cls2).iterator();
        while (it.hasNext()) {
            Class cls4 = (Class) it.next();
            Iterator it2 = this.f4194f.b(cls4, cls3).iterator();
            while (it2.hasNext()) {
                Class cls5 = (Class) it2.next();
                f fVar = this.f4191c;
                synchronized (fVar) {
                    try {
                        arrayList = new ArrayList();
                        Iterator it3 = fVar.f1337a.iterator();
                        while (it3.hasNext()) {
                            List<f.a> list = (List) fVar.f1338b.get((String) it3.next());
                            if (list != null) {
                                for (f.a aVar : list) {
                                    if (!aVar.f1339a.isAssignableFrom(cls) || !cls4.isAssignableFrom(aVar.f1340b)) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        arrayList.add(aVar.f1341c);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                arrayList2.add(new o(cls, cls4, cls5, arrayList, this.f4194f.a(cls4, cls5), this.f4197j));
            }
        }
        return arrayList2;
    }

    public final ArrayList c() {
        ArrayList arrayList;
        O0.c cVar = this.f4195g;
        synchronized (cVar) {
            arrayList = cVar.f1331a;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new b();
    }

    public final List d(Object obj) {
        List list;
        O o2 = this.f4189a;
        o2.getClass();
        Class<?> cls = obj.getClass();
        synchronized (o2) {
            M m2 = (M) o2.f829b.f827a.get(cls);
            if (m2 == null) {
                list = null;
            } else {
                list = m2.f826a;
            }
            if (list == null) {
                list = Collections.unmodifiableList(o2.f828a.d(cls));
                o2.f829b.put(cls, list);
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            List list2 = Collections.EMPTY_LIST;
            boolean z2 = true;
            for (int i2 = 0; i2 < size; i2++) {
                K k2 = (K) list.get(i2);
                if (k2.a(obj)) {
                    if (z2) {
                        list2 = new ArrayList(size - i2);
                        z2 = false;
                    }
                    list2.add(k2);
                }
            }
            if (!list2.isEmpty()) {
                return list2;
            }
            throw new c(obj, (List<K>) list);
        }
        throw new c(obj);
    }

    public final com.bumptech.glide.load.data.g e(Object obj) {
        com.bumptech.glide.load.data.g b3;
        com.bumptech.glide.load.data.j jVar = this.f4193e;
        synchronized (jVar) {
            try {
                q.a(obj);
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) jVar.f4214a.get(obj.getClass());
                if (fVar == null) {
                    Iterator it = jVar.f4214a.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.bumptech.glide.load.data.f fVar2 = (com.bumptech.glide.load.data.f) it.next();
                        if (fVar2.a().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = com.bumptech.glide.load.data.j.f4213b;
                }
                b3 = fVar.b(obj);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return b3;
    }
}
