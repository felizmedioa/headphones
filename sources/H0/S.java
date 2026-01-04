package H0;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

public final class S extends MediaDataSource {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f1045a;

    public S(ByteBuffer byteBuffer) {
        this.f1045a = byteBuffer;
    }

    public final long getSize() {
        return (long) this.f1045a.limit();
    }

    public final int readAt(long j2, byte[] bArr, int i2, int i3) {
        if (j2 >= ((long) this.f1045a.limit())) {
            return -1;
        }
        this.f1045a.position((int) j2);
        int min = Math.min(i3, this.f1045a.remaining());
        this.f1045a.get(bArr, i2, min);
        return min;
    }

    public void close() {
    }
}
