package com.bumptech.glide.load.data;

import A0.b;
import A0.l;
import java.io.OutputStream;

public final class c extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f4208a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f4209b;

    /* renamed from: c  reason: collision with root package name */
    public final b f4210c;

    /* renamed from: d  reason: collision with root package name */
    public int f4211d;

    public c(OutputStream outputStream, b bVar) {
        this.f4208a = outputStream;
        this.f4210c = bVar;
        this.f4209b = (byte[]) ((l) bVar).c(65536, byte[].class);
    }

    /* JADX INFO: finally extract failed */
    public void close() {
        OutputStream outputStream = this.f4208a;
        try {
            flush();
            outputStream.close();
            byte[] bArr = this.f4209b;
            if (bArr != null) {
                this.f4210c.put(bArr);
                this.f4209b = null;
            }
        } catch (Throwable th) {
            outputStream.close();
            throw th;
        }
    }

    public void flush() {
        int i2 = this.f4211d;
        OutputStream outputStream = this.f4208a;
        if (i2 > 0) {
            outputStream.write(this.f4209b, 0, i2);
            this.f4211d = 0;
        }
        outputStream.flush();
    }

    public void write(int i2) {
        byte[] bArr = this.f4209b;
        int i3 = this.f4211d;
        int i4 = i3 + 1;
        this.f4211d = i4;
        bArr[i3] = (byte) i2;
        if (i4 == bArr.length && i4 > 0) {
            this.f4208a.write(bArr, 0, i4);
            this.f4211d = 0;
        }
    }

    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i2, int i3) {
        int i4 = 0;
        do {
            int i5 = i3 - i4;
            int i6 = i2 + i4;
            int i7 = this.f4211d;
            OutputStream outputStream = this.f4208a;
            if (i7 != 0 || i5 < this.f4209b.length) {
                int min = Math.min(i5, this.f4209b.length - i7);
                System.arraycopy(bArr, i6, this.f4209b, this.f4211d, min);
                int i8 = this.f4211d + min;
                this.f4211d = i8;
                i4 += min;
                byte[] bArr2 = this.f4209b;
                if (i8 == bArr2.length && i8 > 0) {
                    outputStream.write(bArr2, 0, i8);
                    this.f4211d = 0;
                    continue;
                }
            } else {
                outputStream.write(bArr, i6, i5);
                return;
            }
        } while (i4 < i3);
    }
}
