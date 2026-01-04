package H0;

import A0.d;
import B0.s;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import x0.C0792j;
import x0.k;
import x0.m;

public final class X implements m {

    /* renamed from: d  reason: collision with root package name */
    public static final C0792j f1046d = new C0792j("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new O());

    /* renamed from: e  reason: collision with root package name */
    public static final C0792j f1047e = new C0792j("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new P());

    /* renamed from: f  reason: collision with root package name */
    public static final s f1048f = new s(3);

    /* renamed from: g  reason: collision with root package name */
    public static final List f1049g = Collections.unmodifiableList(Arrays.asList(new String[]{"TP1A", "TD1A.220804.031"}));

    /* renamed from: a  reason: collision with root package name */
    public final U f1050a;

    /* renamed from: b  reason: collision with root package name */
    public final d f1051b;

    /* renamed from: c  reason: collision with root package name */
    public final s f1052c = f1048f;

    public X(d dVar, U u2) {
        this.f1051b = dVar;
        this.f1050a = u2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final z0.C0831I a(java.lang.Object r11, int r12, int r13, x0.k r14) {
        /*
            r10 = this;
            x0.j r0 = f1046d
            java.lang.Object r0 = r14.b(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r4 = r0.longValue()
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L_0x002d
            r0 = -1
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto L_0x0019
            goto L_0x002d
        L_0x0019:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Requested frame must be non-negative, or DEFAULT_FRAME, given: "
            r12.<init>(r13)
            r12.append(r4)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x002d:
            x0.j r0 = f1047e
            java.lang.Object r0 = r14.b(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L_0x003c
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x003c:
            x0.j r1 = H0.C0111n.f1074f
            java.lang.Object r14 = r14.b(r1)
            H0.n r14 = (H0.C0111n) r14
            if (r14 != 0) goto L_0x0048
            H0.m r14 = H0.C0111n.f1073e
        L_0x0048:
            r9 = r14
            B0.s r14 = r10.f1052c
            r14.getClass()
            android.media.MediaMetadataRetriever r3 = new android.media.MediaMetadataRetriever
            r3.<init>()
            r14 = 29
            H0.U r1 = r10.f1050a     // Catch:{ all -> 0x007b }
            r1.initializeRetriever(r3, r11)     // Catch:{ all -> 0x007b }
            int r6 = r0.intValue()     // Catch:{ all -> 0x007b }
            r1 = r10
            r2 = r11
            r7 = r12
            r8 = r13
            android.graphics.Bitmap r11 = r1.c(r2, r3, r4, r6, r7, r8, r9)     // Catch:{ all -> 0x0078 }
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 < r14) goto L_0x006e
            r3.release()
            goto L_0x0071
        L_0x006e:
            r3.release()
        L_0x0071:
            A0.d r12 = r1.f1051b
            H0.e r11 = H0.C0102e.a(r11, r12)
            return r11
        L_0x0078:
            r0 = move-exception
        L_0x0079:
            r11 = r0
            goto L_0x007e
        L_0x007b:
            r0 = move-exception
            r1 = r10
            goto L_0x0079
        L_0x007e:
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 < r14) goto L_0x0086
            r3.release()
            goto L_0x0089
        L_0x0086:
            r3.release()
        L_0x0089:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.X.a(java.lang.Object, int, int, x0.k):z0.I");
    }

    public final boolean b(Object obj, k kVar) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006d, code lost:
        if (r5 == null) goto L_0x0076;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065 A[Catch:{ all -> 0x006b }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0189 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x018a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap c(java.lang.Object r14, android.media.MediaMetadataRetriever r15, long r16, int r18, int r19, int r20, H0.C0111n r21) {
        /*
            r13 = this;
            r1 = r15
            r2 = r19
            r3 = r20
            r4 = r21
            java.lang.String r0 = android.os.Build.DEVICE
            r7 = 3
            r8 = 0
            java.lang.String r9 = "VideoDecoder"
            if (r0 == 0) goto L_0x0076
            java.lang.String r5 = ".+_cheets|cheets_.+"
            boolean r0 = r0.matches(r5)
            if (r0 == 0) goto L_0x0076
            r0 = 12
            java.lang.String r0 = r15.extractMetadata(r0)     // Catch:{ all -> 0x005d }
            java.lang.String r5 = "video/webm"
            boolean r0 = r5.equals(r0)     // Catch:{ all -> 0x005d }
            if (r0 != 0) goto L_0x0026
            goto L_0x0076
        L_0x0026:
            android.media.MediaExtractor r5 = new android.media.MediaExtractor     // Catch:{ all -> 0x005d }
            r5.<init>()     // Catch:{ all -> 0x005d }
            H0.U r0 = r13.f1050a     // Catch:{ all -> 0x0057 }
            r0.initializeExtractor(r5, r14)     // Catch:{ all -> 0x0057 }
            int r0 = r5.getTrackCount()     // Catch:{ all -> 0x0057 }
            r6 = 0
        L_0x0035:
            if (r6 >= r0) goto L_0x0059
            android.media.MediaFormat r10 = r5.getTrackFormat(r6)     // Catch:{ all -> 0x0057 }
            java.lang.String r11 = "mime"
            java.lang.String r10 = r10.getString(r11)     // Catch:{ all -> 0x0057 }
            java.lang.String r11 = "video/x-vnd.on2.vp8"
            boolean r10 = r11.equals(r10)     // Catch:{ all -> 0x0057 }
            if (r10 != 0) goto L_0x004c
            int r6 = r6 + 1
            goto L_0x0035
        L_0x004c:
            r5.release()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot decode VP8 video on CrOS."
            r0.<init>(r1)
            throw r0
        L_0x0057:
            r0 = move-exception
            goto L_0x005f
        L_0x0059:
            r5.release()
            goto L_0x0076
        L_0x005d:
            r0 = move-exception
            r5 = r8
        L_0x005f:
            boolean r6 = android.util.Log.isLoggable(r9, r7)     // Catch:{ all -> 0x006b }
            if (r6 == 0) goto L_0x006d
            java.lang.String r6 = "Exception trying to extract track info for a webm video on CrOS."
            android.util.Log.d(r9, r6, r0)     // Catch:{ all -> 0x006b }
            goto L_0x006d
        L_0x006b:
            r0 = move-exception
            goto L_0x0070
        L_0x006d:
            if (r5 == 0) goto L_0x0076
            goto L_0x0059
        L_0x0070:
            if (r5 == 0) goto L_0x0075
            r5.release()
        L_0x0075:
            throw r0
        L_0x0076:
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 27
            r10 = 24
            if (r0 < r5) goto L_0x00d7
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r0) goto L_0x00d7
            if (r3 == r0) goto L_0x00d7
            H0.m r0 = H0.C0111n.f1072d
            if (r4 == r0) goto L_0x00d7
            r0 = 18
            java.lang.String r0 = r15.extractMetadata(r0)     // Catch:{ all -> 0x00cb }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ all -> 0x00cb }
            r5 = 19
            java.lang.String r5 = r15.extractMetadata(r5)     // Catch:{ all -> 0x00cb }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ all -> 0x00cb }
            java.lang.String r6 = r15.extractMetadata(r10)     // Catch:{ all -> 0x00cb }
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ all -> 0x00cb }
            r11 = 90
            if (r6 == r11) goto L_0x00ac
            r11 = 270(0x10e, float:3.78E-43)
            if (r6 != r11) goto L_0x00af
        L_0x00ac:
            r12 = r5
            r5 = r0
            r0 = r12
        L_0x00af:
            float r2 = r4.b(r0, r5, r2, r3)     // Catch:{ all -> 0x00cb }
            float r0 = (float) r0     // Catch:{ all -> 0x00cb }
            float r0 = r0 * r2
            int r0 = java.lang.Math.round(r0)     // Catch:{ all -> 0x00cb }
            float r3 = (float) r5     // Catch:{ all -> 0x00cb }
            float r2 = r2 * r3
            int r6 = java.lang.Math.round(r2)     // Catch:{ all -> 0x00cb }
            r2 = r16
            r4 = r18
            r5 = r0
            android.graphics.Bitmap r8 = r1.getScaledFrameAtTime(r2, r4, r5, r6)     // Catch:{ all -> 0x00cb }
            goto L_0x00d7
        L_0x00cb:
            r0 = move-exception
            boolean r2 = android.util.Log.isLoggable(r9, r7)
            if (r2 == 0) goto L_0x00d7
            java.lang.String r2 = "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame"
            android.util.Log.d(r9, r2, r0)
        L_0x00d7:
            if (r8 != 0) goto L_0x00dd
            android.graphics.Bitmap r8 = r15.getFrameAtTime(r16, r18)
        L_0x00dd:
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r2 = "Pixel"
            boolean r0 = r0.startsWith(r2)
            r2 = 33
            if (r0 == 0) goto L_0x0108
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 != r2) goto L_0x0108
            java.util.List r0 = f1049g
            java.util.Iterator r0 = r0.iterator()
        L_0x00f3:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0187
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = android.os.Build.ID
            boolean r2 = r3.startsWith(r2)
            if (r2 == 0) goto L_0x00f3
            goto L_0x0110
        L_0x0108:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r0 < r3) goto L_0x0187
            if (r0 >= r2) goto L_0x0187
        L_0x0110:
            r0 = 36
            java.lang.String r0 = r15.extractMetadata(r0)     // Catch:{ NumberFormatException -> 0x017b }
            r2 = 35
            java.lang.String r2 = r15.extractMetadata(r2)     // Catch:{ NumberFormatException -> 0x017b }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x017b }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x017b }
            r3 = 7
            r4 = 6
            if (r0 == r3) goto L_0x012a
            if (r0 != r4) goto L_0x0187
        L_0x012a:
            if (r2 != r4) goto L_0x0187
            java.lang.String r0 = r15.extractMetadata(r10)     // Catch:{ NumberFormatException -> 0x017b }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x017b }
            int r0 = java.lang.Math.abs(r0)     // Catch:{ NumberFormatException -> 0x017b }
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 != r1) goto L_0x0187
            boolean r0 = android.util.Log.isLoggable(r9, r7)
            if (r0 == 0) goto L_0x0147
            java.lang.String r0 = "Applying HDR 180 deg thumbnail correction"
            android.util.Log.d(r9, r0)
        L_0x0147:
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            int r1 = r8.getWidth()
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            int r3 = r8.getHeight()
            float r3 = (float) r3
            float r3 = r3 / r2
            r2 = 1127481344(0x43340000, float:180.0)
            r0.postRotate(r2, r1, r3)
            int r1 = r8.getWidth()
            int r2 = r8.getHeight()
            r3 = 0
            r4 = 1
            r5 = 0
            r19 = r0
            r17 = r1
            r18 = r2
            r14 = r8
            r15 = 0
            r16 = 0
            r20 = 1
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r14, r15, r16, r17, r18, r19, r20)
            goto L_0x0187
        L_0x017b:
            boolean r0 = android.util.Log.isLoggable(r9, r7)
            if (r0 == 0) goto L_0x0187
            java.lang.String r0 = "Exception trying to extract HDR transfer function or rotation"
            android.util.Log.d(r9, r0)
        L_0x0187:
            if (r8 == 0) goto L_0x018a
            return r8
        L_0x018a:
            H0.W r0 = new H0.W
            java.lang.String r1 = "MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.X.c(java.lang.Object, android.media.MediaMetadataRetriever, long, int, int, int, H0.n):android.graphics.Bitmap");
    }
}
