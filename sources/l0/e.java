package L0;

import T0.c;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import w0.C0753f;
import x0.k;
import x0.n;
import z0.C0831I;

public class e implements n {
    public final boolean a(Object obj, File file, k kVar) {
        try {
            c.toFile(((C0753f) ((k) ((d) ((C0831I) obj).get()).f1259a.f1258b).f1276a).f7297d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e2);
            return false;
        }
    }

    public final int b(k kVar) {
        return 1;
    }
}
