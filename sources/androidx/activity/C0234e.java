package androidx.activity;

import Q1.l;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;
import androidx.savedstate.a;

/* renamed from: androidx.activity.e  reason: case insensitive filesystem */
public final /* synthetic */ class C0234e implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2190a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2191b;

    public /* synthetic */ C0234e(int i2, Object obj) {
        this.f2190a = i2;
        this.f2191b = obj;
    }

    public final void onStateChanged(C0308x xVar, C0300o oVar) {
        Window window;
        View peekDecorView;
        Object obj = this.f2191b;
        switch (this.f2190a) {
            case 0:
                int i2 = ComponentActivity.f2157a;
                l.checkNotNullParameter(xVar, "<anonymous parameter 0>");
                l.checkNotNullParameter(oVar, "event");
                if (oVar == C0300o.ON_STOP && (window = ((ComponentActivity) obj).getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    return;
                }
                return;
            case 1:
                ComponentActivity.b((ComponentActivity) obj, xVar, oVar);
                return;
            default:
                int i3 = a.f3917g;
                a aVar = (a) obj;
                l.checkNotNullParameter(aVar, "this$0");
                l.checkNotNullParameter(xVar, "<anonymous parameter 0>");
                l.checkNotNullParameter(oVar, "event");
                if (oVar == C0300o.ON_START) {
                    aVar.f3923f = true;
                    return;
                } else if (oVar == C0300o.ON_STOP) {
                    aVar.f3923f = false;
                    return;
                } else {
                    return;
                }
        }
    }
}
