package q1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: q1.h  reason: case insensitive filesystem */
public final class C0682h extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0683i f6702a;

    public C0682h(C0683i iVar) {
        this.f6702a = iVar;
    }

    public void onAnimationEnd(Animator animator) {
        C0683i iVar = this.f6702a;
        iVar.f6691b.setTranslationY(0.0f);
        iVar.updateBackProgress(0.0f);
    }
}
