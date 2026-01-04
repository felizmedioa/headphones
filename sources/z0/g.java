package Z0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

public final class g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2046a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f2047b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2048c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f2049d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2050e;

    public g(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i2, boolean z2) {
        this.f2050e = bottomAppBar;
        this.f2047b = actionMenuView;
        this.f2048c = i2;
        this.f2049d = z2;
    }

    public void onAnimationCancel(Animator animator) {
        this.f2046a = true;
    }

    public void onAnimationEnd(Animator animator) {
        boolean z2;
        if (!this.f2046a) {
            BottomAppBar bottomAppBar = this.f2050e;
            int i2 = bottomAppBar.f4393m0;
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bottomAppBar.replaceMenu(i2);
            bottomAppBar.I(this.f2047b, this.f2048c, this.f2049d, z2);
        }
    }
}
