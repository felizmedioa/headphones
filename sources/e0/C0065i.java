package E0;

import T0.c;
import android.util.Log;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import x0.C0783a;

/* renamed from: E0.i  reason: case insensitive filesystem */
public final class C0065i implements e {

    /* renamed from: a  reason: collision with root package name */
    public final File f872a;

    public C0065i(File file) {
        this.f872a = file;
    }

    public final Class a() {
        return ByteBuffer.class;
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public void loadData(i iVar, d dVar) {
        try {
            dVar.onDataReady(c.a(this.f872a));
        } catch (IOException e2) {
            if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e2);
            }
            dVar.onLoadFailed(e2);
        }
    }

    public void cancel() {
    }

    public void cleanup() {
    }
}
