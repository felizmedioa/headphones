package androidx.recyclerview.widget;

import F.c;
import O.o;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public final class r implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    public static final ThreadLocal f3874e = new ThreadLocal();

    /* renamed from: f  reason: collision with root package name */
    public static final c f3875f = new c(1);

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f3876a;

    /* renamed from: b  reason: collision with root package name */
    public long f3877b;

    /* renamed from: c  reason: collision with root package name */
    public long f3878c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f3879d;

    public static RecyclerView.o c(RecyclerView recyclerView, int i2, long j2) {
        int g2 = recyclerView.f3590e.g();
        for (int i3 = 0; i3 < g2; i3++) {
            RecyclerView.o G2 = RecyclerView.G(recyclerView.f3590e.f(i3));
            if (G2.f3702c == i2 && !G2.f()) {
                return null;
            }
        }
        RecyclerView.k kVar = recyclerView.f3584b;
        try {
            recyclerView.O();
            RecyclerView.o i4 = kVar.i(j2, i2);
            if (i4 != null) {
                if (!i4.e() || i4.f()) {
                    kVar.a(i4, false);
                } else {
                    kVar.recycleView(i4.f3700a);
                }
            }
            return i4;
        } finally {
            recyclerView.P(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i2, int i3) {
        if (recyclerView.f3613q && this.f3877b == 0) {
            this.f3877b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0327q qVar = recyclerView.f3591e0;
        qVar.f3870a = i2;
        qVar.f3871b = i3;
    }

    public void add(RecyclerView recyclerView) {
        this.f3876a.add(recyclerView);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: m0.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: m0.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: m0.g} */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0091, code lost:
        r2 = (m0.C0523g) r4.get(r0);
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(long r17) {
        /*
            r16 = this;
            r1 = r16
            java.util.ArrayList r0 = r1.f3876a
            int r2 = r0.size()
            r3 = 0
            r4 = 0
            r5 = 0
        L_0x000b:
            if (r4 >= r2) goto L_0x0024
            java.lang.Object r6 = r0.get(r4)
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            int r7 = r6.getWindowVisibility()
            if (r7 != 0) goto L_0x0021
            androidx.recyclerview.widget.q r7 = r6.f3591e0
            r7.a(r6, r3)
            int r6 = r7.f3873d
            int r5 = r5 + r6
        L_0x0021:
            int r4 = r4 + 1
            goto L_0x000b
        L_0x0024:
            java.util.ArrayList r4 = r1.f3879d
            r4.ensureCapacity(r5)
            r5 = 0
            r6 = 0
        L_0x002b:
            r7 = 1
            if (r5 >= r2) goto L_0x0085
            java.lang.Object r8 = r0.get(r5)
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            int r9 = r8.getWindowVisibility()
            if (r9 == 0) goto L_0x003b
            goto L_0x0082
        L_0x003b:
            androidx.recyclerview.widget.q r9 = r8.f3591e0
            int r10 = r9.f3870a
            int r10 = java.lang.Math.abs(r10)
            int r11 = r9.f3871b
            int r11 = java.lang.Math.abs(r11)
            int r11 = r11 + r10
            r10 = 0
        L_0x004b:
            int r12 = r9.f3873d
            int r12 = r12 * 2
            if (r10 >= r12) goto L_0x0082
            int r12 = r4.size()
            if (r6 < r12) goto L_0x0060
            m0.g r12 = new m0.g
            r12.<init>()
            r4.add(r12)
            goto L_0x0066
        L_0x0060:
            java.lang.Object r12 = r4.get(r6)
            m0.g r12 = (m0.C0523g) r12
        L_0x0066:
            int[] r13 = r9.f3872c
            int r14 = r10 + 1
            r14 = r13[r14]
            if (r14 > r11) goto L_0x0070
            r15 = 1
            goto L_0x0071
        L_0x0070:
            r15 = 0
        L_0x0071:
            r12.f5894a = r15
            r12.f5895b = r11
            r12.f5896c = r14
            r12.f5897d = r8
            r13 = r13[r10]
            r12.f5898e = r13
            int r6 = r6 + 1
            int r10 = r10 + 2
            goto L_0x004b
        L_0x0082:
            int r5 = r5 + 1
            goto L_0x002b
        L_0x0085:
            F.c r0 = f3875f
            java.util.Collections.sort(r4, r0)
            r0 = 0
        L_0x008b:
            int r2 = r4.size()
            if (r0 >= r2) goto L_0x0138
            java.lang.Object r2 = r4.get(r0)
            m0.g r2 = (m0.C0523g) r2
            androidx.recyclerview.widget.RecyclerView r5 = r2.f5897d
            if (r5 != 0) goto L_0x009d
            goto L_0x0138
        L_0x009d:
            boolean r6 = r2.f5894a
            if (r6 == 0) goto L_0x00a7
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L_0x00a9
        L_0x00a7:
            r8 = r17
        L_0x00a9:
            int r6 = r2.f5898e
            androidx.recyclerview.widget.RecyclerView$o r5 = c(r5, r6, r8)
            if (r5 == 0) goto L_0x00cb
            java.lang.ref.WeakReference r6 = r5.f3701b
            if (r6 == 0) goto L_0x00cb
            boolean r6 = r5.e()
            if (r6 == 0) goto L_0x00cb
            boolean r6 = r5.f()
            if (r6 != 0) goto L_0x00cb
            java.lang.ref.WeakReference r5 = r5.f3701b
            java.lang.Object r5 = r5.get()
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 != 0) goto L_0x00ce
        L_0x00cb:
            r10 = r17
            goto L_0x0131
        L_0x00ce:
            boolean r6 = r5.f3561B
            if (r6 == 0) goto L_0x00f2
            androidx.recyclerview.widget.d r6 = r5.f3590e
            int r6 = r6.g()
            if (r6 == 0) goto L_0x00f2
            androidx.recyclerview.widget.RecyclerView$d r6 = r5.f3570K
            if (r6 == 0) goto L_0x00e1
            r6.endAnimations()
        L_0x00e1:
            androidx.recyclerview.widget.RecyclerView$f r6 = r5.f3605m
            androidx.recyclerview.widget.RecyclerView$k r8 = r5.f3584b
            if (r6 == 0) goto L_0x00ef
            r6.removeAndRecycleAllViews(r8)
            androidx.recyclerview.widget.RecyclerView$f r6 = r5.f3605m
            r6.L(r8)
        L_0x00ef:
            r8.clear()
        L_0x00f2:
            androidx.recyclerview.widget.q r6 = r5.f3591e0
            r6.a(r5, r7)
            int r8 = r6.f3873d
            if (r8 == 0) goto L_0x00cb
            java.lang.String r8 = "RV Nested Prefetch"
            O.o.beginSection(r8)     // Catch:{ all -> 0x0125 }
            androidx.recyclerview.widget.RecyclerView$m r8 = r5.f3593f0     // Catch:{ all -> 0x0125 }
            androidx.recyclerview.widget.RecyclerView$a r9 = r5.f3603l     // Catch:{ all -> 0x0125 }
            r8.f3689e = r7     // Catch:{ all -> 0x0125 }
            int r9 = r9.a()     // Catch:{ all -> 0x0125 }
            r8.f3690f = r9     // Catch:{ all -> 0x0125 }
            r8.h = r3     // Catch:{ all -> 0x0125 }
            r8.f3692i = r3     // Catch:{ all -> 0x0125 }
            r8.f3693j = r3     // Catch:{ all -> 0x0125 }
            r8 = 0
        L_0x0113:
            int r9 = r6.f3873d     // Catch:{ all -> 0x0125 }
            int r9 = r9 * 2
            if (r8 >= r9) goto L_0x0127
            int[] r9 = r6.f3872c     // Catch:{ all -> 0x0125 }
            r9 = r9[r8]     // Catch:{ all -> 0x0125 }
            r10 = r17
            c(r5, r9, r10)     // Catch:{ all -> 0x0125 }
            int r8 = r8 + 2
            goto L_0x0113
        L_0x0125:
            r0 = move-exception
            goto L_0x012d
        L_0x0127:
            r10 = r17
            O.o.endSection()
            goto L_0x0131
        L_0x012d:
            O.o.endSection()
            throw r0
        L_0x0131:
            r2.clear()
            int r0 = r0 + 1
            goto L_0x008b
        L_0x0138:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.r.b(long):void");
    }

    public void remove(RecyclerView recyclerView) {
        this.f3876a.remove(recyclerView);
    }

    public void run() {
        try {
            o.beginSection("RV Prefetch");
            ArrayList arrayList = this.f3876a;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j2 = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j2 = Math.max(recyclerView.getDrawingTime(), j2);
                    }
                }
                if (j2 != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j2) + this.f3878c);
                }
            }
        } finally {
            this.f3877b = 0;
            o.endSection();
        }
    }
}
