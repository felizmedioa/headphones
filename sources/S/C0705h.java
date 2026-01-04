package s;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: s.h  reason: case insensitive filesystem */
public final class C0705h implements Set {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0698a f6848a;

    public C0705h(C0698a aVar) {
        this.f6848a = aVar;
    }

    public final boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        C0698a aVar = this.f6848a;
        int d3 = aVar.d();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            switch (aVar.f6819d) {
                case 0:
                    ((C0699b) aVar.f6820e).put(key, value);
                    break;
                default:
                    ((C0700c) aVar.f6820e).add(key);
                    break;
            }
        }
        if (d3 != aVar.d()) {
            return true;
        }
        return false;
    }

    public void clear() {
        this.f6848a.a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r5 = (java.util.Map.Entry) r5;
        r0 = r5.getKey();
        r2 = r4.f6848a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean contains(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0006
            goto L_0x0014
        L_0x0006:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            s.a r2 = r4.f6848a
            int r0 = r2.e(r0)
            if (r0 >= 0) goto L_0x0015
        L_0x0014:
            return r1
        L_0x0015:
            r3 = 1
            java.lang.Object r0 = r2.b(r0, r3)
            java.lang.Object r5 = r5.getValue()
            if (r0 == r5) goto L_0x002a
            if (r0 == 0) goto L_0x0029
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            return r1
        L_0x002a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C0705h.contains(java.lang.Object):boolean");
    }

    public final boolean containsAll(Collection collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return C0698a.h(this, obj);
    }

    public final int hashCode() {
        int i2;
        int i3;
        C0698a aVar = this.f6848a;
        int i4 = 0;
        for (int d3 = aVar.d() - 1; d3 >= 0; d3--) {
            Object b3 = aVar.b(d3, 0);
            Object b4 = aVar.b(d3, 1);
            if (b3 == null) {
                i2 = 0;
            } else {
                i2 = b3.hashCode();
            }
            if (b4 == null) {
                i3 = 0;
            } else {
                i3 = b4.hashCode();
            }
            i4 += i2 ^ i3;
        }
        return i4;
    }

    public final boolean isEmpty() {
        if (this.f6848a.d() == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return new C0707j(this.f6848a);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final int size() {
        return this.f6848a.d();
    }

    public final Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    public final Object[] toArray(Object[] objArr) {
        throw new UnsupportedOperationException();
    }
}
