package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: p.f  reason: case insensitive filesystem */
public class C0632f implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public C0629c f6532a;

    /* renamed from: b  reason: collision with root package name */
    public C0629c f6533b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakHashMap f6534c = new WeakHashMap();

    /* renamed from: d  reason: collision with root package name */
    public int f6535d = 0;

    /* renamed from: p.f$a */
    public static abstract class a {
        public abstract void supportRemove(C0629c cVar);
    }

    public C0629c a(Object obj) {
        C0629c cVar = this.f6532a;
        while (cVar != null && !cVar.f6523a.equals(obj)) {
            cVar = cVar.f6525c;
        }
        return cVar;
    }

    public Object b(Object obj) {
        C0629c a3 = a(obj);
        if (a3 == null) {
            return null;
        }
        this.f6535d--;
        WeakHashMap weakHashMap = this.f6534c;
        if (!weakHashMap.isEmpty()) {
            for (a supportRemove : weakHashMap.keySet()) {
                supportRemove.supportRemove(a3);
            }
        }
        C0629c cVar = a3.f6526d;
        if (cVar != null) {
            cVar.f6525c = a3.f6525c;
        } else {
            this.f6532a = a3.f6525c;
        }
        C0629c cVar2 = a3.f6525c;
        if (cVar2 != null) {
            cVar2.f6526d = cVar;
        } else {
            this.f6533b = cVar;
        }
        a3.f6525c = null;
        a3.f6526d = null;
        return a3.f6524b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r3.hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0050, code lost:
        if (((p.C0631e) r7).hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0052, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0053, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r7 instanceof p.C0632f
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            p.f r7 = (p.C0632f) r7
            int r1 = r6.f6535d
            int r3 = r7.f6535d
            if (r1 == r3) goto L_0x0013
            return r2
        L_0x0013:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L_0x001b:
            r3 = r1
            p.e r3 = (p.C0631e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0044
            r4 = r7
            p.e r4 = (p.C0631e) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0044
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L_0x003b
            if (r4 != 0) goto L_0x0043
        L_0x003b:
            if (r3 == 0) goto L_0x001b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x001b
        L_0x0043:
            return r2
        L_0x0044:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L_0x0053
            p.e r7 = (p.C0631e) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L_0x0053
            return r0
        L_0x0053:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C0632f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i2 = 0;
        while (true) {
            C0631e eVar = (C0631e) it;
            if (!eVar.hasNext()) {
                return i2;
            }
            i2 += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    public final Iterator iterator() {
        C0628b bVar = new C0628b(this.f6532a, this.f6533b, 0);
        this.f6534c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C0631e eVar = (C0631e) it;
            if (eVar.hasNext()) {
                sb.append(((Map.Entry) eVar.next()).toString());
                if (eVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
