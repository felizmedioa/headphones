package x0;

import java.io.IOException;

/* renamed from: x0.d  reason: case insensitive filesystem */
public final class C0786d extends IOException {
    public C0786d(int i2) {
        this("Http request failed", i2);
    }

    @Deprecated
    public C0786d(String str) {
        this(str, -1);
    }

    public C0786d(String str, int i2) {
        this(str, i2, (Throwable) null);
    }

    public C0786d(String str, int i2, Throwable th) {
        super(str + ", status code: " + i2, th);
    }
}
