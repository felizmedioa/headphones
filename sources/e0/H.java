package E0;

import T0.s;
import java.util.ArrayDeque;

public final class H {

    /* renamed from: d  reason: collision with root package name */
    public static final ArrayDeque f818d = new ArrayDeque(0);

    /* renamed from: a  reason: collision with root package name */
    public int f819a;

    /* renamed from: b  reason: collision with root package name */
    public int f820b;

    /* renamed from: c  reason: collision with root package name */
    public Object f821c;

    static {
        char[] cArr = s.f1748a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: E0.H} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: E0.H} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: E0.H} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static E0.H a(int r2, int r3, java.lang.Object r4) {
        /*
            java.util.ArrayDeque r0 = f818d
            monitor-enter(r0)
            java.lang.Object r1 = r0.poll()     // Catch:{ all -> 0x0018 }
            E0.H r1 = (E0.H) r1     // Catch:{ all -> 0x0018 }
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x0011
            E0.H r1 = new E0.H
            r1.<init>()
        L_0x0011:
            r1.f821c = r4
            r1.f820b = r2
            r1.f819a = r3
            return r1
        L_0x0018:
            r2 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.H.a(int, int, java.lang.Object):E0.H");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof H) {
            H h = (H) obj;
            if (this.f820b == h.f820b && this.f819a == h.f819a && this.f821c.equals(h.f821c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f821c.hashCode() + (((this.f819a * 31) + this.f820b) * 31);
    }

    public void release() {
        ArrayDeque arrayDeque = f818d;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }
}
