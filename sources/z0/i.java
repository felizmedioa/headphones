package Z0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class i extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2055a;

    public i(BottomAppBar bottomAppBar) {
        this.f2055a = bottomAppBar;
    }

    public void onAnimationStart(Animator animator) {
        FloatingActionButton floatingActionButton;
        BottomAppBar bottomAppBar = this.f2055a;
        bottomAppBar.f4400t0.onAnimationStart(animator);
        View A2 = bottomAppBar.A();
        if (A2 instanceof FloatingActionButton) {
            floatingActionButton = (FloatingActionButton) A2;
        } else {
            floatingActionButton = null;
        }
        if (floatingActionButton != null) {
            floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
        }
    }
}
