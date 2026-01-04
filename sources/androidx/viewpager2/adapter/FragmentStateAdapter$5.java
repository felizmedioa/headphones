package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;

class FragmentStateAdapter$5 implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Handler f3927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f3928b;

    public FragmentStateAdapter$5(Handler handler, c cVar) {
        this.f3927a = handler;
        this.f3928b = cVar;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        if (oVar == C0300o.ON_DESTROY) {
            this.f3927a.removeCallbacks(this.f3928b);
            xVar.getLifecycle().removeObserver(this);
        }
    }
}
