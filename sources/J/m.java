package J;

import android.content.res.Resources;
import java.util.Objects;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f1158a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources.Theme f1159b;

    public m(Resources resources, Resources.Theme theme) {
        this.f1158a = resources;
        this.f1159b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (!this.f1158a.equals(mVar.f1158a) || !Objects.equals(this.f1159b, mVar.f1159b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f1158a, this.f1159b});
    }
}
