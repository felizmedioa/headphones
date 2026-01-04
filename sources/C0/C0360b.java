package c0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: c0.b  reason: case insensitive filesystem */
public class C0360b {

    /* renamed from: a  reason: collision with root package name */
    public ByteBuffer f4058a;

    /* renamed from: b  reason: collision with root package name */
    public int f4059b;

    /* renamed from: c  reason: collision with root package name */
    public int f4060c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f4061d;

    /* renamed from: e  reason: collision with root package name */
    public int f4062e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4063f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4064g;
    public final a h;

    /* renamed from: c0.b$b  reason: collision with other inner class name */
    public static final class C0011b extends a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0011b f4065a = new C0011b();

        public final ByteBuffer a(int i2) {
            return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public C0360b(int i2, a aVar) {
        this(i2, aVar, (ByteBuffer) null, C0364f.a());
    }

    public void Nested(int i2) {
        if (i2 != this.f4058a.capacity() - this.f4059b) {
            throw new AssertionError("FlatBuffers: struct must be serialized inline.");
        }
    }

    public final void a(int i2, boolean z2) {
        int i3;
        int i4 = this.f4060c;
        if (z2) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        prep(i4, i3 + 4);
        addOffset(i2);
        if (z2) {
            addInt(this.f4058a.capacity() - this.f4059b);
        }
        this.f4058a.position(this.f4059b);
        this.f4064g = true;
    }

    public void addBoolean(boolean z2) {
        prep(1, 0);
        putBoolean(z2);
    }

    public void addByte(byte b3) {
        prep(1, 0);
        putByte(b3);
    }

    public void addDouble(double d3) {
        prep(8, 0);
        putDouble(d3);
    }

    public void addFloat(float f2) {
        prep(4, 0);
        putFloat(f2);
    }

    public void addInt(int i2) {
        prep(4, 0);
        putInt(i2);
    }

    public void addLong(long j2) {
        prep(8, 0);
        putLong(j2);
    }

    public void addOffset(int i2) {
        prep(4, 0);
        putInt(((this.f4058a.capacity() - this.f4059b) - i2) + 4);
    }

    public void addShort(short s2) {
        prep(2, 0);
        putShort(s2);
    }

    public void addStruct(int i2, int i3, int i4) {
        if (i3 != i4) {
            Nested(i3);
            slot(i2);
        }
    }

    public final void b(String str, int i2, boolean z2) {
        int i3;
        int i4 = this.f4060c;
        if (z2) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        prep(i4, i3 + 8);
        if (str.length() == 4) {
            for (int i5 = 3; i5 >= 0; i5--) {
                addByte((byte) str.charAt(i5));
            }
            a(i2, z2);
            return;
        }
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    }

    public void clear() {
        this.f4059b = this.f4058a.capacity();
        this.f4058a.clear();
        this.f4060c = 1;
        while (true) {
            int i2 = this.f4062e;
            if (i2 > 0) {
                int[] iArr = this.f4061d;
                int i3 = i2 - 1;
                this.f4062e = i3;
                iArr[i3] = 0;
            } else {
                this.f4062e = 0;
                this.f4063f = false;
                this.f4064g = false;
                return;
            }
        }
    }

    public void finish(int i2) {
        a(i2, false);
    }

    public void finishSizePrefixed(int i2) {
        a(i2, true);
    }

    public void finished() {
        if (!this.f4064g) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public void notNested() {
        if (this.f4063f) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    public void pad(int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            ByteBuffer byteBuffer = this.f4058a;
            int i4 = this.f4059b - 1;
            this.f4059b = i4;
            byteBuffer.put(i4, (byte) 0);
        }
    }

    public void prep(int i2, int i3) {
        int i4;
        if (i2 > this.f4060c) {
            this.f4060c = i2;
        }
        int i5 = ((~((this.f4058a.capacity() - this.f4059b) + i3)) + 1) & (i2 - 1);
        while (this.f4059b < i5 + i2 + i3) {
            int capacity = this.f4058a.capacity();
            ByteBuffer byteBuffer = this.f4058a;
            int capacity2 = byteBuffer.capacity();
            if ((-1073741824 & capacity2) == 0) {
                if (capacity2 == 0) {
                    i4 = 1;
                } else {
                    i4 = capacity2 << 1;
                }
                byteBuffer.position(0);
                a aVar = this.h;
                ByteBuffer a3 = aVar.a(i4);
                a3.position(a3.clear().capacity() - capacity2);
                a3.put(byteBuffer);
                this.f4058a = a3;
                if (byteBuffer != a3) {
                    aVar.releaseByteBuffer(byteBuffer);
                }
                this.f4059b = (this.f4058a.capacity() - capacity) + this.f4059b;
            } else {
                throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
            }
        }
        pad(i5);
    }

    public void putBoolean(boolean z2) {
        ByteBuffer byteBuffer = this.f4058a;
        int i2 = this.f4059b - 1;
        this.f4059b = i2;
        byteBuffer.put(i2, z2 ? (byte) 1 : 0);
    }

    public void putByte(byte b3) {
        ByteBuffer byteBuffer = this.f4058a;
        int i2 = this.f4059b - 1;
        this.f4059b = i2;
        byteBuffer.put(i2, b3);
    }

    public void putDouble(double d3) {
        ByteBuffer byteBuffer = this.f4058a;
        int i2 = this.f4059b - 8;
        this.f4059b = i2;
        byteBuffer.putDouble(i2, d3);
    }

    public void putFloat(float f2) {
        ByteBuffer byteBuffer = this.f4058a;
        int i2 = this.f4059b - 4;
        this.f4059b = i2;
        byteBuffer.putFloat(i2, f2);
    }

    public void putInt(int i2) {
        ByteBuffer byteBuffer = this.f4058a;
        int i3 = this.f4059b - 4;
        this.f4059b = i3;
        byteBuffer.putInt(i3, i2);
    }

    public void putLong(long j2) {
        ByteBuffer byteBuffer = this.f4058a;
        int i2 = this.f4059b - 8;
        this.f4059b = i2;
        byteBuffer.putLong(i2, j2);
    }

    public void putShort(short s2) {
        ByteBuffer byteBuffer = this.f4058a;
        int i2 = this.f4059b - 2;
        this.f4059b = i2;
        byteBuffer.putShort(i2, s2);
    }

    public void required(int i2, int i3) {
        int capacity = this.f4058a.capacity() - i2;
        if (this.f4058a.getShort((capacity - this.f4058a.getInt(capacity)) + i3) == 0) {
            throw new AssertionError("FlatBuffers: field " + i3 + " must be set");
        }
    }

    public void slot(int i2) {
        this.f4061d[i2] = this.f4058a.capacity() - this.f4059b;
    }

    public void startTable(int i2) {
        notNested();
        int[] iArr = this.f4061d;
        if (iArr == null || iArr.length < i2) {
            this.f4061d = new int[i2];
        }
        this.f4062e = i2;
        Arrays.fill(this.f4061d, 0, i2, 0);
        this.f4063f = true;
        this.f4058a.capacity();
    }

    public void startVector(int i2, int i3, int i4) {
        notNested();
        int i5 = i2 * i3;
        prep(4, i5);
        prep(i4, i5);
        this.f4063f = true;
    }

    public C0360b(int i2, a aVar, ByteBuffer byteBuffer, C0364f fVar) {
        this.f4060c = 1;
        this.f4061d = null;
        this.f4062e = 0;
        this.f4063f = false;
        this.f4064g = false;
        i2 = i2 <= 0 ? 1 : i2;
        this.h = aVar;
        if (byteBuffer != null) {
            this.f4058a = byteBuffer;
            byteBuffer.clear();
            this.f4058a.order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f4058a = aVar.a(i2);
        }
        this.f4059b = this.f4058a.capacity();
    }

    public void addBoolean(int i2, boolean z2, boolean z3) {
        if (z2 != z3) {
            addBoolean(z2);
            slot(i2);
        }
    }

    public void addByte(int i2, byte b3, int i3) {
        if (b3 != i3) {
            addByte(b3);
            slot(i2);
        }
    }

    public void addDouble(int i2, double d3, double d4) {
        if (d3 != d4) {
            addDouble(d3);
            slot(i2);
        }
    }

    public void addFloat(int i2, float f2, double d3) {
        if (((double) f2) != d3) {
            addFloat(f2);
            slot(i2);
        }
    }

    public void addInt(int i2, int i3, int i4) {
        if (i3 != i4) {
            addInt(i3);
            slot(i2);
        }
    }

    public void addLong(int i2, long j2, long j3) {
        if (j2 != j3) {
            addLong(j2);
            slot(i2);
        }
    }

    public void addShort(int i2, short s2, int i3) {
        if (s2 != i3) {
            addShort(s2);
            slot(i2);
        }
    }

    public void finish(int i2, String str) {
        b(str, i2, false);
    }

    public void finishSizePrefixed(int i2, String str) {
        b(str, i2, true);
    }

    public void addOffset(int i2, int i3, int i4) {
        if (i3 != i4) {
            addOffset(i3);
            slot(i2);
        }
    }

    public C0360b(int i2) {
        this(i2, C0011b.f4065a, (ByteBuffer) null, C0364f.a());
    }

    public C0360b() {
        this(1024);
    }

    public C0360b(ByteBuffer byteBuffer, a aVar) {
        this(byteBuffer.capacity(), aVar, byteBuffer, C0364f.a());
    }

    public C0360b(ByteBuffer byteBuffer) {
        this(byteBuffer, (a) new C0011b());
    }

    /* renamed from: c0.b$a */
    public static abstract class a {
        public abstract ByteBuffer a(int i2);

        public void releaseByteBuffer(ByteBuffer byteBuffer) {
        }
    }
}
