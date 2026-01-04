package e0;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: e0.d  reason: case insensitive filesystem */
public final class C0405d {

    /* renamed from: a  reason: collision with root package name */
    public final int f5117a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5118b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5119c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f5120d;

    public C0405d(byte[] bArr, int i2, int i3) {
        this(-1, bArr, i2, i3);
    }

    public static C0405d a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(C0404c.f5084d0);
        return new C0405d(bytes, 2, bytes.length);
    }

    public static C0405d b(long j2, ByteOrder byteOrder) {
        return c(new long[]{j2}, byteOrder);
    }

    public static C0405d c(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(C0404c.f5075U[4] * jArr.length)]);
        wrap.order(byteOrder);
        for (long j2 : jArr) {
            wrap.putInt((int) j2);
        }
        return new C0405d(wrap.array(), 4, jArr.length);
    }

    public static C0405d d(C0407f[] fVarArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(C0404c.f5075U[5] * fVarArr.length)]);
        wrap.order(byteOrder);
        for (C0407f fVar : fVarArr) {
            wrap.putInt((int) fVar.f5125a);
            wrap.putInt((int) fVar.f5126b);
        }
        return new C0405d(wrap.array(), 5, fVarArr.length);
    }

    public static C0405d e(int i2, ByteOrder byteOrder) {
        return f(new int[]{i2}, byteOrder);
    }

    public static C0405d f(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(C0404c.f5075U[3] * iArr.length)]);
        wrap.order(byteOrder);
        for (int i2 : iArr) {
            wrap.putShort((short) i2);
        }
        return new C0405d(wrap.array(), 3, iArr.length);
    }

    public final double g(ByteOrder byteOrder) {
        Serializable j2 = j(byteOrder);
        if (j2 == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        } else if (j2 instanceof String) {
            return Double.parseDouble((String) j2);
        } else {
            if (j2 instanceof long[]) {
                long[] jArr = (long[]) j2;
                if (jArr.length == 1) {
                    return (double) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j2 instanceof int[]) {
                int[] iArr = (int[]) j2;
                if (iArr.length == 1) {
                    return (double) iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j2 instanceof double[]) {
                double[] dArr = (double[]) j2;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j2 instanceof C0407f[]) {
                C0407f[] fVarArr = (C0407f[]) j2;
                if (fVarArr.length == 1) {
                    C0407f fVar = fVarArr[0];
                    return ((double) fVar.f5125a) / ((double) fVar.f5126b);
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a double value");
            }
        }
    }

    public final int h(ByteOrder byteOrder) {
        Serializable j2 = j(byteOrder);
        if (j2 == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        } else if (j2 instanceof String) {
            return Integer.parseInt((String) j2);
        } else {
            if (j2 instanceof long[]) {
                long[] jArr = (long[]) j2;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j2 instanceof int[]) {
                int[] iArr = (int[]) j2;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a integer value");
            }
        }
    }

    public final String i(ByteOrder byteOrder) {
        Serializable j2 = j(byteOrder);
        if (j2 == null) {
            return null;
        }
        if (j2 instanceof String) {
            return (String) j2;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (j2 instanceof long[]) {
            long[] jArr = (long[]) j2;
            while (i2 < jArr.length) {
                sb.append(jArr[i2]);
                i2++;
                if (i2 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (j2 instanceof int[]) {
            int[] iArr = (int[]) j2;
            while (i2 < iArr.length) {
                sb.append(iArr[i2]);
                i2++;
                if (i2 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (j2 instanceof double[]) {
            double[] dArr = (double[]) j2;
            while (i2 < dArr.length) {
                sb.append(dArr[i2]);
                i2++;
                if (i2 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (!(j2 instanceof C0407f[])) {
            return null;
        } else {
            C0407f[] fVarArr = (C0407f[]) j2;
            while (i2 < fVarArr.length) {
                sb.append(fVarArr[i2].f5125a);
                sb.append('/');
                sb.append(fVarArr[i2].f5126b);
                i2++;
                if (i2 != fVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
    }

    /* JADX WARNING: type inference failed for: r15v22, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v23, types: [long[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v24, types: [e0.f[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v25, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v26, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v27, types: [e0.f[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v28, types: [double[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r15v29, types: [double[], java.io.Serializable] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0168 A[SYNTHETIC, Splitter:B:159:0x0168] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x016e A[SYNTHETIC, Splitter:B:163:0x016e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.Serializable j(java.nio.ByteOrder r15) {
        /*
            r14 = this;
            r0 = 0
            r1 = 1
            byte[] r2 = r14.f5120d
            java.lang.String r3 = "IOException occurred while closing InputStream"
            java.lang.String r4 = "ExifInterface"
            r5 = 0
            e0.b r6 = new e0.b     // Catch:{ IOException -> 0x015f, all -> 0x015d }
            r6.<init>((byte[]) r2)     // Catch:{ IOException -> 0x015f, all -> 0x015d }
            r6.setByteOrder(r15)     // Catch:{ IOException -> 0x0037 }
            int r15 = r14.f5117a     // Catch:{ IOException -> 0x0037 }
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r9 = r14.f5118b
            switch(r15) {
                case 1: goto L_0x012f;
                case 2: goto L_0x00f1;
                case 3: goto L_0x00dc;
                case 4: goto L_0x00c5;
                case 5: goto L_0x00a3;
                case 6: goto L_0x012f;
                case 7: goto L_0x00f1;
                case 8: goto L_0x008e;
                case 9: goto L_0x0079;
                case 10: goto L_0x0059;
                case 11: goto L_0x0043;
                case 12: goto L_0x0027;
                default: goto L_0x001d;
            }
        L_0x001d:
            r6.close()     // Catch:{ IOException -> 0x0021 }
            return r5
        L_0x0021:
            r15 = move-exception
            android.util.Log.e(r4, r3, r15)
            goto L_0x016b
        L_0x0027:
            double[] r15 = new double[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x0029:
            if (r0 >= r9) goto L_0x003a
            double r7 = r6.readDouble()     // Catch:{ IOException -> 0x0037 }
            r15[r0] = r7     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x0029
        L_0x0033:
            r15 = move-exception
            r5 = r6
            goto L_0x016c
        L_0x0037:
            r15 = move-exception
            goto L_0x0161
        L_0x003a:
            r6.close()     // Catch:{ IOException -> 0x003e }
            return r15
        L_0x003e:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x0043:
            double[] r15 = new double[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x0045:
            if (r0 >= r9) goto L_0x0050
            float r2 = r6.readFloat()     // Catch:{ IOException -> 0x0037 }
            double r7 = (double) r2     // Catch:{ IOException -> 0x0037 }
            r15[r0] = r7     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x0045
        L_0x0050:
            r6.close()     // Catch:{ IOException -> 0x0054 }
            return r15
        L_0x0054:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x0059:
            e0.f[] r15 = new e0.C0407f[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x005b:
            if (r0 >= r9) goto L_0x0070
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0037 }
            long r7 = (long) r2     // Catch:{ IOException -> 0x0037 }
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0037 }
            long r10 = (long) r2     // Catch:{ IOException -> 0x0037 }
            e0.f r2 = new e0.f     // Catch:{ IOException -> 0x0037 }
            r2.<init>(r7, r10)     // Catch:{ IOException -> 0x0037 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x005b
        L_0x0070:
            r6.close()     // Catch:{ IOException -> 0x0074 }
            return r15
        L_0x0074:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x0079:
            int[] r15 = new int[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x007b:
            if (r0 >= r9) goto L_0x0085
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0037 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x007b
        L_0x0085:
            r6.close()     // Catch:{ IOException -> 0x0089 }
            return r15
        L_0x0089:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x008e:
            int[] r15 = new int[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x0090:
            if (r0 >= r9) goto L_0x009a
            short r2 = r6.readShort()     // Catch:{ IOException -> 0x0037 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x0090
        L_0x009a:
            r6.close()     // Catch:{ IOException -> 0x009e }
            return r15
        L_0x009e:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x00a3:
            e0.f[] r15 = new e0.C0407f[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x00a5:
            if (r0 >= r9) goto L_0x00bc
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0037 }
            long r10 = (long) r2     // Catch:{ IOException -> 0x0037 }
            long r10 = r10 & r7
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0037 }
            long r12 = (long) r2     // Catch:{ IOException -> 0x0037 }
            long r12 = r12 & r7
            e0.f r2 = new e0.f     // Catch:{ IOException -> 0x0037 }
            r2.<init>(r10, r12)     // Catch:{ IOException -> 0x0037 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x00a5
        L_0x00bc:
            r6.close()     // Catch:{ IOException -> 0x00c0 }
            return r15
        L_0x00c0:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x00c5:
            long[] r15 = new long[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x00c7:
            if (r0 >= r9) goto L_0x00d3
            int r2 = r6.readInt()     // Catch:{ IOException -> 0x0037 }
            long r10 = (long) r2     // Catch:{ IOException -> 0x0037 }
            long r10 = r10 & r7
            r15[r0] = r10     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x00c7
        L_0x00d3:
            r6.close()     // Catch:{ IOException -> 0x00d7 }
            return r15
        L_0x00d7:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x00dc:
            int[] r15 = new int[r9]     // Catch:{ IOException -> 0x0037 }
        L_0x00de:
            if (r0 >= r9) goto L_0x00e8
            int r2 = r6.readUnsignedShort()     // Catch:{ IOException -> 0x0037 }
            r15[r0] = r2     // Catch:{ IOException -> 0x0037 }
            int r0 = r0 + r1
            goto L_0x00de
        L_0x00e8:
            r6.close()     // Catch:{ IOException -> 0x00ec }
            return r15
        L_0x00ec:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x00f1:
            byte[] r15 = e0.C0404c.f5076V     // Catch:{ IOException -> 0x0037 }
            int r15 = r15.length     // Catch:{ IOException -> 0x0037 }
            if (r9 < r15) goto L_0x0106
            r15 = 0
        L_0x00f7:
            byte[] r7 = e0.C0404c.f5076V     // Catch:{ IOException -> 0x0037 }
            int r8 = r7.length     // Catch:{ IOException -> 0x0037 }
            if (r15 >= r8) goto L_0x0105
            byte r8 = r2[r15]     // Catch:{ IOException -> 0x0037 }
            byte r7 = r7[r15]     // Catch:{ IOException -> 0x0037 }
            if (r8 == r7) goto L_0x0103
            goto L_0x0106
        L_0x0103:
            int r15 = r15 + r1
            goto L_0x00f7
        L_0x0105:
            int r0 = r7.length     // Catch:{ IOException -> 0x0037 }
        L_0x0106:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0037 }
            r15.<init>()     // Catch:{ IOException -> 0x0037 }
        L_0x010b:
            if (r0 >= r9) goto L_0x0122
            byte r7 = r2[r0]     // Catch:{ IOException -> 0x0037 }
            if (r7 != 0) goto L_0x0112
            goto L_0x0122
        L_0x0112:
            r8 = 32
            if (r7 < r8) goto L_0x011b
            char r7 = (char) r7     // Catch:{ IOException -> 0x0037 }
            r15.append(r7)     // Catch:{ IOException -> 0x0037 }
            goto L_0x0120
        L_0x011b:
            r7 = 63
            r15.append(r7)     // Catch:{ IOException -> 0x0037 }
        L_0x0120:
            int r0 = r0 + r1
            goto L_0x010b
        L_0x0122:
            java.lang.String r15 = r15.toString()     // Catch:{ IOException -> 0x0037 }
            r6.close()     // Catch:{ IOException -> 0x012a }
            return r15
        L_0x012a:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x012f:
            int r15 = r2.length     // Catch:{ IOException -> 0x0037 }
            if (r15 != r1) goto L_0x014d
            byte r15 = r2[r0]     // Catch:{ IOException -> 0x0037 }
            if (r15 < 0) goto L_0x014d
            if (r15 > r1) goto L_0x014d
            java.lang.String r2 = new java.lang.String     // Catch:{ IOException -> 0x0037 }
            int r15 = r15 + 48
            char r15 = (char) r15     // Catch:{ IOException -> 0x0037 }
            char[] r1 = new char[r1]     // Catch:{ IOException -> 0x0037 }
            r1[r0] = r15     // Catch:{ IOException -> 0x0037 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0037 }
            r6.close()     // Catch:{ IOException -> 0x0148 }
            return r2
        L_0x0148:
            r15 = move-exception
            android.util.Log.e(r4, r3, r15)
            return r2
        L_0x014d:
            java.lang.String r15 = new java.lang.String     // Catch:{ IOException -> 0x0037 }
            java.nio.charset.Charset r0 = e0.C0404c.f5084d0     // Catch:{ IOException -> 0x0037 }
            r15.<init>(r2, r0)     // Catch:{ IOException -> 0x0037 }
            r6.close()     // Catch:{ IOException -> 0x0158 }
            return r15
        L_0x0158:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
            return r15
        L_0x015d:
            r15 = move-exception
            goto L_0x016c
        L_0x015f:
            r15 = move-exception
            r6 = r5
        L_0x0161:
            java.lang.String r0 = "IOException occurred during reading a value"
            android.util.Log.w(r4, r0, r15)     // Catch:{ all -> 0x0033 }
            if (r6 == 0) goto L_0x016b
            r6.close()     // Catch:{ IOException -> 0x0021 }
        L_0x016b:
            return r5
        L_0x016c:
            if (r5 == 0) goto L_0x0176
            r5.close()     // Catch:{ IOException -> 0x0172 }
            goto L_0x0176
        L_0x0172:
            r0 = move-exception
            android.util.Log.e(r4, r3, r0)
        L_0x0176:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0405d.j(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        return "(" + C0404c.f5074T[this.f5117a] + ", data length:" + this.f5120d.length + ")";
    }

    public C0405d(long j2, byte[] bArr, int i2, int i3) {
        this.f5117a = i2;
        this.f5118b = i3;
        this.f5119c = j2;
        this.f5120d = bArr;
    }
}
