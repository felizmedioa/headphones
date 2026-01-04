package androidx.fragment.app;

import android.view.View;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;

class Fragment$6 implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f3136a;

    public Fragment$6(D d3) {
        this.f3136a = d3;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        View view;
        if (oVar == C0300o.ON_STOP && (view = this.f3136a.f3082I) != null) {
            view.cancelPendingInputEvents();
        }
    }
}
