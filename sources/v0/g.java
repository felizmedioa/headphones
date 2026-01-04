package v0;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class g implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final InputStream f7196a;

    /* renamed from: b  reason: collision with root package name */
    public final Charset f7197b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f7198c;

    /* renamed from: d  reason: collision with root package name */
    public int f7199d;

    /* renamed from: e  reason: collision with root package name */
    public int f7200e;

    public g(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public final String a() {
        int i2;
        synchronized (this.f7196a) {
            try {
                byte[] bArr = this.f7198c;
                if (bArr != null) {
                    if (this.f7199d >= this.f7200e) {
                        int read = this.f7196a.read(bArr, 0, bArr.length);
                        if (read != -1) {
                            this.f7199d = 0;
                            this.f7200e = read;
                        } else {
                            throw new EOFException();
                        }
                    }
                    for (int i3 = this.f7199d; i3 != this.f7200e; i3++) {
                        byte[] bArr2 = this.f7198c;
                        if (bArr2[i3] == 10) {
                            int i4 = this.f7199d;
                            if (i3 != i4) {
                                i2 = i3 - 1;
                                if (bArr2[i2] == 13) {
                                    String str = new String(bArr2, i4, i2 - i4, this.f7197b.name());
                                    this.f7199d = i3 + 1;
                                    return str;
                                }
                            }
                            i2 = i3;
                            String str2 = new String(bArr2, i4, i2 - i4, this.f7197b.name());
                            this.f7199d = i3 + 1;
                            return str2;
                        }
                    }
                    f fVar = new f(this, (this.f7200e - this.f7199d) + 80);
                    while (true) {
                        byte[] bArr3 = this.f7198c;
                        int i5 = this.f7199d;
                        fVar.write(bArr3, i5, this.f7200e - i5);
                        this.f7200e = -1;
                        byte[] bArr4 = this.f7198c;
                        int read2 = this.f7196a.read(bArr4, 0, bArr4.length);
                        if (read2 != -1) {
                            this.f7199d = 0;
                            this.f7200e = read2;
                            int i6 = 0;
                            while (true) {
                                if (i6 != this.f7200e) {
                                    byte[] bArr5 = this.f7198c;
                                    if (bArr5[i6] == 10) {
                                        int i7 = this.f7199d;
                                        if (i6 != i7) {
                                            fVar.write(bArr5, i7, i6 - i7);
                                        }
                                        this.f7199d = i6 + 1;
                                        String fVar2 = fVar.toString();
                                        return fVar2;
                                    }
                                    i6++;
                                }
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                } else {
                    throw new IOException("LineReader is closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void close() {
        synchronized (this.f7196a) {
            try {
                if (this.f7198c != null) {
                    this.f7198c = null;
                    this.f7196a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public g(InputStream inputStream, int i2, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        } else if (i2 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(h.f7201a)) {
            this.f7196a = inputStream;
            this.f7197b = charset;
            this.f7198c = new byte[i2];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }
}
