package j0;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: j0.a  reason: case insensitive filesystem */
public abstract class C0486a {
    public static void enableDebugLogging(boolean z2) {
        C0488c.f5573c = z2;
    }

    public abstract void destroyLoader(int i2);

    @Deprecated
    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract void markForRedelivery();
}
