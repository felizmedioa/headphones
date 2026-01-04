package v0;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

public final class f extends ByteArrayOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f7195a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(g gVar, int i2) {
        super(i2);
        this.f7195a = gVar;
    }

    public final String toString() {
        int i2 = this.count;
        if (i2 > 0 && this.buf[i2 - 1] == 13) {
            i2--;
        }
        try {
            return new String(this.buf, 0, i2, this.f7195a.f7197b.name());
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }
}
