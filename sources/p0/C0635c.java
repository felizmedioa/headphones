package p0;

import android.os.Trace;

/* renamed from: p0.c  reason: case insensitive filesystem */
public abstract class C0635c {
    public static void beginAsyncSection(String str, int i2) {
        Trace.beginAsyncSection(str, i2);
    }

    public static void endAsyncSection(String str, int i2) {
        Trace.endAsyncSection(str, i2);
    }

    public static void setCounter(String str, int i2) {
        Trace.setCounter(str, (long) i2);
    }
}
