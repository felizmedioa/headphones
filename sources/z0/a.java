package Z0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;

public final class a extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2040a;

    public a(BottomAppBar bottomAppBar) {
        this.f2040a = bottomAppBar;
    }

    public void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.f2040a;
        if (!bottomAppBar.f4394n0) {
            bottomAppBar.E(bottomAppBar.f4382b0, bottomAppBar.f4395o0);
        }
    }
}
