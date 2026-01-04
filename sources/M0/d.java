package M0;

import T0.b;
import T0.c;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import w0.C0753f;
import x0.k;
import z0.C0831I;

public class d implements e {
    public final C0831I a(C0831I i2, k kVar) {
        b bVar;
        byte[] bArr;
        ByteBuffer asReadOnlyBuffer = ((C0753f) ((L0.k) ((L0.d) i2.get()).f1259a.f1258b).f1276a).f7297d.asReadOnlyBuffer();
        AtomicReference atomicReference = c.f1724a;
        if (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) {
            bVar = null;
        } else {
            bVar = new b(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
        }
        if (bVar != null && bVar.f1721a == 0 && bVar.f1722b == ((byte[]) bVar.f1723c).length) {
            bArr = asReadOnlyBuffer.array();
        } else {
            ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
            ByteBuffer byteBuffer = (ByteBuffer) asReadOnlyBuffer2.position(0);
            asReadOnlyBuffer2.get(bArr2);
            bArr = bArr2;
        }
        return new I0.b(bArr);
    }
}
