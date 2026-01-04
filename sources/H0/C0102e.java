package H0;

import A0.d;
import T0.q;
import T0.s;
import android.graphics.Bitmap;
import z0.C0828F;
import z0.C0831I;

/* renamed from: H0.e  reason: case insensitive filesystem */
public class C0102e implements C0831I, C0828F {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f1061a;

    /* renamed from: b  reason: collision with root package name */
    public final d f1062b;

    public C0102e(Bitmap bitmap, d dVar) {
        q.b(bitmap, "Bitmap must not be null");
        this.f1061a = bitmap;
        q.b(dVar, "BitmapPool must not be null");
        this.f1062b = dVar;
    }

    public static C0102e a(Bitmap bitmap, d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new C0102e(bitmap, dVar);
    }

    public final int b() {
        return s.b(this.f1061a);
    }

    public final Class c() {
        return Bitmap.class;
    }

    public final Object get() {
        return this.f1061a;
    }

    public void initialize() {
        this.f1061a.prepareToDraw();
    }

    public void recycle() {
        this.f1062b.put(this.f1061a);
    }
}
