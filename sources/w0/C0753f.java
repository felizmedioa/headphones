package w0;

import A0.l;
import L0.b;
import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* renamed from: w0.f  reason: case insensitive filesystem */
public class C0753f implements C0749b {

    /* renamed from: a  reason: collision with root package name */
    public int[] f7294a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f7295b;

    /* renamed from: c  reason: collision with root package name */
    public final C0748a f7296c;

    /* renamed from: d  reason: collision with root package name */
    public ByteBuffer f7297d;

    /* renamed from: e  reason: collision with root package name */
    public byte[] f7298e;

    /* renamed from: f  reason: collision with root package name */
    public short[] f7299f;

    /* renamed from: g  reason: collision with root package name */
    public byte[] f7300g;
    public byte[] h;

    /* renamed from: i  reason: collision with root package name */
    public byte[] f7301i;

    /* renamed from: j  reason: collision with root package name */
    public int[] f7302j;

    /* renamed from: k  reason: collision with root package name */
    public int f7303k;

    /* renamed from: l  reason: collision with root package name */
    public C0751d f7304l;

    /* renamed from: m  reason: collision with root package name */
    public Bitmap f7305m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f7306n;

    /* renamed from: o  reason: collision with root package name */
    public int f7307o;

    /* renamed from: p  reason: collision with root package name */
    public int f7308p;

    /* renamed from: q  reason: collision with root package name */
    public int f7309q;

    /* renamed from: r  reason: collision with root package name */
    public int f7310r;

    /* renamed from: s  reason: collision with root package name */
    public Boolean f7311s;

    /* renamed from: t  reason: collision with root package name */
    public Bitmap.Config f7312t;

    public C0753f(C0748a aVar, C0751d dVar, ByteBuffer byteBuffer) {
        this(aVar, dVar, byteBuffer, 1);
    }

    public final Bitmap a() {
        Bitmap.Config config;
        Boolean bool = this.f7311s;
        if (bool == null || bool.booleanValue()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = this.f7312t;
        }
        Bitmap b3 = ((b) this.f7296c).f1255a.b(this.f7310r, this.f7309q, config);
        b3.setHasAlpha(true);
        return b3;
    }

