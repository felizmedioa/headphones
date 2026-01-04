package com.bumptech.glide.load.data;

import I.c;
import java.io.FilterInputStream;
import java.io.InputStream;

public final class k extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f4215c = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* renamed from: d  reason: collision with root package name */
    public static final int f4216d = 31;

    /* renamed from: a  reason: collision with root package name */
    public final byte f4217a;

    /* renamed from: b  reason: collision with root package name */
    public int f4218b;

    public k(InputStream inputStream, int i2) {
        super(inputStream);
        if (i2 < -1 || i2 > 8) {
            throw new IllegalArgumentException(c.h(i2, "Cannot add invalid orientation: "));
        }
        this.f4217a = (byte) i2;
    }

    public void mark(int i2) {
        throw new UnsupportedOperationException();
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read() {
        int i2;
        int i3;
        int i4 = this.f4218b;
        if (i4 < 2 || i4 > (i3 = f4216d)) {
            i2 = super.read();
        } else if (i4 == i3) {
            i2 = this.f4217a;
        } else {
            i2 = f4215c[i4 - 2] & 255;
        }
        if (i2 != -1) {
            this.f4218b++;
        }
        return i2;
    }

    public void reset() {
        throw new UnsupportedOperationException();
    }

    public final long skip(long j2) {
        long skip = super.skip(j2);
        if (skip > 0) {
            this.f4218b = (int) (((long) this.f4218b) + skip);
        }
        return skip;
    }

    public final int read(byte[] bArr, int i2, int i3) {
        int i4;
        int i5 = this.f4218b;
        int i6 = f4216d;
        if (i5 > i6) {
            i4 = super.read(bArr, i2, i3);
        } else if (i5 == i6) {
            bArr[i2] = this.f4217a;
            i4 = 1;
        } else if (i5 < 2) {
            i4 = super.read(bArr, i2, 2 - i5);
        } else {
            int min = Math.min(i6 - i5, i3);
            System.arraycopy(f4215c, this.f4218b - 2, bArr, i2, min);
            i4 = min;
        }
        if (i4 > 0) {
            this.f4218b += i4;
        }
        return i4;
    }
}
