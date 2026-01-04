package S;

import Q1.l;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.h;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;

public final /* synthetic */ class C implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1527a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1528b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1529c;

    public /* synthetic */ C(int i2, Object obj, Object obj2) {
        this.f1527a = i2;
        this.f1528b = obj;
        this.f1529c = obj2;
    }

    public final void onStateChanged(C0308x xVar, C0300o oVar) {
        Object obj = this.f1528b;
        Object obj2 = this.f1529c;
        switch (this.f1527a) {
            case 0:
                E e2 = (E) obj;
                e2.getClass();
                if (oVar == C0300o.ON_DESTROY) {
                    e2.removeMenuProvider((I) obj2);
                    return;
                }
                return;
            default:
                int i2 = ComponentActivity.f2157a;
                l.checkNotNullParameter(xVar, "<anonymous parameter 0>");
                l.checkNotNullParameter(oVar, "event");
                if (oVar == C0300o.ON_CREATE) {
                    ((OnBackPressedDispatcher) obj).setOnBackInvokedDispatcher(h.a((ComponentActivity) obj2));
                    return;
                }
                return;
        }
    }
}
