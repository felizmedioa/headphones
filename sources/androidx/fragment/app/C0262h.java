package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: androidx.fragment.app.h  reason: case insensitive filesystem */
public final class C0262h implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L0 f3271a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3272b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3273c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0274n f3274d;

    public C0262h(View view, ViewGroup viewGroup, C0274n nVar, L0 l02) {
        this.f3271a = l02;
        this.f3272b = viewGroup;
        this.f3273c = view;
        this.f3274d = nVar;
    }

    public void onAnimationEnd(Animation animation) {
        this.f3272b.post(new C0260g(this));
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3271a + " has ended.");
        }
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3271a + " has reached onAnimationStart.");
        }
    }
}
