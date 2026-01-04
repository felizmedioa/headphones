package H0;

import A0.b;
import A0.l;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class F extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public volatile byte[] f1028a;

    /* renamed from: b  reason: collision with root package name */
    public int f1029b;

    /* renamed from: c  reason: collision with root package name */
    public int f1030c;

    /* renamed from: d  reason: collision with root package name */
    public int f1031d = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f1032e;

    /* renamed from: f  reason: collision with root package name */
    public final b f1033f;

    public F(InputStream inputStream, b bVar) {
        super(inputStream);
        this.f1033f = bVar;
        this.f1028a = (byte[]) ((l) bVar).c(65536, byte[].class);
    }

    public static void b() {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) {
        int i2;
        int i3 = this.f1031d;
        if (i3 == -1 || this.f1032e - i3 >= (i2 = this.f1030c)) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                this.f1031d = -1;
                this.f1032e = 0;
                this.f1029b = read;
            }
            return read;
        }
        if (i3 == 0 && i2 > bArr.length && this.f1029b == bArr.length) {
            int length = bArr.length * 2;
            if (length <= i2) {
                i2 = length;
            }
            byte[] bArr2 = (byte[]) ((l) this.f1033f).c(i2, byte[].class);
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f1028a = bArr2;
            this.f1033f.put(bArr);
            bArr = bArr2;
        } else if (i3 > 0) {
            System.arraycopy(bArr, i3, bArr, 0, bArr.length - i3);
        }
        int i4 = this.f1032e - this.f1031d;
        this.f1032e = i4;
        this.f1031d = 0;
        this.f1029b = 0;
        int read2 = inputStream.read(bArr, i4, bArr.length - i4);
        int i5 = this.f1032e;
        if (read2 > 0) {
            i5 += read2;
        }
        this.f1029b = i5;
        return read2;
    }

    public final synchronized int available() {
        InputStream inputStream;
        inputStream = this.in;
        if (this.f1028a == null || inputStream == null) {
            b();
            throw null;
        }
        return (this.f1029b - this.f1032e) + inputStream.available();
    }

    public void close() {
        if (this.f1028a != null) {
            this.f1033f.put(this.f1028a);
            this.f1028a = null;
        }
        InputStream inputStream = this.in;
        this.in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void fixMarkLimit() {
        this.f1030c = this.f1028a.length;
    }

    public synchronized void mark(int i2) {
        this.f1030c = Math.max(this.f1030c, i2);
        this.f1031d = this.f1032e;
    }

    public final boolean markSupported() {
        return true;
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:12:0x001b=Splitter:B:12:0x001b, B:28:0x003b=Splitter:B:28:0x003b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int read() {
        /*
            r6 = this;
            monitor-enter(r6)
            byte[] r0 = r6.f1028a     // Catch:{ all -> 0x0019 }
            java.io.InputStream r1 = r6.in     // Catch:{ all -> 0x0019 }
            r2 = 0
            if (r0 == 0) goto L_0x003b
            if (r1 == 0) goto L_0x003b
            int r3 = r6.f1032e     // Catch:{ all -> 0x0019 }
            int r4 = r6.f1029b     // Catch:{ all -> 0x0019 }
            r5 = -1
            if (r3 < r4) goto L_0x001b
            int r1 = r6.a(r1, r0)     // Catch:{ all -> 0x0019 }
            if (r1 != r5) goto L_0x001b
            monitor-exit(r6)
            return r5
        L_0x0019:
            r0 = move-exception
            goto L_0x003f
        L_0x001b:
            byte[] r1 = r6.f1028a     // Catch:{ all -> 0x0019 }
            if (r0 == r1) goto L_0x0028
            byte[] r0 = r6.f1028a     // Catch:{ all -> 0x0019 }
            if (r0 == 0) goto L_0x0024
            goto L_0x0028
        L_0x0024:
            b()     // Catch:{ all -> 0x0019 }
            throw r2     // Catch:{ all -> 0x0019 }
        L_0x0028:
            int r1 = r6.f1029b     // Catch:{ all -> 0x0019 }
            int r2 = r6.f1032e     // Catch:{ all -> 0x0019 }
            int r1 = r1 - r2
            if (r1 <= 0) goto L_0x0039
            int r1 = r2 + 1
            r6.f1032e = r1     // Catch:{ all -> 0x0019 }
            byte r0 = r0[r2]     // Catch:{ all -> 0x0019 }
            r0 = r0 & 255(0xff, float:3.57E-43)
            monitor-exit(r6)
            return r0
        L_0x0039:
            monitor-exit(r6)
            return r5
        L_0x003b:
            b()     // Catch:{ all -> 0x0019 }
            throw r2     // Catch:{ all -> 0x0019 }
        L_0x003f:
            monitor-exit(r6)     // Catch:{ all -> 0x0019 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.F.read():int");
    }

    public synchronized void release() {
        if (this.f1028a != null) {
            this.f1033f.put(this.f1028a);
            this.f1028a = null;
        }
    }

    public synchronized void reset() {
        if (this.f1028a != null) {
            int i2 = this.f1031d;
            if (-1 != i2) {
                this.f1032e = i2;
            } else {
                throw new IOException("Mark has been invalidated, pos: " + this.f1032e + " markLimit: " + this.f1030c);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    public final synchronized long skip(long j2) {
        if (j2 < 1) {
            return 0;
        }
        byte[] bArr = this.f1028a;
        if (bArr != null) {
            InputStream inputStream = this.in;
            if (inputStream != null) {
                int i2 = this.f1029b;
                int i3 = this.f1032e;
                if (((long) (i2 - i3)) >= j2) {
                    this.f1032e = (int) (((long) i3) + j2);
                    return j2;
                }
                long j3 = ((long) i2) - ((long) i3);
                this.f1032e = i2;
                if (this.f1031d == -1 || j2 > ((long) this.f1030c)) {
                    long skip = inputStream.skip(j2 - j3);
                    if (skip > 0) {
                        this.f1031d = -1;
                    }
                    return j3 + skip;
                } else if (a(inputStream, bArr) == -1) {
                    return j3;
                } else {
                    int i4 = this.f1029b;
                    int i5 = this.f1032e;
                    if (((long) (i4 - i5)) >= j2 - j3) {
                        this.f1032e = (int) ((((long) i5) + j2) - j3);
                        return j2;
                    }
                    long j4 = (j3 + ((long) i4)) - ((long) i5);
                    this.f1032e = i4;
                    return j4;
                }
            } else {
                b();
                throw null;
            }
        } else {
            b();
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0031, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0047, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0054, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int read(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            byte[] r0 = r6.f1028a     // Catch:{ all -> 0x002e }
            r1 = 0
            if (r0 == 0) goto L_0x0086
            if (r9 != 0) goto L_0x000b
            monitor-exit(r6)
            r7 = 0
            return r7
        L_0x000b:
            java.io.InputStream r2 = r6.in     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0082
            int r3 = r6.f1032e     // Catch:{ all -> 0x002e }
            int r4 = r6.f1029b     // Catch:{ all -> 0x002e }
            if (r3 >= r4) goto L_0x0032
            int r4 = r4 - r3
            if (r4 < r9) goto L_0x0019
            r4 = r9
        L_0x0019:
            java.lang.System.arraycopy(r0, r3, r7, r8, r4)     // Catch:{ all -> 0x002e }
            int r3 = r6.f1032e     // Catch:{ all -> 0x002e }
            int r3 = r3 + r4
            r6.f1032e = r3     // Catch:{ all -> 0x002e }
            if (r4 == r9) goto L_0x0030
            int r3 = r2.available()     // Catch:{ all -> 0x002e }
            if (r3 != 0) goto L_0x002a
            goto L_0x0030
        L_0x002a:
            int r8 = r8 + r4
            int r3 = r9 - r4
            goto L_0x0033
        L_0x002e:
            r7 = move-exception
            goto L_0x008a
        L_0x0030:
            monitor-exit(r6)
            return r4
        L_0x0032:
            r3 = r9
        L_0x0033:
            int r4 = r6.f1031d     // Catch:{ all -> 0x002e }
            r5 = -1
            if (r4 != r5) goto L_0x0048
            int r4 = r0.length     // Catch:{ all -> 0x002e }
            if (r3 < r4) goto L_0x0048
            int r4 = r2.read(r7, r8, r3)     // Catch:{ all -> 0x002e }
            if (r4 != r5) goto L_0x0072
            if (r3 != r9) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            int r5 = r9 - r3
        L_0x0046:
            monitor-exit(r6)
            return r5
        L_0x0048:
            int r4 = r6.a(r2, r0)     // Catch:{ all -> 0x002e }
            if (r4 != r5) goto L_0x0055
            if (r3 != r9) goto L_0x0051
            goto L_0x0053
        L_0x0051:
            int r5 = r9 - r3
        L_0x0053:
            monitor-exit(r6)
            return r5
        L_0x0055:
            byte[] r4 = r6.f1028a     // Catch:{ all -> 0x002e }
            if (r0 == r4) goto L_0x0062
            byte[] r0 = r6.f1028a     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x005e
            goto L_0x0062
        L_0x005e:
            b()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x0062:
            int r4 = r6.f1029b     // Catch:{ all -> 0x002e }
            int r5 = r6.f1032e     // Catch:{ all -> 0x002e }
            int r4 = r4 - r5
            if (r4 < r3) goto L_0x006a
            r4 = r3
        L_0x006a:
            java.lang.System.arraycopy(r0, r5, r7, r8, r4)     // Catch:{ all -> 0x002e }
            int r5 = r6.f1032e     // Catch:{ all -> 0x002e }
            int r5 = r5 + r4
            r6.f1032e = r5     // Catch:{ all -> 0x002e }
        L_0x0072:
            int r3 = r3 - r4
            if (r3 != 0) goto L_0x0077
            monitor-exit(r6)
            return r9
        L_0x0077:
            int r5 = r2.available()     // Catch:{ all -> 0x002e }
            if (r5 != 0) goto L_0x0080
            int r9 = r9 - r3
            monitor-exit(r6)
            return r9
        L_0x0080:
            int r8 = r8 + r4
            goto L_0x0033
        L_0x0082:
            b()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x0086:
            b()     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x002e }
        L_0x008a:
            monitor-exit(r6)     // Catch:{ all -> 0x002e }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.F.read(byte[], int, int):int");
    }
}
