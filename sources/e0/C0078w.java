package E0;

import android.util.Log;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import x0.C0783a;

/* renamed from: E0.w  reason: case insensitive filesystem */
public final class C0078w implements e {

    /* renamed from: a  reason: collision with root package name */
    public final File f891a;

    /* renamed from: b  reason: collision with root package name */
    public final C0079x f892b;

    /* renamed from: c  reason: collision with root package name */
    public Object f893c;

    public C0078w(File file, C0079x xVar) {
        this.f891a = file;
        this.f892b = xVar;
    }

    public final Class a() {
        return this.f892b.a();
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public void cleanup() {
        Object obj = this.f893c;
        if (obj != null) {
            try {
                this.f892b.close(obj);
            } catch (IOException unused) {
            }
        }
    }

    public void loadData(i iVar, d dVar) {
        try {
            Object b3 = this.f892b.b(this.f891a);
            this.f893c = b3;
            dVar.onDataReady(b3);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("FileLoader", 3)) {
                Log.d("FileLoader", "Failed to open file", e2);
            }
            dVar.onLoadFailed(e2);
        }
    }

    public void cancel() {
    }
}
