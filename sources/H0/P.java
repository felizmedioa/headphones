package H0;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import x0.C0791i;

public final class P implements C0791i {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f1044a = ByteBuffer.allocate(4);

    public void update(byte[] bArr, Integer num, MessageDigest messageDigest) {
        if (num != null) {
            messageDigest.update(bArr);
            synchronized (this.f1044a) {
                this.f1044a.position(0);
                messageDigest.update(this.f1044a.putInt(num.intValue()).array());
            }
        }
    }
}
