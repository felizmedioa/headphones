package Q1;

import V1.e;
import V1.f;
import V1.g;
import java.util.List;

public final class v implements f {

    /* renamed from: e  reason: collision with root package name */
    public static final a f1511e = new a((g) null);

    /* renamed from: a  reason: collision with root package name */
    public final Object f1512a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1513b;

    /* renamed from: c  reason: collision with root package name */
    public final g f1514c;

    /* renamed from: d  reason: collision with root package name */
    public volatile List f1515d;

    public static final class a {
        public a(g gVar) {
        }
    }

    public v(Object obj, String str, g gVar, boolean z2) {
        l.checkNotNullParameter(str, "name");
        l.checkNotNullParameter(gVar, "variance");
        this.f1512a = obj;
        this.f1513b = str;
        this.f1514c = gVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (!l.a(this.f1512a, vVar.f1512a)) {
            return false;
        }
        if (l.a(this.f1513b, vVar.f1513b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        Object obj = this.f1512a;
        if (obj != null) {
            i2 = obj.hashCode();
        } else {
            i2 = 0;
        }
        return this.f1513b.hashCode() + (i2 * 31);
    }

    public final void setUpperBounds(List<? extends e> list) {
        l.checkNotNullParameter(list, "upperBounds");
        if (this.f1515d == null) {
            this.f1515d = list;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + this + "' have already been initialized.").toString());
    }

    public final String toString() {
        f1511e.getClass();
        l.checkNotNullParameter(this, "typeParameter");
        StringBuilder sb = new StringBuilder();
        int ordinal = this.f1514c.ordinal();
        if (ordinal == 1) {
            sb.append("in ");
        } else if (ordinal == 2) {
            sb.append("out ");
        }
        sb.append(this.f1513b);
        String sb2 = sb.toString();
        l.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public static /* synthetic */ void getUpperBounds$annotations() {
    }
}
