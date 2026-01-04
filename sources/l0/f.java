package L0;

import J0.c;
import android.graphics.drawable.Drawable;
import w0.C0753f;

public class f extends c {
    public f(d dVar) {
        super(dVar);
    }

    public final int b() {
        k kVar = (k) ((d) this.f1179a).f1259a.f1258b;
        C0753f fVar = (C0753f) kVar.f1276a;
        return (fVar.f7302j.length * 4) + fVar.f7297d.limit() + fVar.f7301i.length + kVar.f1289o;
    }

    public final Class c() {
        return d.class;
    }

    public void initialize() {
        ((k) ((d) this.f1179a).f1259a.f1258b).f1287m.prepareToDraw();
    }

    public void recycle() {
        Drawable drawable = this.f1179a;
        ((d) drawable).stop();
        ((d) drawable).recycle();
    }
}
