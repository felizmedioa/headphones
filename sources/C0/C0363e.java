package c0;

import java.nio.ByteBuffer;

/* renamed from: c0.e  reason: case insensitive filesystem */
public class C0363e {

    /* renamed from: a  reason: collision with root package name */
    public int f4066a;

    /* renamed from: b  reason: collision with root package name */
    public ByteBuffer f4067b;

    /* renamed from: c  reason: collision with root package name */
    public int f4068c;

    /* renamed from: d  reason: collision with root package name */
    public int f4069d;

    public C0363e() {
        C0364f.a();
    }

    public void __reset() {
        b(0, (ByteBuffer) null);
    }

    public final int a(int i2) {
        if (i2 < this.f4069d) {
            return this.f4067b.getShort(this.f4068c + i2);
        }
        return 0;
    }

    public final void b(int i2, ByteBuffer byteBuffer) {
        this.f4067b = byteBuffer;
        if (byteBuffer != null) {
            this.f4066a = i2;
            int i3 = i2 - byteBuffer.getInt(i2);
            this.f4068c = i3;
            this.f4069d = this.f4067b.getShort(i3);
            return;
        }
        this.f4066a = 0;
        this.f4068c = 0;
        this.f4069d = 0;
    }
}
