package androidx.viewpager2.adapter;

import S.C0167x0;
import android.widget.FrameLayout;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;
import java.lang.reflect.Method;

class FragmentStateAdapter$2 implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f3925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h f3926b;

    public FragmentStateAdapter$2(h hVar, i iVar) {
        this.f3926b = hVar;
        this.f3925a = iVar;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        h hVar = this.f3926b;
        if (!hVar.f3946d.J()) {
            xVar.getLifecycle().removeObserver(this);
            i iVar = this.f3925a;
            Method method = C0167x0.f1675a;
            if (((FrameLayout) iVar.f3700a).isAttachedToWindow()) {
                hVar.j(iVar);
            }
        }
    }
}
