package W1;

import J1.f;
import P1.p;
import Q1.l;
import java.util.Iterator;

public final class g implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f1834a;

    public g(p pVar) {
        this.f1834a = pVar;
    }

    public final Iterator iterator() {
        p pVar = this.f1834a;
        l.checkNotNullParameter(pVar, "block");
        e eVar = new e();
        eVar.setNextStep(f.a(pVar, eVar, eVar));
        return eVar;
    }
}
