package n1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.c;

public final class n extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f6309a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f6310b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ w f6311c;

    public n(w wVar, boolean z2, c cVar) {
        this.f6311c = wVar;
        this.f6309a = z2;
        this.f6310b = cVar;
    }

    public void onAnimationEnd(Animator animator) {
        w wVar = this.f6311c;
        wVar.f6358r = 0;
        wVar.f6352l = null;
        c cVar = this.f6310b;
        if (cVar != null) {
            cVar.onShown();
        }
    }

    public void onAnimationStart(Animator animator) {
        w wVar = this.f6311c;
        wVar.f6362v.internalSetVisibility(0, this.f6309a);
        wVar.f6358r = 2;
        wVar.f6352l = animator;
    }
}
