package s;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: s.b  reason: case insensitive filesystem */
public class C0699b extends C0709l implements Map {
    public C0698a h;

    public C0699b() {
    }

    public final Set entrySet() {
        if (this.h == null) {
            this.h = new C0698a(0, this);
        }
        C0698a aVar = this.h;
        if (aVar.f6816a == null) {
            aVar.f6816a = new C0705h(aVar);
        }
        return aVar.f6816a;
    }

    public final Set keySet() {
        if (this.h == null) {
            this.h = new C0698a(0, this);
        }
        C0698a aVar = this.h;
        if (aVar.f6817b == null) {
            aVar.f6817b = new C0706i(aVar);
        }
        return aVar.f6817b;
    }

    public void putAll(Map<Object, Object> map) {
        ensureCapacity(map.size() + this.f6861c);
        for (Map.Entry next : map.entrySet()) {
            put(next.getKey(), next.getValue());
        }
    }

    public final Collection values() {
        if (this.h == null) {
            this.h = new C0698a(0, this);
        }
        C0698a aVar = this.h;
        if (aVar.f6818c == null) {
            aVar.f6818c = new C0708k(aVar);
        }
        return aVar.f6818c;
    }

    public C0699b(int i2) {
        super(i2);
    }

    public C0699b(C0709l lVar) {
        super(lVar);
    }
}
