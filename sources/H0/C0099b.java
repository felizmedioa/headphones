package H0;

import A0.d;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import x0.k;
import x0.n;
import z0.C0831I;

/* renamed from: H0.b  reason: case insensitive filesystem */
public class C0099b implements n {

    /* renamed from: a  reason: collision with root package name */
    public final d f1055a;

    /* renamed from: b  reason: collision with root package name */
    public final n f1056b;

    public C0099b(d dVar, n nVar) {
        this.f1055a = dVar;
        this.f1056b = nVar;
    }

    public final boolean a(Object obj, File file, k kVar) {
        return this.f1056b.a(new C0102e(((BitmapDrawable) ((C0831I) obj).get()).getBitmap(), this.f1055a), file, kVar);
    }

    public final int b(k kVar) {
        return this.f1056b.b(kVar);
    }
}
