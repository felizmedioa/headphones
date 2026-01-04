package S;

import Q1.l;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;

public final /* synthetic */ class B implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ E f1523a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0301p f1524b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ I f1525c;

    public /* synthetic */ B(E e2, C0301p pVar, I i2) {
        this.f1523a = e2;
        this.f1524b = pVar;
        this.f1525c = i2;
    }

    public final void onStateChanged(C0308x xVar, C0300o oVar) {
        C0300o oVar2;
        E e2 = this.f1523a;
        C0300o.Companion.getClass();
        C0301p pVar = this.f1524b;
        l.checkNotNullParameter(pVar, "state");
        int ordinal = pVar.ordinal();
        C0300o oVar3 = null;
        if (ordinal == 2) {
            oVar2 = C0300o.ON_CREATE;
        } else if (ordinal == 3) {
            oVar2 = C0300o.ON_START;
        } else if (ordinal != 4) {
            oVar2 = null;
        } else {
            oVar2 = C0300o.ON_RESUME;
        }
        I i2 = this.f1525c;
        if (oVar == oVar2) {
            e2.addMenuProvider(i2);
            return;
        }
        C0300o oVar4 = C0300o.ON_DESTROY;
        if (oVar == oVar4) {
            e2.removeMenuProvider(i2);
            return;
        }
        l.checkNotNullParameter(pVar, "state");
        int ordinal2 = pVar.ordinal();
        if (ordinal2 == 2) {
            oVar3 = oVar4;
        } else if (ordinal2 == 3) {
            oVar3 = C0300o.ON_STOP;
        } else if (ordinal2 == 4) {
            oVar3 = C0300o.ON_PAUSE;
        }
        if (oVar == oVar3) {
            e2.f1533b.remove(i2);
            e2.f1532a.run();
        }
    }
}
