package E0;

import T0.c;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import x0.C0785c;
import x0.k;

/* renamed from: E0.h  reason: case insensitive filesystem */
public class C0064h implements C0785c {
    public final boolean a(Object obj, File file, k kVar) {
        try {
            c.toFile((ByteBuffer) obj, file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e2);
            return false;
        }
    }
}
