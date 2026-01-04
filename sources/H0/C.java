package H0;

import T0.q;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import z0.C0828F;
import z0.C0831I;

public final class C implements C0831I, C0828F {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f1025a;

    /* renamed from: b  reason: collision with root package name */
    public final C0831I f1026b;

    public C(Resources resources, C0831I i2) {
        q.b(resources, "Argument must not be null");
        this.f1025a = resources;
        q.b(i2, "Argument must not be null");
        this.f1026b = i2;
    }

    public final int b() {
        return this.f1026b.b();
    }

    public final Class c() {
        return BitmapDrawable.class;
    }

    public final Object get() {
        return new BitmapDrawable(this.f1025a, (Bitmap) this.f1026b.get());
    }

    public void initialize() {
        C0831I i2 = this.f1026b;
        if (i2 instanceof C0828F) {
            ((C0828F) i2).initialize();
        }
    }

    public void recycle() {
        this.f1026b.recycle();
    }
}
