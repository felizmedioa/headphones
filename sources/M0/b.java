package M0;

import A0.d;
import H0.C;
import T0.q;
import android.content.Context;
import android.content.res.Resources;
import x0.k;
import z0.C0831I;

public class b implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f1302a;

    public b(Context context) {
        this(context.getResources());
    }

    public final C0831I a(C0831I i2, k kVar) {
        if (i2 == null) {
            return null;
        }
        return new C(this.f1302a, i2);
    }

    @Deprecated
    public b(Resources resources, d dVar) {
        this(resources);
    }

    public b(Resources resources) {
        q.b(resources, "Argument must not be null");
        this.f1302a = resources;
    }
}
