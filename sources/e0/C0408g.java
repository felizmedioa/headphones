package e0;

import java.io.InputStream;

/* renamed from: e0.g  reason: case insensitive filesystem */
public final class C0408g extends C0403b {
    public C0408g(byte[] bArr) {
        super(bArr);
        this.f5052a.mark(Integer.MAX_VALUE);
    }

    public void seek(long j2) {
        int i2 = this.f5054c;
        if (((long) i2) > j2) {
            this.f5054c = 0;
            this.f5052a.reset();
        } else {
            j2 -= (long) i2;
        }
        skipFully((int) j2);
    }

    public C0408g(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f5052a.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
