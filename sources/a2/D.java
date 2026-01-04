package a2;

import G1.i;
import Q1.l;
import Y1.U;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class D {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2105b = AtomicIntegerFieldUpdater.newUpdater(D.class, "_size");
    private volatile int _size;

    /* renamed from: a  reason: collision with root package name */
    public E[] f2106a;

    public final E a() {
        E e2;
        synchronized (this) {
            E[] eArr = this.f2106a;
            if (eArr != null) {
                e2 = eArr[0];
            } else {
                e2 = null;
            }
        }
        return e2;
    }

    public final void addImpl(E e2) {
        e2.setHeap(this);
        E[] eArr = this.f2106a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2105b;
        if (eArr == null) {
            eArr = new E[4];
            this.f2106a = eArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= eArr.length) {
            Object[] copyOf = Arrays.copyOf(eArr, atomicIntegerFieldUpdater.get(this) * 2);
            l.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            eArr = (E[]) copyOf;
            this.f2106a = eArr;
        }
        int i2 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i2 + 1);
        eArr[i2] = e2;
        e2.setIndex(i2);
        d(i2);
    }

    public final void addLast(E e2) {
        synchronized (this) {
            addImpl(e2);
        }
    }

    public final void b(U.b bVar) {
        synchronized (this) {
            if (bVar.a() != null) {
                c(bVar.f1958b);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0064, code lost:
        if (((java.lang.Comparable) r6).compareTo(r7) < 0) goto L_0x0068;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final a2.E c(int r9) {
        /*
            r8 = this;
            a2.E[] r0 = r8.f2106a
            Q1.l.checkNotNull(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = f2105b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L_0x0080
            int r2 = r1.get(r8)
            r8.e(r9, r2)
            int r2 = r9 + -1
            int r2 = r2 / 2
            if (r9 <= 0) goto L_0x003c
            r4 = r0[r9]
            Q1.l.checkNotNull(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r5 = r0[r2]
            Q1.l.checkNotNull(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L_0x003c
            r8.e(r9, r2)
            r8.d(r2)
            goto L_0x0080
        L_0x003c:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L_0x0047
            goto L_0x0080
        L_0x0047:
            a2.E[] r5 = r8.f2106a
            Q1.l.checkNotNull(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L_0x0067
            r6 = r5[r2]
            Q1.l.checkNotNull(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            r7 = r5[r4]
            Q1.l.checkNotNull(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r2 = r4
        L_0x0068:
            r4 = r5[r9]
            Q1.l.checkNotNull(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r5 = r5[r2]
            Q1.l.checkNotNull(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L_0x007b
            goto L_0x0080
        L_0x007b:
            r8.e(r9, r2)
            r9 = r2
            goto L_0x003c
        L_0x0080:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            Q1.l.checkNotNull(r9)
            r2 = 0
            r9.setHeap(r2)
            r9.setIndex(r3)
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.D.c(int):a2.E");
    }

    public final void clear() {
        synchronized (this) {
            try {
                E[] eArr = this.f2106a;
                if (eArr != null) {
                    i.fill$default((Object[]) eArr, (Object) null, 0, 0, 6, (Object) null);
                }
                f2105b.set(this, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(int i2) {
        while (i2 > 0) {
            E[] eArr = this.f2106a;
            l.checkNotNull(eArr);
            int i3 = (i2 - 1) / 2;
            E e2 = eArr[i3];
            l.checkNotNull(e2);
            E e3 = eArr[i2];
            l.checkNotNull(e3);
            if (((Comparable) e2).compareTo(e3) > 0) {
                e(i2, i3);
                i2 = i3;
            } else {
                return;
            }
        }
    }

    public final void e(int i2, int i3) {
        E[] eArr = this.f2106a;
        l.checkNotNull(eArr);
        E e2 = eArr[i3];
        l.checkNotNull(e2);
        E e3 = eArr[i2];
        l.checkNotNull(e3);
        eArr[i2] = e2;
        eArr[i3] = e3;
        e2.setIndex(i2);
        e3.setIndex(i3);
    }
}
