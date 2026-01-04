package T0;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class a extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f1719a;

    /* renamed from: b  reason: collision with root package name */
    public int f1720b = -1;

    public a(ByteBuffer byteBuffer) {
        this.f1719a = byteBuffer;
    }

    public final int available() {
        return this.f1719a.remaining();
    }

    public synchronized void mark(int i2) {
        this.f1720b = this.f1719a.position();
    }

    public final boolean markSupported() {
        return true;
    }

    public final int read() {
        ByteBuffer byteBuffer = this.f1719a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        return byteBuffer.get() & 255;
    }

    public synchronized void reset() {
        int i2 = this.f1720b;
        if (i2 != -1) {
            this.f1719a.position(i2);
        } else {
            throw new IOException("Cannot reset to unset mark position");
        }
    }

    public final long skip(long j2) {
        ByteBuffer byteBuffer = this.f1719a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        long min = Math.min(j2, (long) byteBuffer.remaining());
        byteBuffer.position((int) (((long) byteBuffer.position()) + min));
        return min;
    }

    public final int read(byte[] bArr, int i2, int i3) {
        ByteBuffer byteBuffer = this.f1719a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i3, byteBuffer.remaining());
        byteBuffer.get(bArr, i2, min);
        return min;
    }
}
