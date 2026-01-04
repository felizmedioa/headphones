package androidx.emoji2.text;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class C implements D {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f2979a;

    public C(ByteBuffer byteBuffer) {
        this.f2979a = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    public void skip(int i2) {
        ByteBuffer byteBuffer = this.f2979a;
        byteBuffer.position(byteBuffer.position() + i2);
    }
}
