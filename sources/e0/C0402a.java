package e0;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: e0.a  reason: case insensitive filesystem */
public final class C0402a extends MediaDataSource {

    /* renamed from: a  reason: collision with root package name */
    public long f5048a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0408g f5049b;

    public C0402a(C0408g gVar) {
        this.f5049b = gVar;
    }

    public final long getSize() {
        return -1;
    }

    public final int readAt(long j2, byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        if (j2 < 0) {
            return -1;
        }
        try {
            long j3 = this.f5048a;
            if (j3 != j2) {
                if (j3 >= 0 && j2 >= j3 + ((long) this.f5049b.f5052a.available())) {
                    return -1;
                }
                this.f5049b.seek(j2);
                this.f5048a = j2;
            }
            if (i3 > this.f5049b.f5052a.available()) {
                i3 = this.f5049b.f5052a.available();
            }
            int read = this.f5049b.read(bArr, i2, i3);
            if (read >= 0) {
                this.f5048a += (long) read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f5048a = -1;
        return -1;
    }

    public void close() {
    }
}
