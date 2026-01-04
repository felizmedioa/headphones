package Z0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;

public final class f extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2045a;

    public f(BottomAppBar bottomAppBar) {
        this.f2045a = bottomAppBar;
    }

    public void onAnimationEnd(Animator animator) {
        int i2 = BottomAppBar.f4377v0;
        BottomAppBar bottomAppBar = this.f2045a;
        bottomAppBar.getClass();
        bottomAppBar.f4394n0 = false;
        bottomAppBar.f4381a0 = null;
    }

    public void onAnimationStart(Animator animator) {
        int i2 = BottomAppBar.f4377v0;
        this.f2045a.getClass();
    }
}
