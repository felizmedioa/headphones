package E0;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* renamed from: E0.y  reason: case insensitive filesystem */
public final class C0080y implements C0079x {
    public final Class a() {
        return InputStream.class;
    }

    public final Object b(File file) {
        return new FileInputStream(file);
    }

    public void close(InputStream inputStream) {
        inputStream.close();
    }
}
