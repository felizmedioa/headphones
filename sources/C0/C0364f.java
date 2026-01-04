package c0;

import java.nio.ByteBuffer;

/* renamed from: c0.f  reason: case insensitive filesystem */
public abstract class C0364f {

    /* renamed from: a  reason: collision with root package name */
    public static C0364f f4070a;

    public static C0364f a() {
        if (f4070a == null) {
            f4070a = new h();
        }
        return f4070a;
    }

    public static void setDefault(C0364f fVar) {
        f4070a = fVar;
    }

    public abstract void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer);
}
