package F1;

import Q1.l;

public abstract class k {
    public static final i a(Throwable th) {
        l.checkNotNullParameter(th, "exception");
        return new i(th);
    }

    public static final void throwOnFailure(Object obj) {
        if (obj instanceof i) {
            throw ((i) obj).f936a;
        }
    }
}
