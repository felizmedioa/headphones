package O;

import android.os.Trace;

public abstract class n {
    public static void a(String str, int i2) {
        Trace.beginAsyncSection(str, i2);
    }

    public static void b(String str, int i2) {
        Trace.endAsyncSection(str, i2);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }

    public static void d(String str, long j2) {
        Trace.setCounter(str, j2);
    }
}
