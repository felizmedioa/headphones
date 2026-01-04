package z0;

import E0.J;
import com.bumptech.glide.load.data.e;
import x0.C0783a;
import x0.C0789g;

public final class M implements C0841i, C0840h {

    /* renamed from: a  reason: collision with root package name */
    public final C0842j f7916a;

    /* renamed from: b  reason: collision with root package name */
    public final n f7917b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f7918c;

    /* renamed from: d  reason: collision with root package name */
    public volatile C0838f f7919d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f7920e;

    /* renamed from: f  reason: collision with root package name */
    public volatile J f7921f;

    /* renamed from: g  reason: collision with root package name */
    public volatile C0839g f7922g;

    public M(C0842j jVar, n nVar) {
        this.f7916a = jVar;
        this.f7917b = nVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (b(r0) == false) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f7920e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0020
            java.lang.Object r0 = r5.f7920e
            r5.f7920e = r1
            boolean r0 = r5.b(r0)     // Catch:{ IOException -> 0x0011 }
            if (r0 != 0) goto L_0x0020
            goto L_0x002c
        L_0x0011:
            r0 = move-exception
            java.lang.String r3 = "SourceGenerator"
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r3, r4)
            if (r4 == 0) goto L_0x0020
            java.lang.String r4 = "Failed to properly rewind or write data to cache"
            android.util.Log.d(r3, r4, r0)
        L_0x0020:
            z0.f r0 = r5.f7919d
            if (r0 == 0) goto L_0x002d
            z0.f r0 = r5.f7919d
            boolean r0 = r0.a()
            if (r0 == 0) goto L_0x002d
        L_0x002c:
            return r2
        L_0x002d:
            r5.f7919d = r1
            r5.f7921f = r1
            r0 = 0
        L_0x0032:
            if (r0 != 0) goto L_0x0090
            int r1 = r5.f7918c
            z0.j r3 = r5.f7916a
            java.util.ArrayList r3 = r3.b()
            int r3 = r3.size()
            if (r1 >= r3) goto L_0x0090
            z0.j r1 = r5.f7916a
            java.util.ArrayList r1 = r1.b()
            int r3 = r5.f7918c
            int r4 = r3 + 1
            r5.f7918c = r4
            java.lang.Object r1 = r1.get(r3)
            E0.J r1 = (E0.J) r1
            r5.f7921f = r1
            E0.J r1 = r5.f7921f
            if (r1 == 0) goto L_0x0032
            z0.j r1 = r5.f7916a
            z0.q r1 = r1.f7958p
            E0.J r3 = r5.f7921f
            com.bumptech.glide.load.data.e r3 = r3.f825c
            x0.a r3 = r3.b()
            boolean r1 = r1.c(r3)
            if (r1 != 0) goto L_0x007c
            z0.j r1 = r5.f7916a
            E0.J r3 = r5.f7921f
            com.bumptech.glide.load.data.e r3 = r3.f825c
            java.lang.Class r3 = r3.a()
            z0.G r1 = r1.c(r3)
            if (r1 == 0) goto L_0x0032
        L_0x007c:
            E0.J r0 = r5.f7921f
            E0.J r1 = r5.f7921f
            com.bumptech.glide.load.data.e r1 = r1.f825c
            z0.j r3 = r5.f7916a
            com.bumptech.glide.i r3 = r3.f7957o
            z0.L r4 = new z0.L
            r4.<init>(r5, r0)
            r1.loadData(r3, r4)
            r0 = 1
            goto L_0x0032
        L_0x0090:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.M.a():boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.String r0 = "SourceGenerator"
            java.lang.String r1 = "Attempt to write: "
            java.lang.String r2 = "Finished encoding source to cache, key: "
            int r3 = T0.l.f1736b
            long r3 = android.os.SystemClock.elapsedRealtimeNanos()
            r5 = 0
            z0.j r6 = r13.f7916a     // Catch:{ all -> 0x0075 }
            com.bumptech.glide.f r6 = r6.f7946c     // Catch:{ all -> 0x0075 }
            com.bumptech.glide.j r6 = r6.b()     // Catch:{ all -> 0x0075 }
            com.bumptech.glide.load.data.g r6 = r6.e(r14)     // Catch:{ all -> 0x0075 }
            java.lang.Object r7 = r6.a()     // Catch:{ all -> 0x0075 }
            z0.j r8 = r13.f7916a     // Catch:{ all -> 0x0075 }
            x0.c r8 = r8.e(r7)     // Catch:{ all -> 0x0075 }
            U0.d r9 = new U0.d     // Catch:{ all -> 0x0075 }
            z0.j r10 = r13.f7916a     // Catch:{ all -> 0x0075 }
            x0.k r10 = r10.f7951i     // Catch:{ all -> 0x0075 }
            r9.<init>((x0.C0785c) r8, (java.lang.Object) r7, (x0.k) r10)     // Catch:{ all -> 0x0075 }
            z0.g r7 = new z0.g     // Catch:{ all -> 0x0075 }
            E0.J r10 = r13.f7921f     // Catch:{ all -> 0x0075 }
            x0.g r10 = r10.f823a     // Catch:{ all -> 0x0075 }
            z0.j r11 = r13.f7916a     // Catch:{ all -> 0x0075 }
            x0.g r12 = r11.f7956n     // Catch:{ all -> 0x0075 }
            r7.<init>(r10, r12)     // Catch:{ all -> 0x0075 }
            T0.j r10 = r11.h     // Catch:{ all -> 0x0075 }
            B0.c r10 = r10.a()     // Catch:{ all -> 0x0075 }
            r10.put(r7, r9)     // Catch:{ all -> 0x0075 }
            r9 = 2
            boolean r9 = android.util.Log.isLoggable(r0, r9)     // Catch:{ all -> 0x0075 }
            java.lang.String r11 = ", data: "
            if (r9 == 0) goto L_0x0078
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r9.<init>(r2)     // Catch:{ all -> 0x0075 }
            r9.append(r7)     // Catch:{ all -> 0x0075 }
            r9.append(r11)     // Catch:{ all -> 0x0075 }
            r9.append(r14)     // Catch:{ all -> 0x0075 }
            java.lang.String r2 = ", encoder: "
            r9.append(r2)     // Catch:{ all -> 0x0075 }
            r9.append(r8)     // Catch:{ all -> 0x0075 }
            java.lang.String r2 = ", duration: "
            r9.append(r2)     // Catch:{ all -> 0x0075 }
            double r2 = T0.l.a(r3)     // Catch:{ all -> 0x0075 }
            r9.append(r2)     // Catch:{ all -> 0x0075 }
            java.lang.String r2 = r9.toString()     // Catch:{ all -> 0x0075 }
            android.util.Log.v(r0, r2)     // Catch:{ all -> 0x0075 }
            goto L_0x0078
        L_0x0075:
            r0 = move-exception
            r14 = r0
            goto L_0x00df
        L_0x0078:
            java.io.File r2 = r10.a(r7)     // Catch:{ all -> 0x0075 }
            r3 = 1
            if (r2 == 0) goto L_0x009a
            r13.f7922g = r7     // Catch:{ all -> 0x0075 }
            z0.f r14 = new z0.f     // Catch:{ all -> 0x0075 }
            E0.J r0 = r13.f7921f     // Catch:{ all -> 0x0075 }
            x0.g r0 = r0.f823a     // Catch:{ all -> 0x0075 }
            java.util.List r0 = java.util.Collections.singletonList(r0)     // Catch:{ all -> 0x0075 }
            z0.j r1 = r13.f7916a     // Catch:{ all -> 0x0075 }
            r14.<init>(r0, r1, r13)     // Catch:{ all -> 0x0075 }
            r13.f7919d = r14     // Catch:{ all -> 0x0075 }
            E0.J r14 = r13.f7921f
            com.bumptech.glide.load.data.e r14 = r14.f825c
            r14.cleanup()
            return r3
        L_0x009a:
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch:{ all -> 0x0075 }
            if (r2 == 0) goto L_0x00bd
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r2.<init>(r1)     // Catch:{ all -> 0x0075 }
            z0.g r1 = r13.f7922g     // Catch:{ all -> 0x0075 }
            r2.append(r1)     // Catch:{ all -> 0x0075 }
            r2.append(r11)     // Catch:{ all -> 0x0075 }
            r2.append(r14)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly..."
            r2.append(r14)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = r2.toString()     // Catch:{ all -> 0x0075 }
            android.util.Log.d(r0, r14)     // Catch:{ all -> 0x0075 }
        L_0x00bd:
            r14 = r6
            z0.n r6 = r13.f7917b     // Catch:{ all -> 0x00dc }
            E0.J r0 = r13.f7921f     // Catch:{ all -> 0x00dc }
            x0.g r7 = r0.f823a     // Catch:{ all -> 0x00dc }
            java.lang.Object r8 = r14.a()     // Catch:{ all -> 0x00dc }
            E0.J r14 = r13.f7921f     // Catch:{ all -> 0x00dc }
            com.bumptech.glide.load.data.e r9 = r14.f825c     // Catch:{ all -> 0x00dc }
            E0.J r14 = r13.f7921f     // Catch:{ all -> 0x00dc }
            com.bumptech.glide.load.data.e r14 = r14.f825c     // Catch:{ all -> 0x00dc }
            x0.a r10 = r14.b()     // Catch:{ all -> 0x00dc }
            E0.J r14 = r13.f7921f     // Catch:{ all -> 0x00dc }
            x0.g r11 = r14.f823a     // Catch:{ all -> 0x00dc }
            r6.onDataFetcherReady(r7, r8, r9, r10, r11)     // Catch:{ all -> 0x00dc }
            return r5
        L_0x00dc:
            r0 = move-exception
            r14 = r0
            r5 = 1
        L_0x00df:
            if (r5 != 0) goto L_0x00e8
            E0.J r0 = r13.f7921f
            com.bumptech.glide.load.data.e r0 = r0.f825c
            r0.cleanup()
        L_0x00e8:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.M.b(java.lang.Object):boolean");
    }

    public void cancel() {
        J j2 = this.f7921f;
        if (j2 != null) {
            j2.f825c.cancel();
        }
    }

    public void onDataFetcherFailed(C0789g gVar, Exception exc, e eVar, C0783a aVar) {
        this.f7917b.onDataFetcherFailed(gVar, exc, eVar, this.f7921f.f825c.b());
    }

    public void onDataFetcherReady(C0789g gVar, Object obj, e eVar, C0783a aVar, C0789g gVar2) {
        this.f7917b.onDataFetcherReady(gVar, obj, eVar, this.f7921f.f825c.b(), gVar);
    }

    public void reschedule() {
        throw new UnsupportedOperationException();
    }
}
