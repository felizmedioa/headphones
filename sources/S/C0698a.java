package s;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: s.a  reason: case insensitive filesystem */
public final class C0698a {

    /* renamed from: a  reason: collision with root package name */
    public C0705h f6816a;

    /* renamed from: b  reason: collision with root package name */
    public C0706i f6817b;

    /* renamed from: c  reason: collision with root package name */
    public C0708k f6818c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f6819d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f6820e;

    public /* synthetic */ C0698a(int i2, Object obj) {
        this.f6819d = i2;
        this.f6820e = obj;
    }

    public static boolean h(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() != set2.size() || !set.containsAll(set2)) {
                return false;
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static boolean i(Map map, Collection collection) {
        int size = map.size();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        if (size != map.size()) {
            return true;
        }
        return false;
    }

    public final void a() {
        switch (this.f6819d) {
            case 0:
                ((C0699b) this.f6820e).clear();
                return;
            default:
                ((C0700c) this.f6820e).clear();
                return;
        }
    }

    public final Object b(int i2, int i3) {
        switch (this.f6819d) {
            case 0:
                return ((C0699b) this.f6820e).f6860b[(i2 << 1) + i3];
            default:
                return ((C0700c) this.f6820e).f6827b[i2];
        }
    }

    public final Map c() {
        switch (this.f6819d) {
            case 0:
                return (C0699b) this.f6820e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    public final int d() {
        switch (this.f6819d) {
            case 0:
                return ((C0699b) this.f6820e).f6861c;
            default:
                return ((C0700c) this.f6820e).f6828c;
        }
    }

    public final int e(Object obj) {
        switch (this.f6819d) {
            case 0:
                return ((C0699b) this.f6820e).d(obj);
            default:
                C0700c cVar = (C0700c) this.f6820e;
                if (obj == null) {
                    return cVar.d();
                }
                return cVar.c(obj.hashCode(), obj);
        }
    }

    public final int f(Object obj) {
        switch (this.f6819d) {
            case 0:
                return ((C0699b) this.f6820e).f(obj);
            default:
                C0700c cVar = (C0700c) this.f6820e;
                if (obj == null) {
                    return cVar.d();
                }
                return cVar.c(obj.hashCode(), obj);
        }
    }

    public final void g(int i2) {
        switch (this.f6819d) {
            case 0:
                ((C0699b) this.f6820e).h(i2);
                return;
            default:
                ((C0700c) this.f6820e).e(i2);
                return;
        }
    }

    public final Object[] j(Object[] objArr, int i2) {
        int d3 = d();
        if (objArr.length < d3) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), d3);
        }
        for (int i3 = 0; i3 < d3; i3++) {
            objArr[i3] = b(i3, i2);
        }
        if (objArr.length > d3) {
            objArr[d3] = null;
        }
        return objArr;
    }
}
