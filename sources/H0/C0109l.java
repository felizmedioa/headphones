package H0;

import A0.b;
import A0.l;
import B0.q;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import x0.C0788f;

/* renamed from: H0.l  reason: case insensitive filesystem */
public final class C0109l implements C0788f {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f1067a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f1068b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(q qVar, b bVar) {
        boolean z2;
        l lVar;
        byte[] bArr;
        try {
            int k2 = qVar.k();
            if ((k2 & 65496) == 65496 || k2 == 19789 || k2 == 18761) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + k2);
                    return -1;
                }
                return -1;
            }
            int g2 = g(qVar);
            if (g2 == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
                return -1;
            }
            lVar = (l) bVar;
            bArr = (byte[]) lVar.c(g2, byte[].class);
            int h = h(qVar, bArr, g2);
            lVar.put(bArr);
            return h;
        } catch (C0108k unused) {
        } catch (Throwable th) {
            lVar.put(bArr);
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003b, code lost:
        return com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0039 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bumptech.glide.load.ImageHeaderParser$ImageType f(B0.q r8) {
        /*
            int r0 = r8.k()     // Catch:{ k -> 0x0102 }
            r1 = 65496(0xffd8, float:9.178E-41)
            if (r0 != r1) goto L_0x000c
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.JPEG     // Catch:{ k -> 0x0102 }
            return r8
        L_0x000c:
            int r0 = r0 << 8
            short r1 = r8.l()     // Catch:{ k -> 0x0102 }
            r0 = r0 | r1
            r1 = 4671814(0x474946, float:6.546606E-39)
            if (r0 != r1) goto L_0x001b
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.GIF     // Catch:{ k -> 0x0102 }
            return r8
        L_0x001b:
            int r0 = r0 << 8
            short r1 = r8.l()     // Catch:{ k -> 0x0102 }
            r0 = r0 | r1
            r1 = -1991225785(0xffffffff89504e47, float:-2.5073895E-33)
            if (r0 != r1) goto L_0x003c
            r0 = 21
            r8.o(r0)     // Catch:{ k -> 0x0102 }
            short r8 = r8.l()     // Catch:{ k -> 0x0039 }
            r0 = 3
            if (r8 < r0) goto L_0x0036
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG_A     // Catch:{ k -> 0x0039 }
            return r8
        L_0x0036:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG     // Catch:{ k -> 0x0039 }
            return r8
        L_0x0039:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.PNG     // Catch:{ k -> 0x0102 }
            return r8
        L_0x003c:
            r1 = 1380533830(0x52494646, float:2.16116855E11)
            r2 = 4
            if (r0 == r1) goto L_0x00a1
            int r1 = r8.k()     // Catch:{ k -> 0x0102 }
            int r1 = r1 << 16
            int r4 = r8.k()     // Catch:{ k -> 0x0102 }
            r1 = r1 | r4
            r4 = 1718909296(0x66747970, float:2.8862439E23)
            if (r1 == r4) goto L_0x0056
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ k -> 0x0102 }
            return r8
        L_0x0056:
            int r1 = r8.k()     // Catch:{ k -> 0x0102 }
            int r1 = r1 << 16
            int r4 = r8.k()     // Catch:{ k -> 0x0102 }
            r1 = r1 | r4
            r4 = 1635150195(0x61766973, float:2.8409359E20)
            if (r1 != r4) goto L_0x0069
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_AVIF     // Catch:{ k -> 0x0102 }
            return r8
        L_0x0069:
            r5 = 1
            r6 = 0
            r7 = 1635150182(0x61766966, float:2.8409336E20)
            if (r1 != r7) goto L_0x0072
            r1 = 1
            goto L_0x0073
        L_0x0072:
            r1 = 0
        L_0x0073:
            r8.o(r2)     // Catch:{ k -> 0x0102 }
            int r0 = r0 + -16
            int r2 = r0 % 4
            if (r2 != 0) goto L_0x0099
        L_0x007c:
            r2 = 5
            if (r6 >= r2) goto L_0x0099
            if (r0 <= 0) goto L_0x0099
            int r2 = r8.k()     // Catch:{ k -> 0x0102 }
            int r2 = r2 << 16
            int r3 = r8.k()     // Catch:{ k -> 0x0102 }
            r2 = r2 | r3
            if (r2 != r4) goto L_0x0091
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_AVIF     // Catch:{ k -> 0x0102 }
            return r8
        L_0x0091:
            if (r2 != r7) goto L_0x0094
            r1 = 1
        L_0x0094:
            int r6 = r6 + 1
            int r0 = r0 + -4
            goto L_0x007c
        L_0x0099:
            if (r1 == 0) goto L_0x009e
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.AVIF     // Catch:{ k -> 0x0102 }
            return r8
        L_0x009e:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00a1:
            r8.o(r2)     // Catch:{ k -> 0x0102 }
            int r0 = r8.k()     // Catch:{ k -> 0x0102 }
            int r0 = r0 << 16
            int r1 = r8.k()     // Catch:{ k -> 0x0102 }
            r0 = r0 | r1
            r1 = 1464156752(0x57454250, float:2.16888601E14)
            if (r0 == r1) goto L_0x00b7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00b7:
            int r0 = r8.k()     // Catch:{ k -> 0x0102 }
            int r0 = r0 << 16
            int r1 = r8.k()     // Catch:{ k -> 0x0102 }
            r0 = r0 | r1
            r1 = r0 & -256(0xffffffffffffff00, float:NaN)
            r4 = 1448097792(0x56503800, float:5.7234734E13)
            if (r1 == r4) goto L_0x00cc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00cc:
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 88
            if (r0 != r1) goto L_0x00ea
            r8.o(r2)     // Catch:{ k -> 0x0102 }
            short r8 = r8.l()     // Catch:{ k -> 0x0102 }
            r0 = r8 & 2
            if (r0 == 0) goto L_0x00e0
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.ANIMATED_WEBP     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00e0:
            r8 = r8 & 16
            if (r8 == 0) goto L_0x00e7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP_A     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00e7:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00ea:
            r1 = 76
            if (r0 != r1) goto L_0x00ff
            r8.o(r2)     // Catch:{ k -> 0x0102 }
            short r8 = r8.l()     // Catch:{ k -> 0x0102 }
            r8 = r8 & 8
            if (r8 == 0) goto L_0x00fc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP_A     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00fc:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ k -> 0x0102 }
            return r8
        L_0x00ff:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.WEBP     // Catch:{ k -> 0x0102 }
            return r8
        L_0x0102:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0109l.f(B0.q):com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int g(B0.q r10) {
        /*
        L_0x0000:
            short r0 = r10.l()
            r1 = 255(0xff, float:3.57E-43)
            r2 = 3
            r3 = -1
            java.lang.String r4 = "DfltImageHeaderParser"
            if (r0 == r1) goto L_0x0024
            boolean r10 = android.util.Log.isLoggable(r4, r2)
            if (r10 == 0) goto L_0x0077
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown segmentId="
            r10.<init>(r1)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            android.util.Log.d(r4, r10)
            return r3
        L_0x0024:
            short r0 = r10.l()
            r1 = 218(0xda, float:3.05E-43)
            if (r0 != r1) goto L_0x002d
            goto L_0x0077
        L_0x002d:
            r1 = 217(0xd9, float:3.04E-43)
            if (r0 != r1) goto L_0x003d
            boolean r10 = android.util.Log.isLoggable(r4, r2)
            if (r10 == 0) goto L_0x0077
            java.lang.String r10 = "Found MARKER_EOI in exif segment"
            android.util.Log.d(r4, r10)
            return r3
        L_0x003d:
            int r1 = r10.k()
            int r1 = r1 + -2
            r5 = 225(0xe1, float:3.15E-43)
            if (r0 == r5) goto L_0x0078
            long r5 = (long) r1
            long r7 = r10.o(r5)
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 == 0) goto L_0x0000
            boolean r10 = android.util.Log.isLoggable(r4, r2)
            if (r10 == 0) goto L_0x0077
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to skip enough data, type: "
            r10.<init>(r2)
            r10.append(r0)
            java.lang.String r0 = ", wanted to skip: "
            r10.append(r0)
            r10.append(r1)
            java.lang.String r0 = ", but actually skipped: "
            r10.append(r0)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            android.util.Log.d(r4, r10)
        L_0x0077:
            return r3
        L_0x0078:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0109l.g(B0.q):int");
    }

    public static int h(q qVar, byte[] bArr, int i2) {
        int i3;
        boolean z2;
        short s2;
        ByteOrder byteOrder;
        int i4;
        short s3;
        short s4;
        short s5;
        int i5;
        q qVar2 = qVar;
        byte[] bArr2 = bArr;
        int i6 = i2;
        switch (qVar2.f278a) {
            case 2:
                ByteBuffer byteBuffer = (ByteBuffer) qVar2.f279b;
                i3 = Math.min(i6, byteBuffer.remaining());
                if (i3 != 0) {
                    byteBuffer.get(bArr2, 0, i3);
                    break;
                } else {
                    i3 = -1;
                    break;
                }
            default:
                i3 = 0;
                int i7 = 0;
                while (i3 < i6 && (i7 = ((InputStream) qVar2.f279b).read(bArr2, i3, i6 - i3)) != -1) {
                    i3 += i7;
                }
                if (i3 == 0 && i7 == -1) {
                    throw new C0108k();
                }
                break;
        }
        if (i3 == i6) {
            byte[] bArr3 = f1067a;
            if (bArr2 == null || i6 <= bArr3.length) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                int i8 = 0;
                while (true) {
                    if (i8 < bArr3.length) {
                        if (bArr2[i8] != bArr3[i8]) {
                            z2 = false;
                        } else {
                            i8++;
                        }
                    }
                }
            }
            if (z2) {
                ByteBuffer byteBuffer2 = (ByteBuffer) ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN).limit(i6);
                if (byteBuffer2.remaining() - 6 >= 2) {
                    s2 = byteBuffer2.getShort(6);
                } else {
                    s2 = -1;
                }
                if (s2 == 18761) {
                    byteOrder = ByteOrder.LITTLE_ENDIAN;
                } else if (s2 != 19789) {
                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Unknown endianness = " + s2);
                    }
                    byteOrder = ByteOrder.BIG_ENDIAN;
                } else {
                    byteOrder = ByteOrder.BIG_ENDIAN;
                }
                byteBuffer2.order(byteOrder);
                if (byteBuffer2.remaining() - 10 >= 4) {
                    i4 = byteBuffer2.getInt(10);
                } else {
                    i4 = -1;
                }
                int i9 = i4 + 6;
                if (byteBuffer2.remaining() - i9 >= 2) {
                    s3 = byteBuffer2.getShort(i9);
                } else {
                    s3 = -1;
                }
                for (int i10 = 0; i10 < s3; i10++) {
                    int i11 = (i10 * 12) + i4 + 8;
                    if (byteBuffer2.remaining() - i11 >= 2) {
                        s4 = byteBuffer2.getShort(i11);
                    } else {
                        s4 = -1;
                    }
                    if (s4 == 274) {
                        int i12 = i11 + 2;
                        if (byteBuffer2.remaining() - i12 >= 2) {
                            s5 = byteBuffer2.getShort(i12);
                        } else {
                            s5 = -1;
                        }
                        if (s5 < 1 || s5 > 12) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got invalid format code = " + s5);
                            }
                        } else {
                            int i13 = i11 + 4;
                            if (byteBuffer2.remaining() - i13 >= 4) {
                                i5 = byteBuffer2.getInt(i13);
                            } else {
                                i5 = -1;
                            }
                            if (i5 >= 0) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Got tagIndex=" + i10 + " tagType=" + s4 + " formatCode=" + s5 + " componentCount=" + i5);
                                }
                                int i14 = i5 + f1068b[s5];
                                if (i14 <= 4) {
                                    int i15 = i11 + 8;
                                    if (i15 < 0 || i15 > byteBuffer2.remaining()) {
                                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                            Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i15 + " tagType=" + s4);
                                        }
                                    } else if (i14 < 0 || i14 + i15 > byteBuffer2.remaining()) {
                                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                            Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + s4);
                                        }
                                    } else if (byteBuffer2.remaining() - i15 >= 2) {
                                        return byteBuffer2.getShort(i15);
                                    } else {
                                        return -1;
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + s5);
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Negative tiff component count");
                            }
                        }
                    }
                }
            } else if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                return -1;
            } else {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
                return -1;
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i6 + ", actually read: " + i3);
            return -1;
        }
        return -1;
    }

    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        T0.q.b(byteBuffer, "Argument must not be null");
        return f(new q(byteBuffer));
    }

    public final int b(InputStream inputStream, b bVar) {
        q qVar = new q(3, inputStream);
        T0.q.b(bVar, "Argument must not be null");
        return e(qVar, bVar);
    }

    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return f(new q(3, inputStream));
    }

    public final int d(ByteBuffer byteBuffer, b bVar) {
        q qVar = new q(byteBuffer);
        T0.q.b(bVar, "Argument must not be null");
        return e(qVar, bVar);
    }
}
