package T0;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class e extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final long f1726a;

    /* renamed from: b  reason: collision with root package name */
    public int f1727b;

    public e(InputStream inputStream, long j2) {
        super(inputStream);
        this.f1726a = j2;
    }

    public final void a(int i2) {
        if (i2 >= 0) {
            this.f1727b += i2;
            return;
        }
        long j2 = this.f1726a;
        if (j2 - ((long) this.f1727b) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + j2 + ", but read: " + this.f1727b);
        }
    }

    public final synchronized int available() {
        return (int) Math.max(this.f1726a - ((long) this.f1727b), (long) this.in.available());
    }

    public final synchronized int read() {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public final synchronized int read(byte[] bArr, int i2, int i3) {
        int read;
        read = super.read(bArr, i2, i3);
        a(read);
        return read;
    }
}
