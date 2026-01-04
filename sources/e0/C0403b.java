package e0;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: e0.b  reason: case insensitive filesystem */
public class C0403b extends InputStream implements DataInput {

    /* renamed from: e  reason: collision with root package name */
    public static final ByteOrder f5050e = ByteOrder.LITTLE_ENDIAN;

    /* renamed from: f  reason: collision with root package name */
    public static final ByteOrder f5051f = ByteOrder.BIG_ENDIAN;

    /* renamed from: a  reason: collision with root package name */
    public final DataInputStream f5052a;

    /* renamed from: b  reason: collision with root package name */
    public ByteOrder f5053b;

    /* renamed from: c  reason: collision with root package name */
    public int f5054c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f5055d;

    public C0403b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }

    public final int available() {
        return this.f5052a.available();
    }

    public void mark(int i2) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    public final int read() {
        this.f5054c++;
        return this.f5052a.read();
    }

    public final boolean readBoolean() {
        this.f5054c++;
        return this.f5052a.readBoolean();
    }

    public final byte readByte() {
        this.f5054c++;
        int read = this.f5052a.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final char readChar() {
        this.f5054c += 2;
        return this.f5052a.readChar();
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public void readFully(byte[] bArr, int i2, int i3) {
        this.f5054c += i3;
        this.f5052a.readFully(bArr, i2, i3);
    }

    public final int readInt() {
        this.f5054c += 4;
        DataInputStream dataInputStream = this.f5052a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            ByteOrder byteOrder = this.f5053b;
            if (byteOrder == f5050e) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == f5051f) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f5053b);
        }
        throw new EOFException();
    }

    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    public final long readLong() {
        long j2;
        long j3;
        this.f5054c += 8;
        DataInputStream dataInputStream = this.f5052a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            ByteOrder byteOrder = this.f5053b;
            if (byteOrder == f5050e) {
                j2 = (((long) read8) << 56) + (((long) read7) << 48) + (((long) read6) << 40) + (((long) read5) << 32) + (((long) read4) << 24) + (((long) read3) << 16) + (((long) read2) << 8);
                j3 = (long) read;
            } else if (byteOrder == f5051f) {
                j2 = (((long) read) << 56) + (((long) read2) << 48) + (((long) read3) << 40) + (((long) read4) << 32) + (((long) read5) << 24) + (((long) read6) << 16) + (((long) read7) << 8);
                j3 = (long) read8;
            } else {
                throw new IOException("Invalid byte order: " + this.f5053b);
            }
            return j2 + j3;
        }
        throw new EOFException();
    }

    public final short readShort() {
        this.f5054c += 2;
        DataInputStream dataInputStream = this.f5052a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f5053b;
            if (byteOrder == f5050e) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == f5051f) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f5053b);
        }
        throw new EOFException();
    }

    public final String readUTF() {
        this.f5054c += 2;
        return this.f5052a.readUTF();
    }

    public final int readUnsignedByte() {
        this.f5054c++;
        return this.f5052a.readUnsignedByte();
    }

    public final int readUnsignedShort() {
        this.f5054c += 2;
        DataInputStream dataInputStream = this.f5052a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f5053b;
            if (byteOrder == f5050e) {
                return (read2 << 8) + read;
            }
            if (byteOrder == f5051f) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f5053b);
        }
        throw new EOFException();
    }

    public void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.f5053b = byteOrder;
    }

    public final int skipBytes(int i2) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public void skipFully(int i2) {
        int i3 = 0;
        while (i3 < i2) {
            DataInputStream dataInputStream = this.f5052a;
            int i4 = i2 - i3;
            int skip = (int) dataInputStream.skip((long) i4);
            if (skip <= 0) {
                if (this.f5055d == null) {
                    this.f5055d = new byte[8192];
                }
                skip = dataInputStream.read(this.f5055d, 0, Math.min(8192, i4));
                if (skip == -1) {
                    throw new EOFException("Reached EOF while skipping " + i2 + " bytes.");
                }
            }
            i3 += skip;
        }
        this.f5054c += i3;
    }

    public C0403b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public C0403b(InputStream inputStream, ByteOrder byteOrder) {
        this.f5053b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f5052a = dataInputStream;
        dataInputStream.mark(0);
        this.f5054c = 0;
        this.f5053b = byteOrder;
    }

    public final int read(byte[] bArr, int i2, int i3) {
        int read = this.f5052a.read(bArr, i2, i3);
        this.f5054c += read;
        return read;
    }

    public void readFully(byte[] bArr) {
        this.f5054c += bArr.length;
        this.f5052a.readFully(bArr);
    }
}