    public void advance() {
        this.f7303k = (this.f7303k + 1) % this.f7304l.f7281c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00f3, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045 A[Catch:{ all -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00df A[Catch:{ all -> 0x0014 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.Bitmap b() {
        /*
            r9 = this;
            java.lang.String r0 = "Unable to decode frame, status="
            java.lang.String r1 = "No valid color table found for frame #"
            java.lang.String r2 = "Unable to decode frame, frameCount="
            monitor-enter(r9)
            w0.d r3 = r9.f7304l     // Catch:{ all -> 0x0014 }
            int r3 = r3.f7281c     // Catch:{ all -> 0x0014 }
            r4 = 3
            r5 = 1
            if (r3 <= 0) goto L_0x0017
            int r3 = r9.f7303k     // Catch:{ all -> 0x0014 }
            if (r3 >= 0) goto L_0x0040
            goto L_0x0017
        L_0x0014:
            r0 = move-exception
            goto L_0x00f4
        L_0x0017:
            java.lang.String r3 = "f"
            boolean r3 = android.util.Log.isLoggable(r3, r4)     // Catch:{ all -> 0x0014 }
            if (r3 == 0) goto L_0x003e
            java.lang.String r3 = "f"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r6.<init>(r2)     // Catch:{ all -> 0x0014 }
            w0.d r2 = r9.f7304l     // Catch:{ all -> 0x0014 }
            int r2 = r2.f7281c     // Catch:{ all -> 0x0014 }
            r6.append(r2)     // Catch:{ all -> 0x0014 }
            java.lang.String r2 = ", framePointer="
            r6.append(r2)     // Catch:{ all -> 0x0014 }
            int r2 = r9.f7303k     // Catch:{ all -> 0x0014 }
            r6.append(r2)     // Catch:{ all -> 0x0014 }
            java.lang.String r2 = r6.toString()     // Catch:{ all -> 0x0014 }
            android.util.Log.d(r3, r2)     // Catch:{ all -> 0x0014 }
        L_0x003e:
            r9.f7307o = r5     // Catch:{ all -> 0x0014 }
        L_0x0040:
            int r2 = r9.f7307o     // Catch:{ all -> 0x0014 }
            r3 = 0
            if (r2 == r5) goto L_0x00d7
            r6 = 2
            if (r2 != r6) goto L_0x004a
            goto L_0x00d7
        L_0x004a:
            r0 = 0
            r9.f7307o = r0     // Catch:{ all -> 0x0014 }
            byte[] r2 = r9.f7298e     // Catch:{ all -> 0x0014 }
            if (r2 != 0) goto L_0x006a
            w0.a r2 = r9.f7296c     // Catch:{ all -> 0x0014 }
            L0.b r2 = (L0.b) r2     // Catch:{ all -> 0x0014 }
            A0.b r2 = r2.f1256b     // Catch:{ all -> 0x0014 }
            r7 = 255(0xff, float:3.57E-43)
            if (r2 != 0) goto L_0x005e
            byte[] r2 = new byte[r7]     // Catch:{ all -> 0x0014 }
            goto L_0x0068
        L_0x005e:
            java.lang.Class<byte[]> r8 = byte[].class
            A0.l r2 = (A0.l) r2     // Catch:{ all -> 0x0014 }
            java.lang.Object r2 = r2.c(r7, r8)     // Catch:{ all -> 0x0014 }
            byte[] r2 = (byte[]) r2     // Catch:{ all -> 0x0014 }
        L_0x0068:
            r9.f7298e = r2     // Catch:{ all -> 0x0014 }
        L_0x006a:
            w0.d r2 = r9.f7304l     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r2 = r2.f7283e     // Catch:{ all -> 0x0014 }
            int r7 = r9.f7303k     // Catch:{ all -> 0x0014 }
            java.lang.Object r2 = r2.get(r7)     // Catch:{ all -> 0x0014 }
            w0.c r2 = (w0.C0750c) r2     // Catch:{ all -> 0x0014 }
            int r7 = r9.f7303k     // Catch:{ all -> 0x0014 }
            int r7 = r7 - r5
            if (r7 < 0) goto L_0x0086
            w0.d r8 = r9.f7304l     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r8 = r8.f7283e     // Catch:{ all -> 0x0014 }
            java.lang.Object r7 = r8.get(r7)     // Catch:{ all -> 0x0014 }
            w0.c r7 = (w0.C0750c) r7     // Catch:{ all -> 0x0014 }
            goto L_0x0087
        L_0x0086:
            r7 = r3
        L_0x0087:
            int[] r8 = r2.f7278k     // Catch:{ all -> 0x0014 }
            if (r8 == 0) goto L_0x008c
            goto L_0x0090
        L_0x008c:
            w0.d r8 = r9.f7304l     // Catch:{ all -> 0x0014 }
            int[] r8 = r8.f7279a     // Catch:{ all -> 0x0014 }
        L_0x0090:
            r9.f7294a = r8     // Catch:{ all -> 0x0014 }
            if (r8 != 0) goto L_0x00b3
            java.lang.String r0 = "f"
            boolean r0 = android.util.Log.isLoggable(r0, r4)     // Catch:{ all -> 0x0014 }
            if (r0 == 0) goto L_0x00af
            java.lang.String r0 = "f"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r2.<init>(r1)     // Catch:{ all -> 0x0014 }
            int r1 = r9.f7303k     // Catch:{ all -> 0x0014 }
            r2.append(r1)     // Catch:{ all -> 0x0014 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0014 }
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x0014 }
        L_0x00af:
            r9.f7307o = r5     // Catch:{ all -> 0x0014 }
            monitor-exit(r9)
            return r3
        L_0x00b3:
            boolean r1 = r2.f7274f     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x00d1
            int[] r1 = r9.f7295b     // Catch:{ all -> 0x0014 }
            int r3 = r8.length     // Catch:{ all -> 0x0014 }
            java.lang.System.arraycopy(r8, r0, r1, r0, r3)     // Catch:{ all -> 0x0014 }
            int[] r1 = r9.f7295b     // Catch:{ all -> 0x0014 }
            r9.f7294a = r1     // Catch:{ all -> 0x0014 }
            int r3 = r2.h     // Catch:{ all -> 0x0014 }
            r1[r3] = r0     // Catch:{ all -> 0x0014 }
            int r0 = r2.f7275g     // Catch:{ all -> 0x0014 }
            if (r0 != r6) goto L_0x00d1
            int r0 = r9.f7303k     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x00d1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0014 }
            r9.f7311s = r0     // Catch:{ all -> 0x0014 }
        L_0x00d1:
            android.graphics.Bitmap r0 = r9.c(r2, r7)     // Catch:{ all -> 0x0014 }
            monitor-exit(r9)
            return r0
        L_0x00d7:
            java.lang.String r1 = "f"
            boolean r1 = android.util.Log.isLoggable(r1, r4)     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x00f2
            java.lang.String r1 = "f"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r2.<init>(r0)     // Catch:{ all -> 0x0014 }
            int r0 = r9.f7307o     // Catch:{ all -> 0x0014 }
            r2.append(r0)     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0014 }
            android.util.Log.d(r1, r0)     // Catch:{ all -> 0x0014 }
        L_0x00f2:
            monitor-exit(r9)
            return r3
        L_0x00f4:
            monitor-exit(r9)     // Catch:{ all -> 0x0014 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.C0753f.b():android.graphics.Bitmap");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v8, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0041, code lost:
        if (r4.f7287j == r1.h) goto L_0x0043;
     */
    /* JADX WARNING: Incorrect type for immutable var: ssa=short, code=int, for r6v18, types: [short] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap c(w0.C0750c r36, w0.C0750c r37) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            int[] r3 = r0.f7302j
            w0.a r10 = r0.f7296c
            r11 = 0
            if (r2 != 0) goto L_0x001a
            android.graphics.Bitmap r4 = r0.f7305m
            if (r4 == 0) goto L_0x0014
            r10.release((android.graphics.Bitmap) r4)
        L_0x0014:
            r4 = 0
            r0.f7305m = r4
            java.util.Arrays.fill(r3, r11)
        L_0x001a:
            r12 = 3
            if (r2 == 0) goto L_0x0028
            int r4 = r2.f7275g
            if (r4 != r12) goto L_0x0028
            android.graphics.Bitmap r4 = r0.f7305m
            if (r4 != 0) goto L_0x0028
            java.util.Arrays.fill(r3, r11)
        L_0x0028:
            r13 = 2
            if (r2 == 0) goto L_0x006a
            int r4 = r2.f7275g
            if (r4 <= 0) goto L_0x006a
            if (r4 != r13) goto L_0x006c
            boolean r4 = r1.f7274f
            if (r4 != 0) goto L_0x0043
            w0.d r4 = r0.f7304l
            int r5 = r4.f7288k
            int[] r6 = r1.f7278k
            if (r6 == 0) goto L_0x0044
            int r4 = r4.f7287j
            int r6 = r1.h
            if (r4 != r6) goto L_0x0044
        L_0x0043:
            r5 = 0
        L_0x0044:
            int r4 = r2.f7272d
            int r6 = r0.f7308p
            int r4 = r4 / r6
            int r7 = r2.f7270b
            int r7 = r7 / r6
            int r8 = r2.f7271c
            int r8 = r8 / r6
            int r2 = r2.f7269a
            int r2 = r2 / r6
            int r6 = r0.f7310r
            int r7 = r7 * r6
            int r7 = r7 + r2
            int r4 = r4 * r6
            int r4 = r4 + r7
        L_0x005a:
            if (r7 >= r4) goto L_0x006a
            int r2 = r7 + r8
            r6 = r7
        L_0x005f:
            if (r6 >= r2) goto L_0x0066
            r3[r6] = r5
            int r6 = r6 + 1
            goto L_0x005f
        L_0x0066:
            int r2 = r0.f7310r
            int r7 = r7 + r2
            goto L_0x005a
        L_0x006a:
            r2 = r3
            goto L_0x007e
        L_0x006c:
            if (r4 != r12) goto L_0x006a
            android.graphics.Bitmap r2 = r0.f7305m
            if (r2 == 0) goto L_0x006a
            int r5 = r0.f7310r
            int r9 = r0.f7309q
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = r5
            r2.getPixels(r3, r4, r5, r6, r7, r8, r9)
            goto L_0x006a
        L_0x007e:
            java.nio.ByteBuffer r3 = r0.f7297d
            int r4 = r1.f7277j
            r3.position(r4)
            int r3 = r1.f7271c
            int r4 = r1.f7272d
            int r3 = r3 * r4
            byte[] r4 = r0.f7301i
            if (r4 == 0) goto L_0x0092
            int r4 = r4.length
            if (r4 >= r3) goto L_0x00a7
        L_0x0092:
            L0.b r10 = (L0.b) r10
            A0.b r4 = r10.f1256b
            if (r4 != 0) goto L_0x009b
            byte[] r4 = new byte[r3]
            goto L_0x00a5
        L_0x009b:
            java.lang.Class<byte[]> r5 = byte[].class
            A0.l r4 = (A0.l) r4
            java.lang.Object r4 = r4.c(r3, r5)
            byte[] r4 = (byte[]) r4
        L_0x00a5:
            r0.f7301i = r4
        L_0x00a7:
            byte[] r4 = r0.f7301i
            short[] r5 = r0.f7299f
            r6 = 4096(0x1000, float:5.74E-42)
            if (r5 != 0) goto L_0x00b3
            short[] r5 = new short[r6]
            r0.f7299f = r5
        L_0x00b3:
            short[] r5 = r0.f7299f
            byte[] r7 = r0.f7300g
            if (r7 != 0) goto L_0x00bd
            byte[] r7 = new byte[r6]
            r0.f7300g = r7
        L_0x00bd:
            byte[] r7 = r0.f7300g
            byte[] r8 = r0.h
            if (r8 != 0) goto L_0x00c9
            r8 = 4097(0x1001, float:5.741E-42)
            byte[] r8 = new byte[r8]
            r0.h = r8
        L_0x00c9:
            byte[] r8 = r0.h
            java.nio.ByteBuffer r9 = r0.f7297d
            byte r9 = r9.get()
            r9 = r9 & 255(0xff, float:3.57E-43)
            r10 = 1
            int r14 = r10 << r9
            int r15 = r14 + 1
            int r16 = r14 + 2
            int r9 = r9 + r10
            int r17 = r10 << r9
            int r17 = r17 + -1
            r13 = 0
        L_0x00e0:
            if (r13 >= r14) goto L_0x00ed
            r5[r13] = r11
            r37 = 1
            byte r10 = (byte) r13
            r7[r13] = r10
            int r13 = r13 + 1
            r10 = 1
            goto L_0x00e0
        L_0x00ed:
            r37 = 1
            byte[] r10 = r0.f7298e
            r26 = r9
            r24 = r16
            r25 = r17
            r6 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r27 = -1
            r28 = 0
            r29 = 0
        L_0x0108:
            r30 = 8
            if (r6 >= r3) goto L_0x01f3
            if (r19 != 0) goto L_0x0142
            r31 = -1
            java.nio.ByteBuffer r13 = r0.f7297d
            byte r13 = r13.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            if (r13 > 0) goto L_0x011f
            r32 = r2
            r33 = r5
            goto L_0x0133
        L_0x011f:
            java.nio.ByteBuffer r12 = r0.f7297d
            byte[] r11 = r0.f7298e
            r32 = r2
            int r2 = r12.remaining()
            int r2 = java.lang.Math.min(r13, r2)
            r33 = r5
            r5 = 0
            r12.get(r11, r5, r2)
        L_0x0133:
            if (r13 > 0) goto L_0x013d
            r2 = 3
            r0.f7307o = r2
        L_0x0138:
            r11 = r23
            r5 = 0
            goto L_0x01f7
        L_0x013d:
            r19 = r13
            r20 = 0
            goto L_0x0148
        L_0x0142:
            r32 = r2
            r33 = r5
            r31 = -1
        L_0x0148:
            byte r2 = r10[r20]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r21
            int r22 = r22 + r2
            int r21 = r21 + 8
            int r20 = r20 + 1
            int r19 = r19 + -1
            r2 = r21
            r5 = r24
            r11 = r26
            r12 = r27
            r13 = r28
        L_0x0160:
            r21 = r2
            if (r2 < r11) goto L_0x01e1
            r2 = r22 & r25
            int r22 = r22 >> r11
            int r21 = r21 - r11
            if (r2 != r14) goto L_0x0175
            r11 = r9
            r5 = r16
            r25 = r17
            r2 = r21
            r12 = -1
            goto L_0x0160
        L_0x0175:
            if (r2 != r15) goto L_0x0186
            r24 = r5
            r26 = r11
            r27 = r12
            r28 = r13
            r2 = r32
            r5 = r33
            r11 = 0
            r12 = 3
            goto L_0x0108
        L_0x0186:
            r24 = r6
            r6 = -1
            if (r12 != r6) goto L_0x019a
            byte r6 = r7[r2]
            r4[r23] = r6
            int r23 = r23 + 1
            int r6 = r24 + 1
            r12 = r2
            r13 = r12
            r2 = r21
        L_0x0197:
            r31 = -1
            goto L_0x0160
        L_0x019a:
            if (r2 < r5) goto L_0x01a3
            byte r6 = (byte) r13
            r8[r29] = r6
            int r29 = r29 + 1
            r6 = r12
            goto L_0x01a4
        L_0x01a3:
            r6 = r2
        L_0x01a4:
            if (r6 < r14) goto L_0x01af
            byte r13 = r7[r6]
            r8[r29] = r13
            int r29 = r29 + 1
            short r6 = r33[r6]
            goto L_0x01a4
        L_0x01af:
            byte r6 = r7[r6]
            r13 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r13
            r4[r23] = r6
        L_0x01b6:
            int r23 = r23 + 1
            int r24 = r24 + 1
            if (r29 <= 0) goto L_0x01c3
            int r29 = r29 + -1
            byte r26 = r8[r29]
            r4[r23] = r26
            goto L_0x01b6
        L_0x01c3:
            r26 = r2
            r2 = 4096(0x1000, float:5.74E-42)
            if (r5 >= r2) goto L_0x01da
            short r12 = (short) r12
            r33[r5] = r12
            r7[r5] = r6
            int r5 = r5 + 1
            r6 = r5 & r25
            if (r6 != 0) goto L_0x01da
            if (r5 >= r2) goto L_0x01da
            int r11 = r11 + 1
            int r25 = r25 + r5
        L_0x01da:
            r2 = r21
            r6 = r24
            r12 = r26
            goto L_0x0197
        L_0x01e1:
            r24 = r6
            r26 = r11
            r27 = r12
            r28 = r13
            r2 = r32
            r11 = 0
            r12 = 3
            r24 = r5
            r5 = r33
            goto L_0x0108
        L_0x01f3:
            r32 = r2
            goto L_0x0138
        L_0x01f7:
            java.util.Arrays.fill(r4, r11, r3, r5)
            boolean r2 = r1.f7273e
            if (r2 != 0) goto L_0x0273
            int r2 = r0.f7308p
            r3 = 1
            if (r2 == r3) goto L_0x0205
            goto L_0x0273
        L_0x0205:
            int[] r2 = r0.f7302j
            int r3 = r1.f7272d
            int r4 = r1.f7270b
            int r6 = r1.f7271c
            int r7 = r1.f7269a
            int r8 = r0.f7303k
            if (r8 != 0) goto L_0x0215
            r8 = 1
            goto L_0x0216
        L_0x0215:
            r8 = 0
        L_0x0216:
            int r9 = r0.f7310r
            byte[] r10 = r0.f7301i
            int[] r11 = r0.f7294a
            r12 = 0
            r13 = -1
        L_0x021e:
            if (r12 >= r3) goto L_0x0255
            int r14 = r12 + r4
            int r14 = r14 * r9
            int r15 = r14 + r7
            int r5 = r15 + r6
            int r14 = r14 + r9
            if (r14 >= r5) goto L_0x022c
            r5 = r14
        L_0x022c:
            int r14 = r1.f7271c
            int r14 = r14 * r12
        L_0x0230:
            if (r15 >= r5) goto L_0x024d
            r16 = r2
            byte r2 = r10[r14]
            r17 = r3
            r3 = r2 & 255(0xff, float:3.57E-43)
            if (r3 == r13) goto L_0x0244
            r3 = r11[r3]
            if (r3 == 0) goto L_0x0243
            r16[r15] = r3
            goto L_0x0244
        L_0x0243:
            r13 = r2
        L_0x0244:
            int r14 = r14 + 1
            int r15 = r15 + 1
            r2 = r16
            r3 = r17
            goto L_0x0230
        L_0x024d:
            r16 = r2
            r17 = r3
            int r12 = r12 + 1
            r5 = 0
            goto L_0x021e
        L_0x0255:
            java.lang.Boolean r2 = r0.f7311s
            if (r2 == 0) goto L_0x025f
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x0268
        L_0x025f:
            java.lang.Boolean r2 = r0.f7311s
            if (r2 != 0) goto L_0x026a
            if (r8 == 0) goto L_0x026a
            r6 = -1
            if (r13 == r6) goto L_0x026a
        L_0x0268:
            r11 = 1
            goto L_0x026b
        L_0x026a:
            r11 = 0
        L_0x026b:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r0.f7311s = r2
            goto L_0x03e5
        L_0x0273:
            int[] r2 = r0.f7302j
            int r3 = r1.f7272d
            int r4 = r0.f7308p
            int r3 = r3 / r4
            int r5 = r1.f7270b
            int r5 = r5 / r4
            int r6 = r1.f7271c
            int r6 = r6 / r4
            int r7 = r1.f7269a
            int r7 = r7 / r4
            int r8 = r0.f7303k
            if (r8 != 0) goto L_0x0289
            r8 = 1
            goto L_0x028a
        L_0x0289:
            r8 = 0
        L_0x028a:
            int r9 = r0.f7310r
            int r10 = r0.f7309q
            byte[] r11 = r0.f7301i
            int[] r12 = r0.f7294a
            java.lang.Boolean r13 = r0.f7311s
            r16 = r13
            r13 = 0
            r14 = 1
            r15 = 0
            r17 = 8
        L_0x029b:
            if (r15 >= r3) goto L_0x03d3
            r18 = r2
            boolean r2 = r1.f7273e
            if (r2 == 0) goto L_0x02bf
            if (r13 < r3) goto L_0x02bc
            int r14 = r14 + 1
            r2 = 2
            if (r14 == r2) goto L_0x02ba
            r2 = 3
            if (r14 == r2) goto L_0x02b5
            r2 = 4
            if (r14 == r2) goto L_0x02b1
            goto L_0x02bc
        L_0x02b1:
            r13 = 1
            r17 = 2
            goto L_0x02bc
        L_0x02b5:
            r2 = 4
            r13 = 2
            r17 = 4
            goto L_0x02bc
        L_0x02ba:
            r2 = 4
            r13 = 4
        L_0x02bc:
            int r2 = r13 + r17
            goto L_0x02c1
        L_0x02bf:
            r2 = r13
            r13 = r15
        L_0x02c1:
            int r13 = r13 + r5
            r19 = r2
            r2 = 1
            if (r4 != r2) goto L_0x02c9
            r2 = 1
            goto L_0x02ca
        L_0x02c9:
            r2 = 0
        L_0x02ca:
            if (r13 >= r10) goto L_0x03c1
            int r13 = r13 * r9
            int r20 = r13 + r7
            r21 = r2
            int r2 = r20 + r6
            int r13 = r13 + r9
            if (r13 >= r2) goto L_0x02d8
            r2 = r13
        L_0x02d8:
            int r13 = r15 * r4
            r22 = r3
            int r3 = r1.f7271c
            int r13 = r13 * r3
            if (r21 == 0) goto L_0x0305
            r3 = r20
        L_0x02e4:
            if (r3 >= r2) goto L_0x02ff
            r20 = r3
            byte r3 = r11[r13]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r3 = r12[r3]
            if (r3 == 0) goto L_0x02f3
            r18[r20] = r3
            goto L_0x02fb
        L_0x02f3:
            if (r8 == 0) goto L_0x02fb
            if (r16 != 0) goto L_0x02fb
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r16 = r3
        L_0x02fb:
            int r13 = r13 + r4
            int r3 = r20 + 1
            goto L_0x02e4
        L_0x02ff:
            r20 = r4
        L_0x0301:
            r31 = r5
            goto L_0x03c5
        L_0x0305:
            int r3 = r2 - r20
            int r3 = r3 * r4
            int r3 = r3 + r13
            r34 = r20
            r20 = r4
            r4 = r34
        L_0x0310:
            if (r4 >= r2) goto L_0x0301
            r21 = r2
            int r2 = r1.f7271c
            r28 = r2
            r29 = r4
            r2 = r13
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
        L_0x0325:
            int r4 = r0.f7308p
            int r4 = r4 + r13
            if (r2 >= r4) goto L_0x035a
            byte[] r4 = r0.f7301i
            r31 = r5
            int r5 = r4.length
            if (r2 >= r5) goto L_0x035c
            if (r2 >= r3) goto L_0x035c
            byte r4 = r4[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int[] r5 = r0.f7294a
            r4 = r5[r4]
            if (r4 == 0) goto L_0x0355
            int r5 = r4 >> 24
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r23 = r23 + r5
            int r5 = r4 >> 16
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r5
            int r5 = r4 >> 8
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r5
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r4
            int r27 = r27 + 1
        L_0x0355:
            int r2 = r2 + 1
            r5 = r31
            goto L_0x0325
        L_0x035a:
            r31 = r5
        L_0x035c:
            int r2 = r13 + r28
            r4 = r2
        L_0x035f:
            int r5 = r0.f7308p
            int r5 = r5 + r2
            if (r4 >= r5) goto L_0x0394
            byte[] r5 = r0.f7301i
            r28 = r2
            int r2 = r5.length
            if (r4 >= r2) goto L_0x0394
            if (r4 >= r3) goto L_0x0394
            byte r2 = r5[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int[] r5 = r0.f7294a
            r2 = r5[r2]
            if (r2 == 0) goto L_0x038f
            int r5 = r2 >> 24
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r23 = r23 + r5
            int r5 = r2 >> 16
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r5
            int r5 = r2 >> 8
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r5
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r2
            int r27 = r27 + 1
        L_0x038f:
            int r4 = r4 + 1
            r2 = r28
            goto L_0x035f
        L_0x0394:
            if (r27 != 0) goto L_0x0398
            r5 = 0
            goto L_0x03aa
        L_0x0398:
            int r23 = r23 / r27
            int r2 = r23 << 24
            int r24 = r24 / r27
            int r4 = r24 << 16
            r2 = r2 | r4
            int r25 = r25 / r27
            int r4 = r25 << 8
            r2 = r2 | r4
            int r26 = r26 / r27
            r5 = r2 | r26
        L_0x03aa:
            if (r5 == 0) goto L_0x03af
            r18[r29] = r5
            goto L_0x03b7
        L_0x03af:
            if (r8 == 0) goto L_0x03b7
            if (r16 != 0) goto L_0x03b7
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r16 = r2
        L_0x03b7:
            int r13 = r13 + r20
            int r4 = r29 + 1
            r2 = r21
            r5 = r31
            goto L_0x0310
        L_0x03c1:
            r22 = r3
            goto L_0x02ff
        L_0x03c5:
            int r15 = r15 + 1
            r2 = r18
            r13 = r19
            r4 = r20
            r3 = r22
            r5 = r31
            goto L_0x029b
        L_0x03d3:
            java.lang.Boolean r2 = r0.f7311s
            if (r2 != 0) goto L_0x03e5
            if (r16 != 0) goto L_0x03db
            r11 = 0
            goto L_0x03df
        L_0x03db:
            boolean r11 = r16.booleanValue()
        L_0x03df:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r0.f7311s = r2
        L_0x03e5:
            boolean r2 = r0.f7306n
            if (r2 == 0) goto L_0x03f1
            int r1 = r1.f7275g
            if (r1 == 0) goto L_0x03f4
            r2 = 1
            if (r1 != r2) goto L_0x03f1
            goto L_0x03f4
        L_0x03f1:
            r2 = r32
            goto L_0x040d
        L_0x03f4:
            android.graphics.Bitmap r1 = r0.f7305m
            if (r1 != 0) goto L_0x03fe
            android.graphics.Bitmap r1 = r0.a()
            r0.f7305m = r1
        L_0x03fe:
            android.graphics.Bitmap r1 = r0.f7305m
            int r4 = r0.f7310r
            int r8 = r0.f7309q
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = r4
            r2 = r32
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
        L_0x040d:
            android.graphics.Bitmap r1 = r0.a()
            int r4 = r0.f7310r
            int r8 = r0.f7309q
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = r4
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.C0753f.c(w0.c, w0.c):android.graphics.Bitmap");
    }

    public void clear() {
        this.f7304l = null;
        byte[] bArr = this.f7301i;
        C0748a aVar = this.f7296c;
        if (bArr != null) {
            aVar.release(bArr);
        }
        int[] iArr = this.f7302j;
        if (iArr != null) {
            aVar.release(iArr);
        }
        Bitmap bitmap = this.f7305m;
        if (bitmap != null) {
            aVar.release(bitmap);
        }
        this.f7305m = null;
        this.f7297d = null;
        this.f7311s = null;
        byte[] bArr2 = this.f7298e;
        if (bArr2 != null) {
            aVar.release(bArr2);
        }
    }

    public void resetFrameIndex() {
        this.f7303k = -1;
    }

    public synchronized void setData(C0751d dVar, byte[] bArr) {
        setData(dVar, ByteBuffer.wrap(bArr));
    }

    public void setDefaultBitmapConfig(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f7312t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    public C0753f(C0748a aVar, C0751d dVar, ByteBuffer byteBuffer, int i2) {
        this(aVar);
        setData(dVar, byteBuffer, i2);
    }

    public synchronized void setData(C0751d dVar, ByteBuffer byteBuffer) {
        setData(dVar, byteBuffer, 1);
    }

    public C0753f(C0748a aVar) {
        this.f7295b = new int[256];
        this.f7312t = Bitmap.Config.ARGB_8888;
        this.f7296c = aVar;
        this.f7304l = new C0751d();
    }

    public synchronized void setData(C0751d dVar, ByteBuffer byteBuffer, int i2) {
        byte[] bArr;
        int[] iArr;
        if (i2 > 0) {
            try {
                int highestOneBit = Integer.highestOneBit(i2);
                this.f7307o = 0;
                this.f7304l = dVar;
                this.f7303k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f7297d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.f7297d.order(ByteOrder.LITTLE_ENDIAN);
                this.f7306n = false;
                Iterator it = dVar.f7283e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((C0750c) it.next()).f7275g == 3) {
                            this.f7306n = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.f7308p = highestOneBit;
                int i3 = dVar.f7284f;
                this.f7310r = i3 / highestOneBit;
                int i4 = dVar.f7285g;
                this.f7309q = i4 / highestOneBit;
                int i5 = i3 * i4;
                A0.b bVar = ((b) this.f7296c).f1256b;
                if (bVar == null) {
                    bArr = new byte[i5];
                } else {
                    bArr = (byte[]) ((l) bVar).c(i5, byte[].class);
                }
                this.f7301i = bArr;
                C0748a aVar = this.f7296c;
                int i6 = this.f7310r * this.f7309q;
                A0.b bVar2 = ((b) aVar).f1256b;
                if (bVar2 == null) {
                    iArr = new int[i6];
                } else {
                    iArr = (int[]) ((l) bVar2).c(i6, int[].class);
                }
                this.f7302j = iArr;
            } catch (Throwable th) {
                throw th;
            }
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i2);
        }
    }
}
