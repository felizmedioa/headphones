package n1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.c;

public final class m extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6305a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f6306b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f6307c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w f6308d;

    public m(w wVar, boolean z2, c cVar) {
        this.f6308d = wVar;
        this.f6306b = z2;
        this.f6307c = cVar;
    }

    public void onAnimationCancel(Animator animator) {
        this.f6305a = true;
    }

    public void onAnimationEnd(Animator animator) {
        int i2;
        w wVar = this.f6308d;
        wVar.f6358r = 0;
        wVar.f6352l = null;
        if (!this.f6305a) {
            boolean z2 = this.f6306b;
            if (z2) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            wVar.f6362v.internalSetVisibility(i2, z2);
            c cVar = this.f6307c;
            if (cVar != null) {
                cVar.onHidden();
            }
        }
    }

    public void onAnimationStart(Animator animator) {
        w wVar = this.f6308d;
        wVar.f6362v.internalSetVisibility(0, this.f6306b);
        wVar.f6358r = 1;
        wVar.f6352l = animator;
        this.f6305a = false;
    }
}
