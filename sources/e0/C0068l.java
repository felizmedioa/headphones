package E0;

import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import x0.C0783a;

/* renamed from: E0.l  reason: case insensitive filesystem */
public final class C0068l implements e {

    /* renamed from: a  reason: collision with root package name */
    public final String f873a;

    /* renamed from: b  reason: collision with root package name */
    public final C0067k f874b;

    /* renamed from: c  reason: collision with root package name */
    public ByteArrayInputStream f875c;

    public C0068l(String str, C0067k kVar) {
        this.f873a = str;
        this.f874b = kVar;
    }

    public final Class a() {
        this.f874b.getClass();
        return InputStream.class;
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public void cleanup() {
        try {
            ((C0069m) this.f874b).close((Object) this.f875c);
        } catch (IOException unused) {
        }
    }

    public void loadData(i iVar, d dVar) {
        try {
            ByteArrayInputStream a3 = ((C0069m) this.f874b).a(this.f873a);
            this.f875c = a3;
            dVar.onDataReady(a3);
        } catch (IllegalArgumentException e2) {
            dVar.onLoadFailed(e2);
        }
    }

    public void cancel() {
    }
}
