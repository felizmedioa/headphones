package L0;

import A0.b;
import Y1.H;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import x0.C0788f;
import x0.k;
import x0.m;
import z0.C0831I;

public class n implements m {

    /* renamed from: a  reason: collision with root package name */
    public final List f1295a;

    /* renamed from: b  reason: collision with root package name */
    public final m f1296b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1297c;

    public n(List<C0788f> list, m mVar, b bVar) {
        this.f1295a = list;
        this.f1296b = mVar;
        this.f1297c = bVar;
    }

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        byte[] bArr;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e2);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f1296b.a(ByteBuffer.wrap(bArr), i2, i3, kVar);
    }

    public final boolean b(Object obj, k kVar) {
        InputStream inputStream = (InputStream) obj;
        if (((Boolean) kVar.b(m.f1294b)).booleanValue() || H.w(this.f1295a, inputStream, this.f1297c) != ImageHeaderParser$ImageType.GIF) {
            return false;
        }
        return true;
    }
}
