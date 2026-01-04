package E0;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* renamed from: E0.m  reason: case insensitive filesystem */
public final class C0069m implements C0067k {
    public final ByteArrayInputStream a(String str) {
        if (str.startsWith("data:image")) {
            int indexOf = str.indexOf(44);
            if (indexOf == -1) {
                throw new IllegalArgumentException("Missing comma in data URL.");
            } else if (str.substring(0, indexOf).endsWith(";base64")) {
                return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
            } else {
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        } else {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
    }

    public void close(InputStream inputStream) {
        inputStream.close();
    }
}
