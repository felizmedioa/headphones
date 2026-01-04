package I0;

import com.bumptech.glide.load.data.f;
import com.bumptech.glide.load.data.g;
import java.nio.ByteBuffer;

public class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f1115a;

    /* renamed from: I0.a$a  reason: collision with other inner class name */
    public static class C0003a implements f {
        public final Class a() {
            return ByteBuffer.class;
        }

        public final g b(Object obj) {
            return new a((ByteBuffer) obj);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f1115a = byteBuffer;
    }

    public final Object a() {
        ByteBuffer byteBuffer = this.f1115a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    public void cleanup() {
    }
}
