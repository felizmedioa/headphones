package L0;

import A0.d;
import android.graphics.Bitmap;
import w0.C0748a;

public final class b implements C0748a {

    /* renamed from: a  reason: collision with root package name */
    public final d f1255a;

    /* renamed from: b  reason: collision with root package name */
    public final A0.b f1256b;

    public b(d dVar) {
        this(dVar, (A0.b) null);
    }

    public void release(Bitmap bitmap) {
        this.f1255a.put(bitmap);
    }

    public b(d dVar, A0.b bVar) {
        this.f1255a = dVar;
        this.f1256b = bVar;
    }

    public void release(byte[] bArr) {
        A0.b bVar = this.f1256b;
        if (bVar != null) {
            bVar.put(bArr);
        }
    }

    public void release(int[] iArr) {
        A0.b bVar = this.f1256b;
        if (bVar != null) {
            bVar.put(iArr);
        }
    }
}
