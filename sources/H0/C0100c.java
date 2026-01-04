package H0;

import A0.b;
import x0.C0792j;
import x0.k;
import x0.n;

/* renamed from: H0.c  reason: case insensitive filesystem */
public class C0100c implements n {

    /* renamed from: b  reason: collision with root package name */
    public static final C0792j f1057b = C0792j.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* renamed from: c  reason: collision with root package name */
    public static final C0792j f1058c = new C0792j("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", (Object) null, C0792j.f7591e);

    /* renamed from: a  reason: collision with root package name */
    public final b f1059a;

    public C0100c(b bVar) {
        this.f1059a = bVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:16|17|(2:48|49)|50|51) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:50:0x00d3 */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x008b A[Catch:{ all -> 0x006b }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d0 A[SYNTHETIC, Splitter:B:48:0x00d0] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(java.lang.Object r10, java.io.File r11, x0.k r12) {
        /*
            r9 = this;
            z0.I r10 = (z0.C0831I) r10
            java.lang.String r0 = "BitmapEncoder"
            java.lang.String r1 = "Compressed with type: "
            java.lang.Object r10 = r10.get()
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            x0.j r2 = f1058c
            java.lang.Object r3 = r12.b(r2)
            android.graphics.Bitmap$CompressFormat r3 = (android.graphics.Bitmap.CompressFormat) r3
            if (r3 == 0) goto L_0x0017
            goto L_0x0022
        L_0x0017:
            boolean r3 = r10.hasAlpha()
            if (r3 == 0) goto L_0x0020
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.PNG
            goto L_0x0022
        L_0x0020:
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.JPEG
        L_0x0022:
            int r4 = r10.getWidth()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r5 = r10.getHeight()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r6 = "encode: [%dx%d] %s"
            U0.h.beginSectionFormat(r6, r4, r5, r3)
            int r4 = T0.l.f1736b     // Catch:{ all -> 0x006b }
            long r4 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x006b }
            x0.j r6 = f1057b     // Catch:{ all -> 0x006b }
            java.lang.Object r6 = r12.b(r6)     // Catch:{ all -> 0x006b }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x006b }
            int r6 = r6.intValue()     // Catch:{ all -> 0x006b }
            r7 = 0
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0071 }
            r8.<init>(r11)     // Catch:{ IOException -> 0x0071 }
            A0.b r11 = r9.f1059a
            if (r11 == 0) goto L_0x0060
            com.bumptech.glide.load.data.c r7 = new com.bumptech.glide.load.data.c     // Catch:{ IOException -> 0x005d, all -> 0x0059 }
            r7.<init>(r8, r11)     // Catch:{ IOException -> 0x005d, all -> 0x0059 }
            goto L_0x0061
        L_0x0059:
            r10 = move-exception
            r7 = r8
            goto L_0x00ce
        L_0x005d:
            r11 = move-exception
            r7 = r8
            goto L_0x0072
        L_0x0060:
            r7 = r8
        L_0x0061:
            r10.compress(r3, r6, r7)     // Catch:{ IOException -> 0x0071 }
            r7.close()     // Catch:{ IOException -> 0x0071 }
            r7.close()     // Catch:{ IOException -> 0x006d }
            goto L_0x006d
        L_0x006b:
            r10 = move-exception
            goto L_0x00d4
        L_0x006d:
            r11 = 1
            goto L_0x0084
        L_0x006f:
            r10 = move-exception
            goto L_0x00ce
        L_0x0071:
            r11 = move-exception
        L_0x0072:
            r6 = 3
            boolean r6 = android.util.Log.isLoggable(r0, r6)     // Catch:{ all -> 0x006f }
            if (r6 == 0) goto L_0x007e
            java.lang.String r6 = "Failed to encode Bitmap"
            android.util.Log.d(r0, r6, r11)     // Catch:{ all -> 0x006f }
        L_0x007e:
            if (r7 == 0) goto L_0x0083
            r7.close()     // Catch:{ IOException -> 0x0083 }
        L_0x0083:
            r11 = 0
        L_0x0084:
            r6 = 2
            boolean r6 = android.util.Log.isLoggable(r0, r6)     // Catch:{ all -> 0x006b }
            if (r6 == 0) goto L_0x00ca
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x006b }
            r6.<init>(r1)     // Catch:{ all -> 0x006b }
            r6.append(r3)     // Catch:{ all -> 0x006b }
            java.lang.String r1 = " of size "
            r6.append(r1)     // Catch:{ all -> 0x006b }
            int r1 = T0.s.b(r10)     // Catch:{ all -> 0x006b }
            r6.append(r1)     // Catch:{ all -> 0x006b }
            java.lang.String r1 = " in "
            r6.append(r1)     // Catch:{ all -> 0x006b }
            double r3 = T0.l.a(r4)     // Catch:{ all -> 0x006b }
            r6.append(r3)     // Catch:{ all -> 0x006b }
            java.lang.String r1 = ", options format: "
            r6.append(r1)     // Catch:{ all -> 0x006b }
            java.lang.Object r12 = r12.b(r2)     // Catch:{ all -> 0x006b }
            r6.append(r12)     // Catch:{ all -> 0x006b }
            java.lang.String r12 = ", hasAlpha: "
            r6.append(r12)     // Catch:{ all -> 0x006b }
            boolean r10 = r10.hasAlpha()     // Catch:{ all -> 0x006b }
            r6.append(r10)     // Catch:{ all -> 0x006b }
            java.lang.String r10 = r6.toString()     // Catch:{ all -> 0x006b }
            android.util.Log.v(r0, r10)     // Catch:{ all -> 0x006b }
        L_0x00ca:
            U0.h.endSection()
            return r11
        L_0x00ce:
            if (r7 == 0) goto L_0x00d3
            r7.close()     // Catch:{ IOException -> 0x00d3 }
        L_0x00d3:
            throw r10     // Catch:{ all -> 0x006b }
        L_0x00d4:
            U0.h.endSection()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0100c.a(java.lang.Object, java.io.File, x0.k):boolean");
    }

    public final int b(k kVar) {
        return 2;
    }

    @Deprecated
    public C0100c() {
        this.f1059a = null;
    }
}
