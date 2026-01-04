package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

public final class G0 extends Writer {

    /* renamed from: a  reason: collision with root package name */
    public final String f3189a = "FragmentManager";

    /* renamed from: b  reason: collision with root package name */
    public final StringBuilder f3190b = new StringBuilder(128);

    public final void a() {
        StringBuilder sb = this.f3190b;
        if (sb.length() > 0) {
            Log.d(this.f3189a, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    public void close() {
        a();
    }

    public void flush() {
        a();
    }

    public void write(char[] cArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            char c3 = cArr[i2 + i4];
            if (c3 == 10) {
                a();
            } else {
                this.f3190b.append(c3);
            }
        }
    }
}
