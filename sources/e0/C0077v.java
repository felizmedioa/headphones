package E0;

import android.os.ParcelFileDescriptor;
import java.io.File;

/* renamed from: E0.v  reason: case insensitive filesystem */
public final class C0077v implements C0079x {
    public final Class a() {
        return ParcelFileDescriptor.class;
    }

    public final Object b(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    public void close(ParcelFileDescriptor parcelFileDescriptor) {
        parcelFileDescriptor.close();
    }
}
