package H0;

import A0.d;
import T0.q;
import android.content.Context;
import android.content.res.Resources;
import x0.k;
import x0.m;
import z0.C0831I;

/* renamed from: H0.a  reason: case insensitive filesystem */
public class C0098a implements m {

    /* renamed from: a  reason: collision with root package name */
    public final m f1053a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f1054b;

    public C0098a(Context context, m mVar) {
        this(context.getResources(), mVar);
    }

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        C0831I a3 = this.f1053a.a(obj, i2, i3, kVar);
        if (a3 == null) {
            return null;
        }
        return new C(this.f1054b, a3);
    }

    public final boolean b(Object obj, k kVar) {
        return this.f1053a.b(obj, kVar);
    }

    @Deprecated
    public C0098a(Resources resources, d dVar, m mVar) {
        this(resources, mVar);
    }

    public C0098a(Resources resources, m mVar) {
        q.b(resources, "Argument must not be null");
        this.f1054b = resources;
        q.b(mVar, "Argument must not be null");
        this.f1053a = mVar;
    }
}
