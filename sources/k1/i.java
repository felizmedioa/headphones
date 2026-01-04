package K1;

import I1.e;
import I1.k;
import I1.l;

public abstract class i extends a {
    public i(e eVar) {
        super(eVar);
        if (eVar != null && eVar.e() != l.f1126a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    public final k e() {
        return l.f1126a;
    }
}
