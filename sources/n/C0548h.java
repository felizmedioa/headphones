package n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: n.h  reason: case insensitive filesystem */
public final class C0548h extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f6142a;

    public C0548h(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f6142a = actionBarOverlayLayout;
    }

    public void onAnimationCancel(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6142a;
        actionBarOverlayLayout.f2358w = null;
        actionBarOverlayLayout.f2345j = false;
    }

    public void onAnimationEnd(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6142a;
        actionBarOverlayLayout.f2358w = null;
        actionBarOverlayLayout.f2345j = false;
    }
}
