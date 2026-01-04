package T0;

import H0.F;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

public final class f extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    public static final ArrayDeque f1728c = new ArrayDeque(0);

    /* renamed from: a  reason: collision with root package name */
    public F f1729a;

    /* renamed from: b  reason: collision with root package name */
    public IOException f1730b;

    static {
        char[] cArr = s.f1748a;
    }

    public final int available() {
        return this.f1729a.available();
    }

    public void close() {
        this.f1729a.close();
    }

    public void mark(int i2) {
        this.f1729a.mark(i2);
    }

    public final boolean markSupported() {
        return this.f1729a.markSupported();
    }

    public final int read() {
        try {
            return this.f1729a.read();
        } catch (IOException e2) {
            this.f1730b = e2;
            throw e2;
        }
    }

    public void release() {
        this.f1730b = null;
        this.f1729a = null;
        ArrayDeque arrayDeque = f1728c;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }

    public synchronized void reset() {
        this.f1729a.reset();
    }

    public final long skip(long j2) {
        try {
            return this.f1729a.skip(j2);
        } catch (IOException e2) {
            this.f1730b = e2;
            throw e2;
        }
    }

    public final int read(byte[] bArr) {
        try {
            return this.f1729a.read(bArr);
        } catch (IOException e2) {
            this.f1730b = e2;
            throw e2;
        }
    }

    public final int read(byte[] bArr, int i2, int i3) {
        try {
            return this.f1729a.read(bArr, i2, i3);
        } catch (IOException e2) {
            this.f1730b = e2;
            throw e2;
        }
    }
}
