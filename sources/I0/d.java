package i0;

import Q1.l;
import androidx.lifecycle.V;
import androidx.lifecycle.Y;

public final class d implements Y {

    /* renamed from: a  reason: collision with root package name */
    public final g[] f5562a;

    public d(g... gVarArr) {
        l.checkNotNullParameter(gVarArr, "initializers");
        this.f5562a = gVarArr;
    }

    public final V a(Class cls) {
        l.checkNotNullParameter(cls, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public final V b(Class cls, f fVar) {
        l.checkNotNullParameter(cls, "modelClass");
        l.checkNotNullParameter(fVar, "extras");
        V v2 = null;
        for (g gVar : this.f5562a) {
            if (l.a(gVar.f5564a, cls)) {
                Object g2 = gVar.f5565b.g(fVar);
                if (g2 instanceof V) {
                    v2 = (V) g2;
                } else {
                    v2 = null;
                }
            }
        }
        if (v2 != null) {
            return v2;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }
}
