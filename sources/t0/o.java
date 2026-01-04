package T0;

import java.io.FilterInputStream;
import java.io.InputStream;

public class o extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public int f1743a = Integer.MIN_VALUE;

    public o(InputStream inputStream) {
        super(inputStream);
    }

    public final long a(long j2) {
        int i2 = this.f1743a;
        if (i2 == 0) {
            return -1;
        }
        if (i2 == Integer.MIN_VALUE || j2 <= ((long) i2)) {
            return j2;
        }
        return (long) i2;
    }

    public final int available() {
        int i2 = this.f1743a;
        if (i2 == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i2, super.available());
    }

    public final void b(long j2) {
        int i2 = this.f1743a;
        if (i2 != Integer.MIN_VALUE && j2 != -1) {
            this.f1743a = (int) (((long) i2) - j2);
        }
    }

    public synchronized void mark(int i2) {
        super.mark(i2);
        this.f1743a = i2;
    }

    public final int read() {
        if (a(1) == -1) {
            return -1;
        }
        int read = super.read();
        b(1);
        return read;
    }

    public synchronized void reset() {
        super.reset();
        this.f1743a = Integer.MIN_VALUE;
    }

    public final long skip(long j2) {
        long a3 = a(j2);
        if (a3 == -1) {
            return 0;
        }
        long skip = super.skip(a3);
        b(skip);
        return skip;
    }

    public final int read(byte[] bArr, int i2, int i3) {
        int a3 = (int) a((long) i3);
        if (a3 == -1) {
            return -1;
        }
        int read = super.read(bArr, i2, a3);
        b((long) read);
        return read;
    }
}
