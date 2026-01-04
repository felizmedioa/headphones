package E0;

import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import x0.C0783a;

/* renamed from: E0.f  reason: case insensitive filesystem */
public final class C0062f implements e {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f870a;

    /* renamed from: b  reason: collision with root package name */
    public final C0061e f871b;

    public C0062f(byte[] bArr, C0061e eVar) {
        this.f870a = bArr;
        this.f871b = eVar;
    }

    public final Class a() {
        return this.f871b.a();
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public void loadData(i iVar, d dVar) {
        dVar.onDataReady(this.f871b.b(this.f870a));
    }

    public void cancel() {
    }

    public void cleanup() {
    }
}
