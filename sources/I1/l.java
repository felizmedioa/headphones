package I1;

import P1.p;
import java.io.Serializable;

public final class l implements k, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final l f1126a = new Object();

    public final i b(j jVar) {
        Q1.l.checkNotNullParameter(jVar, "key");
        return null;
    }

    public final k f(j jVar) {
        Q1.l.checkNotNullParameter(jVar, "key");
        return this;
    }

    public final k g(k kVar) {
        Q1.l.checkNotNullParameter(kVar, "context");
        return kVar;
    }

    public final Object h(Object obj, p pVar) {
        Q1.l.checkNotNullParameter(pVar, "operation");
        return obj;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
