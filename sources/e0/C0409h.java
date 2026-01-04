package e0;

import android.system.Os;
import java.io.FileDescriptor;

/* renamed from: e0.h  reason: case insensitive filesystem */
public abstract class C0409h {
    public static void a(FileDescriptor fileDescriptor) {
        Os.close(fileDescriptor);
    }

    public static FileDescriptor b(FileDescriptor fileDescriptor) {
        return Os.dup(fileDescriptor);
    }

    public static long c(FileDescriptor fileDescriptor, long j2, int i2) {
        return Os.lseek(fileDescriptor, j2, i2);
    }
}
