package A;

import java.util.ArrayList;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public s f35a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f36b;

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0073, code lost:
        r1 = (A.h) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0023, code lost:
        r1 = (A.h) r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(A.s r5, int r6) {
        /*
            z.g r0 = r5.f54b
            boolean[] r0 = r0.f7742f
            boolean r0 = r0[r6]
            if (r0 != 0) goto L_0x000a
            goto L_0x00ab
        L_0x000a:
            A.h r0 = r5.h
            java.util.ArrayList r0 = r0.f30k
            java.util.Iterator r0 = r0.iterator()
        L_0x0012:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x005b
            java.lang.Object r1 = r0.next()
            A.e r1 = (A.e) r1
            boolean r3 = r1 instanceof A.h
            if (r3 == 0) goto L_0x0012
            A.h r1 = (A.h) r1
            A.s r3 = r1.f24d
            if (r3 != r5) goto L_0x002a
            goto L_0x0012
        L_0x002a:
            A.h r3 = r3.h
            if (r1 != r3) goto L_0x0012
            boolean r3 = r5 instanceof A.d
            if (r3 == 0) goto L_0x004b
            r2 = r5
            A.d r2 = (A.d) r2
            java.util.ArrayList r2 = r2.f12k
            java.util.Iterator r2 = r2.iterator()
        L_0x003b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0055
            java.lang.Object r3 = r2.next()
            A.s r3 = (A.s) r3
            a(r3, r6)
            goto L_0x003b
        L_0x004b:
            boolean r3 = r5 instanceof A.m
            if (r3 != 0) goto L_0x0055
            z.g r3 = r5.f54b
            boolean[] r3 = r3.f7742f
            r3[r6] = r2
        L_0x0055:
            A.s r1 = r1.f24d
            a(r1, r6)
            goto L_0x0012
        L_0x005b:
            A.h r0 = r5.f60i
            java.util.ArrayList r0 = r0.f30k
            java.util.Iterator r0 = r0.iterator()
        L_0x0063:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00ab
            java.lang.Object r1 = r0.next()
            A.e r1 = (A.e) r1
            boolean r3 = r1 instanceof A.h
            if (r3 == 0) goto L_0x0063
            A.h r1 = (A.h) r1
            A.s r3 = r1.f24d
            if (r3 != r5) goto L_0x007a
            goto L_0x0063
        L_0x007a:
            A.h r3 = r3.h
            if (r1 != r3) goto L_0x0063
            boolean r3 = r5 instanceof A.d
            if (r3 == 0) goto L_0x009b
            r3 = r5
            A.d r3 = (A.d) r3
            java.util.ArrayList r3 = r3.f12k
            java.util.Iterator r3 = r3.iterator()
        L_0x008b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00a5
            java.lang.Object r4 = r3.next()
            A.s r4 = (A.s) r4
            a(r4, r6)
            goto L_0x008b
        L_0x009b:
            boolean r3 = r5 instanceof A.m
            if (r3 != 0) goto L_0x00a5
            z.g r3 = r5.f54b
            boolean[] r3 = r3.f7742f
            r3[r6] = r2
        L_0x00a5:
            A.s r1 = r1.f24d
            a(r1, r6)
            goto L_0x0063
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A.o.a(A.s, int):void");
    }

    public static long b(h hVar, long j2) {
        s sVar = hVar.f24d;
        if (sVar instanceof m) {
            return j2;
        }
        ArrayList arrayList = hVar.f30k;
        int size = arrayList.size();
        long j3 = j2;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = (e) arrayList.get(i2);
            if (eVar instanceof h) {
                h hVar2 = (h) eVar;
                if (hVar2.f24d != sVar) {
                    j3 = Math.min(j3, b(hVar2, ((long) hVar2.f26f) + j2));
                }
            }
        }
        if (hVar != sVar.f60i) {
            return j3;
        }
        long h = sVar.h();
        h hVar3 = sVar.h;
        long j4 = j2 - h;
        return Math.min(Math.min(j3, b(hVar3, j4)), j4 - ((long) hVar3.f26f));
    }

    public static long c(h hVar, long j2) {
        s sVar = hVar.f24d;
        if (sVar instanceof m) {
            return j2;
        }
        ArrayList arrayList = hVar.f30k;
        int size = arrayList.size();
        long j3 = j2;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = (e) arrayList.get(i2);
            if (eVar instanceof h) {
                h hVar2 = (h) eVar;
                if (hVar2.f24d != sVar) {
                    j3 = Math.max(j3, c(hVar2, ((long) hVar2.f26f) + j2));
                }
            }
        }
        if (hVar != sVar.h) {
            return j3;
        }
        long h = sVar.h();
        h hVar3 = sVar.f60i;
        long j4 = j2 + h;
        return Math.max(Math.max(j3, c(hVar3, j4)), j4 - ((long) hVar3.f26f));
    }

    public void add(s sVar) {
        this.f36b.add(sVar);
    }

    public void defineTerminalWidgets(boolean z2, boolean z3) {
        s sVar = this.f35a;
        if (z2 && (sVar instanceof n)) {
            a(sVar, 0);
        }
        if (z3 && (sVar instanceof p)) {
            a(sVar, 1);
        }
    }
}
