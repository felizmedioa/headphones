package D1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import g1.C0464h;
import g1.C0465i;

public final class f extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0465i f802a;

    public f(C0465i iVar) {
        this.f802a = iVar;
    }

    public void onAnimationEnd(Animator animator) {
        C0465i iVar = this.f802a;
        C0464h revealInfo = iVar.getRevealInfo();
        revealInfo.f5476c = Float.MAX_VALUE;
        iVar.setRevealInfo(revealInfo);
    }
}
