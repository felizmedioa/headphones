package Z0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;

public final class c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2042a;

    public c(BottomAppBar bottomAppBar) {
        this.f2042a = bottomAppBar;
    }

    public void onAnimationEnd(Animator animator) {
        BottomAppBar bottomAppBar = this.f2042a;
        int i2 = BottomAppBar.f4377v0;
        bottomAppBar.f4380W = null;
    }

    public void onAnimationStart(Animator animator) {
        int i2 = BottomAppBar.f4377v0;
    }
}
