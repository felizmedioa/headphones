package androidx.emoji2.text;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3041a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ B f3042b;

    public /* synthetic */ z(B b3, int i2) {
        this.f3041a = i2;
        this.f3042b = b3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r3 = r1.c();
        r4 = r3.f1377e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0025, code lost:
        if (r4 != 2) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0027, code lost:
        r5 = r1.f2972d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0029, code lost:
        monitor-enter(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r6 = r1.h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002c, code lost:
        if (r6 == null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002e, code lost:
        r6 = r6.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0036, code lost:
        if (r6 < 0) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0038, code lost:
        r1.d(r3.f1373a, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003d, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0040, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0042, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0046, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0049, code lost:
        if (r4 != 0) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        O.o.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
        r2 = r1.f2971c;
        r4 = r1.f2969a;
        r2.getClass();
        r0 = K.i.f1204a.i(r4, new P.o[]{r3}, 0);
        r2 = K.o.d(r1.f2969a, r3.f1373a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x006a, code lost:
        if (r2 == null) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x006c, code lost:
        if (r0 == null) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        O.o.beginSection("EmojiCompat.MetadataRepo.create");
        r3 = new androidx.emoji2.text.F(r0, com.bumptech.glide.d.T(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        O.o.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        O.o.endSection();
        r0 = r1.f2972d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0084, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        r2 = r1.f2976i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0087, code lost:
        if (r2 == null) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0089, code lost:
        r2.onLoaded(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x008d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x008f, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        r1.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0096, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        O.o.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x009a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00a2, code lost:
        throw new java.lang.RuntimeException("Unable to open file.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00a3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        O.o.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00a7, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00be, code lost:
        throw new java.lang.RuntimeException("fetchFonts result is not OK. (" + r4 + ")");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00c1, code lost:
        monitor-enter(r1.f2972d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        r3 = r1.f2976i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00c4, code lost:
        if (r3 != null) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00c6, code lost:
        r3.onFailed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00ca, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x00cd, code lost:
        r1.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x00d2, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            r0 = 0
            int r1 = r11.f3041a
            switch(r1) {
                case 0: goto L_0x000c;
                default: goto L_0x0006;
            }
        L_0x0006:
            androidx.emoji2.text.B r0 = r11.f3042b
            r0.b()
            return
        L_0x000c:
            androidx.emoji2.text.B r1 = r11.f3042b
            java.lang.String r2 = "fetchFonts result is not OK. ("
            java.lang.Object r3 = r1.f2972d
            monitor-enter(r3)
            androidx.emoji2.text.o r4 = r1.f2976i     // Catch:{ all -> 0x001a }
            if (r4 != 0) goto L_0x001d
            monitor-exit(r3)     // Catch:{ all -> 0x001a }
            goto L_0x00d0
        L_0x001a:
            r0 = move-exception
            goto L_0x00d3
        L_0x001d:
            monitor-exit(r3)     // Catch:{ all -> 0x001a }
            P.o r3 = r1.c()     // Catch:{ all -> 0x0046 }
            int r4 = r3.f1377e     // Catch:{ all -> 0x0046 }
            r5 = 2
            if (r4 != r5) goto L_0x0049
            java.lang.Object r5 = r1.f2972d     // Catch:{ all -> 0x0046 }
            monitor-enter(r5)     // Catch:{ all -> 0x0046 }
            androidx.emoji2.text.y$b r6 = r1.h     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x0042
            long r6 = r6.a()     // Catch:{ all -> 0x0040 }
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0042
            android.net.Uri r0 = r3.f1373a     // Catch:{ all -> 0x0040 }
            r1.d(r0, r6)     // Catch:{ all -> 0x0040 }
            monitor-exit(r5)     // Catch:{ all -> 0x0040 }
            goto L_0x00d0
        L_0x0040:
            r0 = move-exception
            goto L_0x0044
        L_0x0042:
            monitor-exit(r5)     // Catch:{ all -> 0x0040 }
            goto L_0x0049
        L_0x0044:
            monitor-exit(r5)     // Catch:{ all -> 0x0040 }
            throw r0     // Catch:{ all -> 0x0046 }
        L_0x0046:
            r0 = move-exception
            goto L_0x00bf
        L_0x0049:
            if (r4 != 0) goto L_0x00a8
            java.lang.String r2 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
            O.o.beginSection(r2)     // Catch:{ all -> 0x00a3 }
            androidx.emoji2.text.y$a r2 = r1.f2971c     // Catch:{ all -> 0x00a3 }
            android.content.Context r4 = r1.f2969a     // Catch:{ all -> 0x00a3 }
            r2.getClass()     // Catch:{ all -> 0x00a3 }
            r2 = 1
            P.o[] r2 = new P.o[r2]     // Catch:{ all -> 0x00a3 }
            r2[r0] = r3     // Catch:{ all -> 0x00a3 }
            Y1.H r5 = K.i.f1204a     // Catch:{ all -> 0x00a3 }
            android.graphics.Typeface r0 = r5.i(r4, r2, r0)     // Catch:{ all -> 0x00a3 }
            android.content.Context r2 = r1.f2969a     // Catch:{ all -> 0x00a3 }
            android.net.Uri r3 = r3.f1373a     // Catch:{ all -> 0x00a3 }
            java.nio.MappedByteBuffer r2 = K.o.d(r2, r3)     // Catch:{ all -> 0x00a3 }
            if (r2 == 0) goto L_0x009b
            if (r0 == 0) goto L_0x009b
            java.lang.String r3 = "EmojiCompat.MetadataRepo.create"
            O.o.beginSection(r3)     // Catch:{ all -> 0x0096 }
            androidx.emoji2.text.F r3 = new androidx.emoji2.text.F     // Catch:{ all -> 0x0096 }
            c0.d r2 = com.bumptech.glide.d.T(r2)     // Catch:{ all -> 0x0096 }
            r3.<init>(r0, r2)     // Catch:{ all -> 0x0096 }
            O.o.endSection()     // Catch:{ all -> 0x00a3 }
            O.o.endSection()     // Catch:{ all -> 0x0046 }
            java.lang.Object r0 = r1.f2972d     // Catch:{ all -> 0x0046 }
            monitor-enter(r0)     // Catch:{ all -> 0x0046 }
            androidx.emoji2.text.o r2 = r1.f2976i     // Catch:{ all -> 0x008d }
            if (r2 == 0) goto L_0x008f
            r2.onLoaded(r3)     // Catch:{ all -> 0x008d }
            goto L_0x008f
        L_0x008d:
            r2 = move-exception
            goto L_0x0094
        L_0x008f:
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            r1.a()     // Catch:{ all -> 0x0046 }
            goto L_0x00d0
        L_0x0094:
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            throw r2     // Catch:{ all -> 0x0046 }
        L_0x0096:
            r0 = move-exception
            O.o.endSection()     // Catch:{ all -> 0x00a3 }
            throw r0     // Catch:{ all -> 0x00a3 }
        L_0x009b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x00a3 }
            java.lang.String r2 = "Unable to open file."
            r0.<init>(r2)     // Catch:{ all -> 0x00a3 }
            throw r0     // Catch:{ all -> 0x00a3 }
        L_0x00a3:
            r0 = move-exception
            O.o.endSection()     // Catch:{ all -> 0x0046 }
            throw r0     // Catch:{ all -> 0x0046 }
        L_0x00a8:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x0046 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0046 }
            r3.<init>(r2)     // Catch:{ all -> 0x0046 }
            r3.append(r4)     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = ")"
            r3.append(r2)     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0046 }
            r0.<init>(r2)     // Catch:{ all -> 0x0046 }
            throw r0     // Catch:{ all -> 0x0046 }
        L_0x00bf:
            java.lang.Object r2 = r1.f2972d
            monitor-enter(r2)
            androidx.emoji2.text.o r3 = r1.f2976i     // Catch:{ all -> 0x00ca }
            if (r3 == 0) goto L_0x00cc
            r3.onFailed(r0)     // Catch:{ all -> 0x00ca }
            goto L_0x00cc
        L_0x00ca:
            r0 = move-exception
            goto L_0x00d1
        L_0x00cc:
            monitor-exit(r2)     // Catch:{ all -> 0x00ca }
            r1.a()
        L_0x00d0:
            return
        L_0x00d1:
            monitor-exit(r2)     // Catch:{ all -> 0x00ca }
            throw r0
        L_0x00d3:
            monitor-exit(r3)     // Catch:{ all -> 0x001a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.z.run():void");
    }
}
