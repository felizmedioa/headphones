package H0;

import A0.b;
import A0.d;
import A0.l;
import T0.q;
import T0.s;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import x0.C0784b;
import x0.C0788f;
import x0.C0792j;
import x0.k;

/* renamed from: H0.q  reason: case insensitive filesystem */
public final class C0114q {

    /* renamed from: f  reason: collision with root package name */
    public static final C0792j f1076f = C0792j.a(C0784b.f7587c, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* renamed from: g  reason: collision with root package name */
    public static final C0792j f1077g = new C0792j("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", (Object) null, C0792j.f7591e);
    public static final C0792j h;

    /* renamed from: i  reason: collision with root package name */
    public static final C0792j f1078i;

    /* renamed from: j  reason: collision with root package name */
    public static final Set f1079j = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"image/vnd.wap.wbmp", "image/x-ico"})));

    /* renamed from: k  reason: collision with root package name */
    public static final C0112o f1080k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public static final ArrayDeque f1081l = new ArrayDeque(0);

    /* renamed from: a  reason: collision with root package name */
    public final d f1082a;

    /* renamed from: b  reason: collision with root package name */
    public final DisplayMetrics f1083b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1084c;

    /* renamed from: d  reason: collision with root package name */
    public final List f1085d;

    /* renamed from: e  reason: collision with root package name */
    public final C0119w f1086e = C0119w.a();

    /* JADX WARNING: type inference failed for: r0v8, types: [H0.o, java.lang.Object] */
    static {
        C0110m mVar = C0111n.f1069a;
        Boolean bool = Boolean.FALSE;
        h = C0792j.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f1078i = C0792j.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = s.f1748a;
    }

    public C0114q(List<C0788f> list, DisplayMetrics displayMetrics, d dVar, b bVar) {
        this.f1085d = list;
        q.b(displayMetrics, "Argument must not be null");
        this.f1083b = displayMetrics;
        q.b(dVar, "Argument must not be null");
        this.f1082a = dVar;
        q.b(bVar, "Argument must not be null");
        this.f1084c = bVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:19|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        throw r1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap c(H0.A r5, android.graphics.BitmapFactory.Options r6, H0.C0113p r7, A0.d r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto L_0x000c
            r7.onObtainBounds()
            r5.stopGrowingBuffers()
        L_0x000c:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = H0.K.f1041b
            r4.lock()
            android.graphics.Bitmap r5 = r5.a(r6)     // Catch:{ IllegalArgumentException -> 0x001f }
            r4.unlock()
            return r5
        L_0x001f:
            r4 = move-exception
            java.io.IOException r1 = e(r4, r1, r2, r3, r6)     // Catch:{ all -> 0x0046 }
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch:{ all -> 0x0046 }
            if (r2 == 0) goto L_0x0030
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch:{ all -> 0x0046 }
        L_0x0030:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x0045
            r8.put(r0)     // Catch:{ IOException -> 0x0044 }
            r0 = 0
            r6.inBitmap = r0     // Catch:{ IOException -> 0x0044 }
            android.graphics.Bitmap r5 = c(r5, r6, r7, r8)     // Catch:{ IOException -> 0x0044 }
            java.util.concurrent.locks.Lock r6 = H0.K.f1041b
            r6.unlock()
            return r5
        L_0x0044:
            throw r1     // Catch:{ all -> 0x0046 }
        L_0x0045:
            throw r1     // Catch:{ all -> 0x0046 }
        L_0x0046:
            r5 = move-exception
            java.util.concurrent.locks.Lock r6 = H0.K.f1041b
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0114q.c(H0.A, android.graphics.BitmapFactory$Options, H0.p, A0.d):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static IOException e(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + d(options.inBitmap), illegalArgumentException);
    }

    public static void f(BitmapFactory.Options options) {
        g(options);
        ArrayDeque arrayDeque = f1081l;
        synchronized (arrayDeque) {
            arrayDeque.offer(options);
        }
    }

    public static void g(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final C0102e a(A a3, int i2, int i3, k kVar, C0113p pVar) {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        boolean z2;
        k kVar2 = kVar;
        byte[] bArr = (byte[]) ((l) this.f1084c).c(65536, byte[].class);
        synchronized (C0114q.class) {
            ArrayDeque arrayDeque = f1081l;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                g(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        C0784b bVar = (C0784b) kVar2.b(f1076f);
        x0.l lVar = (x0.l) kVar2.b(f1077g);
        C0111n nVar = (C0111n) kVar2.b(C0111n.f1074f);
        boolean booleanValue = ((Boolean) kVar2.b(h)).booleanValue();
        C0792j jVar = f1078i;
        if (kVar2.b(jVar) == null || !((Boolean) kVar2.b(jVar)).booleanValue()) {
            z2 = false;
        } else {
            z2 = true;
        }
        try {
            return C0102e.a(b(a3, options2, nVar, bVar, lVar, z2, i2, i3, booleanValue, pVar), this.f1082a);
        } finally {
            f(options2);
            this.f1084c.put(bArr);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x027d  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0422  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x046e  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x04f5  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01e1  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01e4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap b(H0.A r44, android.graphics.BitmapFactory.Options r45, H0.C0111n r46, x0.C0784b r47, x0.l r48, boolean r49, int r50, int r51, boolean r52, H0.C0113p r53) {
        /*
            r43 = this;
            r1 = r43
            r2 = r44
            r3 = r45
            r0 = r46
            r6 = r50
            r7 = r51
            r8 = r53
            r10 = 1
            int r11 = T0.l.f1736b
            long r11 = android.os.SystemClock.elapsedRealtimeNanos()
            r3.inJustDecodeBounds = r10
            A0.d r13 = r1.f1082a
            c(r2, r3, r8, r13)
            r14 = 0
            r3.inJustDecodeBounds = r14
            int r15 = r3.outWidth
            r16 = 0
            int r14 = r3.outHeight
            int[] r14 = new int[]{r15, r14}
            r15 = r14[r16]
            r14 = r14[r10]
            java.lang.String r9 = r3.outMimeType
            r10 = -1
            if (r15 == r10) goto L_0x0038
            if (r14 != r10) goto L_0x0035
            goto L_0x0038
        L_0x0035:
            r10 = r49
            goto L_0x0039
        L_0x0038:
            r10 = 0
        L_0x0039:
            int r18 = r2.c()
            r19 = r11
            r11 = 90
            switch(r18) {
                case 3: goto L_0x004c;
                case 4: goto L_0x004c;
                case 5: goto L_0x0049;
                case 6: goto L_0x0049;
                case 7: goto L_0x0046;
                case 8: goto L_0x0046;
                default: goto L_0x0044;
            }
        L_0x0044:
            r12 = 0
            goto L_0x0050
        L_0x0046:
            r12 = 270(0x10e, float:3.78E-43)
            goto L_0x0050
        L_0x0049:
            r12 = 90
            goto L_0x0050
        L_0x004c:
            r21 = 180(0xb4, float:2.52E-43)
            r12 = 180(0xb4, float:2.52E-43)
        L_0x0050:
            switch(r18) {
                case 2: goto L_0x0058;
                case 3: goto L_0x0058;
                case 4: goto L_0x0058;
                case 5: goto L_0x0058;
                case 6: goto L_0x0058;
                case 7: goto L_0x0058;
                case 8: goto L_0x0058;
                default: goto L_0x0053;
            }
        L_0x0053:
            r22 = 0
        L_0x0055:
            r21 = r9
            goto L_0x005b
        L_0x0058:
            r22 = 1
            goto L_0x0055
        L_0x005b:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 != r9) goto L_0x006e
            if (r12 == r11) goto L_0x0069
            r11 = 270(0x10e, float:3.78E-43)
            if (r12 != r11) goto L_0x0066
            goto L_0x006b
        L_0x0066:
            r24 = r15
            goto L_0x0072
        L_0x0069:
            r11 = 270(0x10e, float:3.78E-43)
        L_0x006b:
            r24 = r14
            goto L_0x0072
        L_0x006e:
            r11 = 270(0x10e, float:3.78E-43)
            r24 = r6
        L_0x0072:
            if (r7 != r9) goto L_0x007f
            r9 = 90
            if (r12 == r9) goto L_0x007d
            if (r12 != r11) goto L_0x007b
            goto L_0x007d
        L_0x007b:
            r9 = r14
            goto L_0x0080
        L_0x007d:
            r9 = r15
            goto L_0x0080
        L_0x007f:
            r9 = r7
        L_0x0080:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r11 = r2.b()
            java.lang.String r7 = ", target density: "
            r25 = 0
            java.lang.String r6 = ", density: "
            r26 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r5 = "x"
            java.lang.String r4 = "Downsampler"
            r27 = r10
            java.lang.String r10 = "]"
            if (r15 <= 0) goto L_0x0098
            if (r14 > 0) goto L_0x00a2
        L_0x0098:
            r0 = r10
            r12 = r15
            r1 = r24
            r10 = r6
            r6 = r13
            r13 = r14
            r14 = 3
            goto L_0x02cd
        L_0x00a2:
            r1 = 90
            if (r12 == r1) goto L_0x00b6
            r1 = 270(0x10e, float:3.78E-43)
            if (r12 != r1) goto L_0x00ab
            goto L_0x00b6
        L_0x00ab:
            r23 = r6
            r49 = r10
            r6 = r14
            r10 = r15
        L_0x00b1:
            r1 = r24
            r24 = r7
            goto L_0x00bd
        L_0x00b6:
            r23 = r6
            r49 = r10
            r10 = r14
            r6 = r15
            goto L_0x00b1
        L_0x00bd:
            float r7 = r0.b(r10, r6, r1, r9)
            int r28 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r28 <= 0) goto L_0x028e
            r28 = r7
            int r7 = r0.a(r10, r6, r1, r9)
            if (r7 == 0) goto L_0x0286
            r29 = r12
            float r12 = (float) r10
            r30 = r10
            float r10 = r28 * r12
            r32 = r14
            r31 = r15
            double r14 = (double) r10
            r33 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r14 = r14 + r33
            int r10 = (int) r14
            float r14 = (float) r6
            float r15 = r28 * r14
            r49 = r14
            double r14 = (double) r15
            double r14 = r14 + r33
            int r14 = (int) r14
            int r10 = r30 / r10
            int r14 = r6 / r14
            r15 = 1
            if (r7 != r15) goto L_0x00f3
            int r10 = java.lang.Math.max(r10, r14)
            goto L_0x00f7
        L_0x00f3:
            int r10 = java.lang.Math.min(r10, r14)
        L_0x00f7:
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 23
            if (r14 > r15) goto L_0x010b
            java.util.Set r15 = f1079j
            r35 = r6
            java.lang.String r6 = r3.outMimeType
            boolean r6 = r15.contains(r6)
            if (r6 == 0) goto L_0x010d
            r15 = 1
            goto L_0x0121
        L_0x010b:
            r35 = r6
        L_0x010d:
            int r6 = java.lang.Integer.highestOneBit(r10)
            r15 = 1
            int r6 = java.lang.Math.max(r15, r6)
            if (r7 != r15) goto L_0x0120
            float r7 = (float) r6
            float r10 = r26 / r28
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x0120
            int r6 = r6 << r15
        L_0x0120:
            r15 = r6
        L_0x0121:
            r3.inSampleSize = r15
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.JPEG
            if (r11 != r6) goto L_0x0144
            r6 = 8
            int r7 = java.lang.Math.min(r15, r6)
            float r7 = (float) r7
            float r12 = r12 / r7
            double r10 = (double) r12
            double r10 = java.lang.Math.ceil(r10)
            int r10 = (int) r10
            float r14 = r49 / r7
            double r11 = (double) r14
            double r11 = java.lang.Math.ceil(r11)
            int r7 = (int) r11
            int r6 = r15 / 8
            if (r6 <= 0) goto L_0x01aa
            int r10 = r10 / r6
            int r7 = r7 / r6
            goto L_0x01aa
        L_0x0144:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG
            if (r11 == r6) goto L_0x019a
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG_A
            if (r11 != r6) goto L_0x014d
            goto L_0x019a
        L_0x014d:
            boolean r6 = r11.isWebp()
            if (r6 == 0) goto L_0x0175
            r6 = 24
            if (r14 < r6) goto L_0x0164
            float r6 = (float) r15
            float r12 = r12 / r6
            int r10 = java.lang.Math.round(r12)
            float r14 = r49 / r6
            int r7 = java.lang.Math.round(r14)
            goto L_0x01aa
        L_0x0164:
            float r6 = (float) r15
            float r12 = r12 / r6
            double r10 = (double) r12
            double r10 = java.lang.Math.floor(r10)
            int r10 = (int) r10
            float r14 = r49 / r6
            double r6 = (double) r14
            double r6 = java.lang.Math.floor(r6)
        L_0x0173:
            int r7 = (int) r6
            goto L_0x01aa
        L_0x0175:
            int r10 = r30 % r15
            if (r10 != 0) goto L_0x017d
            int r6 = r35 % r15
            if (r6 == 0) goto L_0x017f
        L_0x017d:
            r6 = 1
            goto L_0x0184
        L_0x017f:
            int r10 = r30 / r15
            int r7 = r35 / r15
            goto L_0x01aa
        L_0x0184:
            r3.inJustDecodeBounds = r6
            c(r2, r3, r8, r13)
            r7 = 0
            r3.inJustDecodeBounds = r7
            int r10 = r3.outWidth
            int r11 = r3.outHeight
            int[] r10 = new int[]{r10, r11}
            r11 = r10[r7]
            r7 = r10[r6]
            r10 = r11
            goto L_0x01aa
        L_0x019a:
            float r6 = (float) r15
            float r12 = r12 / r6
            double r10 = (double) r12
            double r10 = java.lang.Math.floor(r10)
            int r10 = (int) r10
            float r14 = r49 / r6
            double r6 = (double) r14
            double r6 = java.lang.Math.floor(r6)
            goto L_0x0173
        L_0x01aa:
            float r0 = r0.b(r10, r7, r1, r9)
            double r11 = (double) r0
            r35 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r11 > r35 ? 1 : (r11 == r35 ? 0 : -1))
            if (r0 > 0) goto L_0x01b8
            r37 = r11
            goto L_0x01ba
        L_0x01b8:
            double r37 = r35 / r11
        L_0x01ba:
            r39 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            double r37 = r37 * r39
            r6 = r13
            long r13 = java.lang.Math.round(r37)
            int r14 = (int) r13
            r37 = r11
            double r11 = (double) r14
            double r11 = r11 * r37
            double r11 = r11 + r33
            int r11 = (int) r11
            float r12 = (float) r11
            float r13 = (float) r14
            float r12 = r12 / r13
            double r12 = (double) r12
            double r12 = r37 / r12
            r41 = r12
            double r11 = (double) r11
            double r12 = r41 * r11
            double r12 = r12 + r33
            int r11 = (int) r12
            r3.inTargetDensity = r11
            if (r0 > 0) goto L_0x01e4
            r35 = r37
            goto L_0x01e6
        L_0x01e4:
            double r35 = r35 / r37
        L_0x01e6:
            double r35 = r35 * r39
            long r11 = java.lang.Math.round(r35)
            int r0 = (int) r11
            r3.inDensity = r0
            int r11 = r3.inTargetDensity
            if (r11 <= 0) goto L_0x01fc
            if (r0 <= 0) goto L_0x01fc
            if (r11 == r0) goto L_0x01fc
            r11 = 1
            r3.inScaled = r11
        L_0x01fa:
            r11 = 2
            goto L_0x0202
        L_0x01fc:
            r11 = 0
            r3.inTargetDensity = r11
            r3.inDensity = r11
            goto L_0x01fa
        L_0x0202:
            boolean r0 = android.util.Log.isLoggable(r4, r11)
            if (r0 == 0) goto L_0x027d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r11 = "Calculate scaling, source: ["
            r0.<init>(r11)
            r12 = r31
            r0.append(r12)
            r0.append(r5)
            r13 = r32
            r0.append(r13)
            java.lang.String r11 = "], degreesToRotate: "
            r0.append(r11)
            r11 = r29
            r0.append(r11)
            java.lang.String r11 = ", target: ["
            r0.append(r11)
            r0.append(r1)
            r0.append(r5)
            r0.append(r9)
            java.lang.String r11 = "], power of two scaled: ["
            r0.append(r11)
            r0.append(r10)
            r0.append(r5)
            r0.append(r7)
            java.lang.String r7 = "], exact scale factor: "
            r0.append(r7)
            r7 = r28
            r0.append(r7)
            java.lang.String r7 = ", power of 2 sample size: "
            r0.append(r7)
            r0.append(r15)
            java.lang.String r7 = ", adjusted scale factor: "
            r0.append(r7)
            r10 = r37
            r0.append(r10)
            r7 = r24
            r0.append(r7)
            int r10 = r3.inTargetDensity
            r0.append(r10)
            r10 = r23
            r0.append(r10)
            int r11 = r3.inDensity
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r4, r0)
        L_0x0279:
            r11 = r43
            goto L_0x02f6
        L_0x027d:
            r10 = r23
            r7 = r24
            r12 = r31
            r13 = r32
            goto L_0x0279
        L_0x0286:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot round with null rounding"
            r0.<init>(r1)
            throw r0
        L_0x028e:
            r13 = r14
            r12 = r15
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Cannot scale with factor: "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r4 = " from: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = ", source: ["
            r3.append(r0)
            r3.append(r12)
            r3.append(r5)
            r3.append(r13)
            java.lang.String r0 = "], target: ["
            r3.append(r0)
            r3.append(r1)
            r3.append(r5)
            r3.append(r9)
            r0 = r49
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x02cd:
            boolean r15 = android.util.Log.isLoggable(r4, r14)
            if (r15 == 0) goto L_0x0279
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Unable to determine dimensions for: "
            r14.<init>(r15)
            r14.append(r11)
            java.lang.String r11 = " with target ["
            r14.append(r11)
            r14.append(r1)
            r14.append(r5)
            r14.append(r9)
            r14.append(r0)
            java.lang.String r0 = r14.toString()
            android.util.Log.d(r4, r0)
            goto L_0x0279
        L_0x02f6:
            H0.w r0 = r11.f1086e
            r15 = r22
            r14 = r27
            boolean r0 = r0.c(r1, r9, r14, r15)
            if (r0 == 0) goto L_0x030c
            android.graphics.Bitmap$Config r14 = android.graphics.Bitmap.Config.HARDWARE
            r3.inPreferredConfig = r14
            r15 = 0
            r3.inMutable = r15
            goto L_0x030d
        L_0x030c:
            r15 = 0
        L_0x030d:
            if (r0 == 0) goto L_0x0313
            r17 = r1
            r15 = 1
            goto L_0x035b
        L_0x0313:
            x0.b r0 = x0.C0784b.f7585a
            r14 = r47
            if (r14 == r0) goto L_0x0354
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = r2.b()     // Catch:{ IOException -> 0x0324 }
            boolean r0 = r0.hasAlpha()     // Catch:{ IOException -> 0x0324 }
            r17 = r1
            goto L_0x0343
        L_0x0324:
            r0 = move-exception
            r15 = 3
            boolean r15 = android.util.Log.isLoggable(r4, r15)
            if (r15 == 0) goto L_0x0340
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r17 = r1
            java.lang.String r1 = "Cannot determine whether the image has alpha or not from header, format "
            r15.<init>(r1)
            r15.append(r14)
            java.lang.String r1 = r15.toString()
            android.util.Log.d(r4, r1, r0)
            goto L_0x0342
        L_0x0340:
            r17 = r1
        L_0x0342:
            r0 = 0
        L_0x0343:
            if (r0 == 0) goto L_0x0348
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            goto L_0x034a
        L_0x0348:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
        L_0x034a:
            r3.inPreferredConfig = r0
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565
            r15 = 1
            if (r0 != r1) goto L_0x035b
            r3.inDither = r15
            goto L_0x035b
        L_0x0354:
            r17 = r1
            r15 = 1
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r3.inPreferredConfig = r0
        L_0x035b:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r12 < 0) goto L_0x036b
            if (r13 < 0) goto L_0x036b
            if (r52 == 0) goto L_0x036b
            r46 = r6
            r24 = r7
            r7 = r17
            goto L_0x03f9
        L_0x036b:
            int r1 = r3.inTargetDensity
            if (r1 <= 0) goto L_0x0377
            int r9 = r3.inDensity
            if (r9 <= 0) goto L_0x0377
            if (r1 == r9) goto L_0x0377
            r9 = 1
            goto L_0x0378
        L_0x0377:
            r9 = 0
        L_0x0378:
            if (r9 == 0) goto L_0x0380
            float r1 = (float) r1
            int r9 = r3.inDensity
            float r9 = (float) r9
            float r1 = r1 / r9
            goto L_0x0382
        L_0x0380:
            r1 = 1065353216(0x3f800000, float:1.0)
        L_0x0382:
            int r9 = r3.inSampleSize
            float r14 = (float) r12
            float r15 = (float) r9
            float r14 = r14 / r15
            r17 = r15
            double r14 = (double) r14
            double r14 = java.lang.Math.ceil(r14)
            int r14 = (int) r14
            float r15 = (float) r13
            float r15 = r15 / r17
            r46 = r6
            r24 = r7
            double r6 = (double) r15
            double r6 = java.lang.Math.ceil(r6)
            int r6 = (int) r6
            float r7 = (float) r14
            float r7 = r7 * r1
            int r7 = java.lang.Math.round(r7)
            float r6 = (float) r6
            float r6 = r6 * r1
            int r6 = java.lang.Math.round(r6)
            r14 = 2
            boolean r15 = android.util.Log.isLoggable(r4, r14)
            if (r15 == 0) goto L_0x03f8
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Calculated target ["
            r14.<init>(r15)
            r14.append(r7)
            r14.append(r5)
            r14.append(r6)
            java.lang.String r15 = "] for source ["
            r14.append(r15)
            r14.append(r12)
            r14.append(r5)
            r14.append(r13)
            java.lang.String r15 = "], sampleSize: "
            r14.append(r15)
            r14.append(r9)
            java.lang.String r9 = ", targetDensity: "
            r14.append(r9)
            int r9 = r3.inTargetDensity
            r14.append(r9)
            r14.append(r10)
            int r9 = r3.inDensity
            r14.append(r9)
            java.lang.String r9 = ", density multiplier: "
            r14.append(r9)
            r14.append(r1)
            java.lang.String r1 = r14.toString()
            android.util.Log.v(r4, r1)
        L_0x03f8:
            r9 = r6
        L_0x03f9:
            r1 = 0
            r6 = 26
            if (r7 <= 0) goto L_0x041e
            if (r9 <= 0) goto L_0x041e
            if (r0 < r6) goto L_0x0410
            android.graphics.Bitmap$Config r14 = r3.inPreferredConfig
            android.graphics.Bitmap$Config r15 = android.graphics.Bitmap.Config.HARDWARE
            if (r14 != r15) goto L_0x040b
            goto L_0x041e
        L_0x040b:
            android.graphics.Bitmap$Config r14 = r3.outConfig
            goto L_0x0411
        L_0x0410:
            r14 = r1
        L_0x0411:
            if (r14 != 0) goto L_0x0415
            android.graphics.Bitmap$Config r14 = r3.inPreferredConfig
        L_0x0415:
            r15 = r46
            android.graphics.Bitmap r7 = r15.b(r7, r9, r14)
            r3.inBitmap = r7
            goto L_0x0420
        L_0x041e:
            r15 = r46
        L_0x0420:
            if (r48 == 0) goto L_0x0460
            r7 = 28
            if (r0 < r7) goto L_0x0454
            x0.l r0 = x0.l.f7597a
            r6 = r48
            if (r6 != r0) goto L_0x043f
            android.graphics.ColorSpace r0 = r3.outColorSpace
            if (r0 == 0) goto L_0x043f
            android.graphics.ColorSpace r0 = r3.outColorSpace
            boolean r0 = r0.isWideGamut()
            if (r0 == 0) goto L_0x043f
            r16 = 1
            goto L_0x0441
        L_0x043f:
            r16 = 0
        L_0x0441:
            if (r16 == 0) goto L_0x0448
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DISPLAY_P3
            goto L_0x044c
        L_0x0448:
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
        L_0x044c:
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            r3.inPreferredColorSpace = r0
            goto L_0x0460
        L_0x0454:
            if (r0 < r6) goto L_0x0460
            android.graphics.ColorSpace.Named unused = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(android.graphics.ColorSpace.Named.SRGB)
            r3.inPreferredColorSpace = r0
        L_0x0460:
            android.graphics.Bitmap r0 = c(r2, r3, r8, r15)
            r8.onDecodeComplete(r15, r0)
            r14 = 2
            boolean r2 = android.util.Log.isLoggable(r4, r14)
            if (r2 == 0) goto L_0x04f3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "Decoded "
            r2.<init>(r6)
            java.lang.String r6 = d(r0)
            r2.append(r6)
            java.lang.String r6 = " from ["
            r2.append(r6)
            r2.append(r12)
            r2.append(r5)
            r2.append(r13)
            java.lang.String r6 = "] "
            r2.append(r6)
            r6 = r21
            r2.append(r6)
            java.lang.String r6 = " with inBitmap "
            r2.append(r6)
            android.graphics.Bitmap r6 = r3.inBitmap
            java.lang.String r6 = d(r6)
            r2.append(r6)
            java.lang.String r6 = " for ["
            r2.append(r6)
            r6 = r50
            r2.append(r6)
            r2.append(r5)
            r7 = r51
            r2.append(r7)
            java.lang.String r5 = "], sample size: "
            r2.append(r5)
            int r5 = r3.inSampleSize
            r2.append(r5)
            r2.append(r10)
            int r5 = r3.inDensity
            r2.append(r5)
            r7 = r24
            r2.append(r7)
            int r3 = r3.inTargetDensity
            r2.append(r3)
            java.lang.String r3 = ", thread: "
            r2.append(r3)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = ", duration: "
            r2.append(r3)
            double r5 = T0.l.a(r19)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            android.util.Log.v(r4, r2)
        L_0x04f3:
            if (r0 == 0) goto L_0x0590
            android.util.DisplayMetrics r1 = r11.f1083b
            int r1 = r1.densityDpi
            r0.setDensity(r1)
            switch(r18) {
                case 2: goto L_0x0502;
                case 3: goto L_0x0502;
                case 4: goto L_0x0502;
                case 5: goto L_0x0502;
                case 6: goto L_0x0502;
                case 7: goto L_0x0502;
                case 8: goto L_0x0502;
                default: goto L_0x04ff;
            }
        L_0x04ff:
            r1 = r0
            goto L_0x0587
        L_0x0502:
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r2 = 1127481344(0x43340000, float:180.0)
            r3 = 1119092736(0x42b40000, float:90.0)
            r4 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            switch(r18) {
                case 2: goto L_0x053a;
                case 3: goto L_0x0536;
                case 4: goto L_0x052d;
                case 5: goto L_0x0524;
                case 6: goto L_0x0520;
                case 7: goto L_0x0517;
                case 8: goto L_0x0513;
                default: goto L_0x0512;
            }
        L_0x0512:
            goto L_0x053f
        L_0x0513:
            r1.setRotate(r4)
            goto L_0x053f
        L_0x0517:
            r1.setRotate(r4)
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.postScale(r5, r4)
            goto L_0x053f
        L_0x0520:
            r1.setRotate(r3)
            goto L_0x053f
        L_0x0524:
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.setRotate(r3)
            r1.postScale(r5, r4)
            goto L_0x053f
        L_0x052d:
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.setRotate(r2)
            r1.postScale(r5, r4)
            goto L_0x053f
        L_0x0536:
            r1.setRotate(r2)
            goto L_0x053f
        L_0x053a:
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.setScale(r5, r4)
        L_0x053f:
            android.graphics.RectF r2 = new android.graphics.RectF
            int r3 = r0.getWidth()
            float r3 = (float) r3
            int r4 = r0.getHeight()
            float r4 = (float) r4
            r5 = 0
            r2.<init>(r5, r5, r3, r4)
            r1.mapRect(r2)
            float r3 = r2.width()
            int r3 = java.lang.Math.round(r3)
            float r4 = r2.height()
            int r4 = java.lang.Math.round(r4)
            android.graphics.Bitmap$Config r5 = r0.getConfig()
            if (r5 == 0) goto L_0x056d
            android.graphics.Bitmap$Config r5 = r0.getConfig()
            goto L_0x056f
        L_0x056d:
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
        L_0x056f:
            android.graphics.Bitmap r3 = r15.c(r3, r4, r5)
            float r4 = r2.left
            float r4 = -r4
            float r2 = r2.top
            float r2 = -r2
            r1.postTranslate(r4, r2)
            boolean r2 = r0.hasAlpha()
            r3.setHasAlpha(r2)
            H0.K.a(r0, r3, r1)
            r1 = r3
        L_0x0587:
            boolean r2 = r0.equals(r1)
            if (r2 != 0) goto L_0x0590
            r15.put(r0)
        L_0x0590:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0114q.b(H0.A, android.graphics.BitmapFactory$Options, H0.n, x0.b, x0.l, boolean, int, int, boolean, H0.p):android.graphics.Bitmap");
    }
}
