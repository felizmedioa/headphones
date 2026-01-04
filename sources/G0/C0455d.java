package g0;

import G1.p;
import G1.q;
import G1.u;
import Q1.g;
import Q1.l;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: g0.d  reason: case insensitive filesystem */
public final class C0455d {

    /* renamed from: c  reason: collision with root package name */
    public static final C0455d f5458c;

    /* renamed from: a  reason: collision with root package name */
    public final Set f5459a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f5460b;

    /* renamed from: g0.d$a */
    public static final class a {
        public a(g gVar) {
        }
    }

    static {
        new a((g) null);
        q qVar = q.f969a;
        u.b();
        f5458c = new C0455d(qVar, (C0454c) null, p.f968a);
    }

    public C0455d(Set<? extends C0453b> set, C0454c cVar, Map<String, ? extends Set<Class<? extends o>>> map) {
        l.checkNotNullParameter(set, "flags");
        l.checkNotNullParameter(map, "allowedViolations");
        this.f5459a = set;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            linkedHashMap.put((String) next.getKey(), (Set) next.getValue());
        }
        this.f5460b = linkedHashMap;
    }
}
