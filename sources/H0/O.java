package H0;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import x0.C0791i;

public final class O implements C0791i {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f1043a = ByteBuffer.allocate(8);

    public void update(byte[] bArr, Long l2, MessageDigest messageDigest) {
        messageDigest.update(bArr);
        synchronized (this.f1043a) {
            this.f1043a.position(0);
            messageDigest.update(this.f1043a.putLong(l2.longValue()).array());
        }
    }
}
