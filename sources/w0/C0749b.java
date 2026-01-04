package w0;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* renamed from: w0.b  reason: case insensitive filesystem */
public interface C0749b {
    void advance();

    void clear();

    void resetFrameIndex();

    void setData(C0751d dVar, ByteBuffer byteBuffer);

    void setData(C0751d dVar, ByteBuffer byteBuffer, int i2);

    void setData(C0751d dVar, byte[] bArr);

    void setDefaultBitmapConfig(Bitmap.Config config);
}
