package z0;

import B0.c;
import B0.m;
import B0.n;
import B0.o;
import B0.s;
import P0.h;
import Q.j;
import T0.d;
import T0.l;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.f;
import com.bumptech.glide.g;
import com.bumptech.glide.i;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import n.N1;
import x0.C0783a;
import x0.C0789g;
import x0.k;

public class t implements z, n, C0824B {

    /* renamed from: i  reason: collision with root package name */
    public static final boolean f8013i = Log.isLoggable("Engine", 2);

    /* renamed from: a  reason: collision with root package name */
    public final g f8014a;

    /* renamed from: b  reason: collision with root package name */
    public final s f8015b;

    /* renamed from: c  reason: collision with root package name */
    public final o f8016c;

    /* renamed from: d  reason: collision with root package name */
    public final N1 f8017d;

    /* renamed from: e  reason: collision with root package name */
    public final j f8018e;

    /* renamed from: f  reason: collision with root package name */
    public final T0.j f8019f;

    /* renamed from: g  reason: collision with root package name */
    public final r f8020g;
    public final C0836d h;

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public t(B0.o r9, B0.a r10, C0.g r11, C0.g r12, C0.g r13, C0.g r14, boolean r15) {
        /*
            r8 = this;
            r8.<init>()
            r8.f8016c = r9
            T0.j r0 = new T0.j
            r0.<init>(r10)
            r8.f8019f = r0
            z0.d r10 = new z0.d
            r10.<init>(r15)
            r8.h = r10
            monitor-enter(r8)
            monitor-enter(r10)     // Catch:{ all -> 0x0049 }
            r10.f7932e = r8     // Catch:{ all -> 0x004d }
            monitor-exit(r10)     // Catch:{ all -> 0x004d }
            monitor-exit(r8)     // Catch:{ all -> 0x0049 }
            B0.s r10 = new B0.s
            r15 = 20
            r10.<init>(r15)
            r8.f8015b = r10
            com.bumptech.glide.g r10 = new com.bumptech.glide.g
            r15 = 1
            r10.<init>(r15)
            r8.f8014a = r10
            n.N1 r1 = new n.N1
            r7 = r8
            r6 = r8
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r6.f8017d = r1
            z0.r r10 = new z0.r
            r10.<init>(r0)
            r6.f8020g = r10
            Q.j r10 = new Q.j
            r10.<init>()
            r6.f8018e = r10
            r9.setResourceRemovedListener(r8)
            return
        L_0x0049:
            r0 = move-exception
            r6 = r8
        L_0x004b:
            r9 = r0
            goto L_0x0056
        L_0x004d:
            r0 = move-exception
            r6 = r8
        L_0x004f:
            r9 = r0
            monitor-exit(r10)     // Catch:{ all -> 0x0054 }
            throw r9     // Catch:{ all -> 0x0052 }
        L_0x0052:
            r0 = move-exception
            goto L_0x004b
        L_0x0054:
            r0 = move-exception
            goto L_0x004f
        L_0x0056:
            monitor-exit(r8)     // Catch:{ all -> 0x0052 }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.t.<init>(B0.o, B0.a, C0.g, C0.g, C0.g, C0.g, boolean):void");
    }

    public static void d(String str, long j2, C0823A a3) {
        Log.v("Engine", str + " in " + l.a(j2) + "ms, key: " + a3);
    }

    public final s a(f fVar, Object obj, C0789g gVar, int i2, int i3, Class cls, Class cls2, i iVar, q qVar, d dVar, boolean z2, boolean z3, k kVar, boolean z4, boolean z5, h hVar, T0.g gVar2) {
        long j2;
        if (f8013i) {
            int i4 = l.f1736b;
            j2 = SystemClock.elapsedRealtimeNanos();
        } else {
            j2 = 0;
        }
        this.f8015b.getClass();
        C0823A a3 = new C0823A(obj, gVar, i2, i3, dVar, cls, cls2, kVar);
        synchronized (this) {
            boolean z6 = z4;
            try {
                C0825C c3 = c(a3, z6, j2);
                if (c3 == null) {
                    boolean z7 = z6;
                    C0823A a4 = a3;
                    s e2 = e(fVar, obj, gVar, i2, i3, cls, cls2, iVar, qVar, dVar, z2, z3, kVar, z7, z5, hVar, gVar2, a4, j2);
                    return e2;
                }
                C0825C c4 = c3;
                hVar.onResourceReady(c4, C0783a.f7583e, false);
                return null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0049, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final z0.C0825C b(z0.C0823A r10) {
        /*
            r9 = this;
            B0.o r0 = r9.f8016c
            r1 = r0
            B0.m r1 = (B0.m) r1
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r1.f1739a     // Catch:{ all -> 0x0044 }
            java.lang.Object r0 = r0.remove(r10)     // Catch:{ all -> 0x0044 }
            T0.m r0 = (T0.m) r0     // Catch:{ all -> 0x0044 }
            r2 = 0
            if (r0 != 0) goto L_0x0014
            monitor-exit(r1)
            r0 = r2
            goto L_0x001f
        L_0x0014:
            long r3 = r1.f1742d     // Catch:{ all -> 0x0044 }
            int r5 = r0.f1738b     // Catch:{ all -> 0x0044 }
            long r5 = (long) r5     // Catch:{ all -> 0x0044 }
            long r3 = r3 - r5
            r1.f1742d = r3     // Catch:{ all -> 0x0044 }
            java.lang.Object r0 = r0.f1737a     // Catch:{ all -> 0x0044 }
            monitor-exit(r1)
        L_0x001f:
            r4 = r0
            z0.I r4 = (z0.C0831I) r4
            if (r4 != 0) goto L_0x0027
        L_0x0024:
            r8 = r9
            r7 = r10
            goto L_0x0039
        L_0x0027:
            boolean r0 = r4 instanceof z0.C0825C
            if (r0 == 0) goto L_0x002f
            r2 = r4
            z0.C r2 = (z0.C0825C) r2
            goto L_0x0024
        L_0x002f:
            z0.C r3 = new z0.C
            r5 = 1
            r6 = 1
            r8 = r9
            r7 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r2 = r3
        L_0x0039:
            if (r2 == 0) goto L_0x0043
            r2.a()
            z0.d r10 = r8.h
            r10.a(r7, r2)
        L_0x0043:
            return r2
        L_0x0044:
            r0 = move-exception
            r8 = r9
        L_0x0046:
            r10 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x0049 }
            throw r10
        L_0x0049:
            r0 = move-exception
            goto L_0x0046
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.t.b(z0.A):z0.C");
    }

    public final C0825C c(C0823A a3, boolean z2, long j2) {
        C0825C c3;
        if (z2) {
            C0836d dVar = this.h;
            synchronized (dVar) {
                C0835c cVar = (C0835c) dVar.f7930c.get(a3);
                if (cVar == null) {
                    c3 = null;
                } else {
                    c3 = (C0825C) cVar.get();
                    if (c3 == null) {
                        dVar.b(cVar);
                    }
                }
            }
            if (c3 != null) {
                c3.a();
            }
            if (c3 != null) {
                if (f8013i) {
                    d("Loaded resource from active resources", j2, a3);
                }
                return c3;
            }
            C0825C b3 = b(a3);
            if (b3 != null) {
                if (f8013i) {
                    d("Loaded resource from cache", j2, a3);
                }
                return b3;
            }
        }
        return null;
    }

    public void clearDiskCache() {
        this.f8019f.a().clear();
    }

    public final s e(f fVar, Object obj, C0789g gVar, int i2, int i3, Class cls, Class cls2, i iVar, q qVar, d dVar, boolean z2, boolean z3, k kVar, boolean z4, boolean z5, h hVar, T0.g gVar2, C0823A a3, long j2) {
        f fVar2 = fVar;
        Object obj2 = obj;
        C0789g gVar3 = gVar;
        int i4 = i2;
        int i5 = i3;
        i iVar2 = iVar;
        q qVar2 = qVar;
        k kVar2 = kVar;
        h hVar2 = hVar;
        T0.g gVar4 = gVar2;
        C0823A a4 = a3;
        long j3 = j2;
        y yVar = (y) this.f8014a.f4182a.get(a4);
        if (yVar != null) {
            yVar.b(hVar2, gVar4);
            if (f8013i) {
                d("Added to existing load", j3, a4);
            }
            return new s(this, hVar2, yVar);
        }
        y yVar2 = (y) ((U0.d) this.f8017d.f6022g).e();
        synchronized (yVar2) {
            yVar2.f8038k = a4;
            yVar2.f8039l = z4;
            yVar2.f8040m = z5;
        }
        r rVar = this.f8020g;
        n nVar = (n) rVar.f8008b.e();
        int i6 = rVar.f8009c;
        rVar.f8009c = i6 + 1;
        C0842j jVar = nVar.f7973a;
        jVar.f7946c = fVar2;
        jVar.f7947d = obj2;
        jVar.f7956n = gVar3;
        jVar.f7948e = i4;
        jVar.f7949f = i5;
        jVar.f7958p = qVar2;
        jVar.f7950g = cls;
        jVar.h = nVar.f7976d;
        jVar.f7953k = cls2;
        jVar.f7957o = iVar2;
        jVar.f7951i = kVar2;
        jVar.f7952j = dVar;
        jVar.f7959q = z2;
        jVar.f7960r = z3;
        nVar.h = fVar2;
        nVar.f7980i = gVar3;
        nVar.f7981j = iVar2;
        nVar.f7982k = a4;
        nVar.f7983l = i4;
        nVar.f7984m = i5;
        nVar.f7985n = qVar2;
        nVar.f7986o = kVar2;
        nVar.f7987p = yVar2;
        nVar.f7988q = i6;
        nVar.f7989r = C0845m.f7964a;
        nVar.f7991t = obj2;
        g gVar5 = this.f8014a;
        gVar5.getClass();
        gVar5.f4182a.put(a4, yVar2);
        h hVar3 = hVar;
        yVar2.b(hVar3, gVar4);
        yVar2.start(nVar);
        if (f8013i) {
            d("Started new load", j2, a4);
        }
        return new s(this, hVar3, yVar2);
    }

    public synchronized void onEngineJobCancelled(y yVar, C0789g gVar) {
        g gVar2 = this.f8014a;
        gVar2.getClass();
        yVar.getClass();
        HashMap hashMap = gVar2.f4182a;
        if (yVar.equals(hashMap.get(gVar))) {
            hashMap.remove(gVar);
        }
    }

    public synchronized void onEngineJobComplete(y yVar, C0789g gVar, C0825C c3) {
        if (c3 != null) {
            try {
                if (c3.f7874a) {
                    this.h.a(gVar, c3);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        g gVar2 = this.f8014a;
        gVar2.getClass();
        yVar.getClass();
        HashMap hashMap = gVar2.f4182a;
        if (yVar.equals(hashMap.get(gVar))) {
            hashMap.remove(gVar);
        }
    }

    public void onResourceReleased(C0789g gVar, C0825C c3) {
        C0836d dVar = this.h;
        synchronized (dVar) {
            C0835c cVar = (C0835c) dVar.f7930c.remove(gVar);
            if (cVar != null) {
                cVar.f7927c = null;
                cVar.clear();
            }
        }
        if (c3.f7874a) {
            C0831I i2 = (C0831I) ((m) this.f8016c).e(gVar, c3);
        } else {
            this.f8018e.c(c3, false);
        }
    }

    public void onResourceRemoved(C0831I i2) {
        this.f8018e.c(i2, true);
    }

    public void release(C0831I i2) {
        if (i2 instanceof C0825C) {
            ((C0825C) i2).d();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    public void shutdown() {
        N1 n12 = this.f8017d;
        T0.i.shutdownAndAwaitTermination((C0.g) n12.f6016a);
        T0.i.shutdownAndAwaitTermination((C0.g) n12.f6017b);
        T0.i.shutdownAndAwaitTermination((C0.g) n12.f6018c);
        T0.i.shutdownAndAwaitTermination((C0.g) n12.f6019d);
        T0.j jVar = this.f8019f;
        synchronized (jVar) {
            if (((c) jVar.f1734b) != null) {
                ((c) jVar.f1734b).clear();
            }
        }
        C0836d dVar = this.h;
        dVar.f7933f = true;
        ExecutorService executorService = dVar.f7929b;
        if (executorService instanceof ExecutorService) {
            T0.i.shutdownAndAwaitTermination(executorService);
        }
    }
}
