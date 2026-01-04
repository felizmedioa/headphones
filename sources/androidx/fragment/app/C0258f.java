package androidx.fragment.app;

import O.d;
import android.animation.Animator;
import android.util.Log;

/* renamed from: androidx.fragment.app.f  reason: case insensitive filesystem */
public final class C0258f implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Animator f3265a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L0 f3266b;

    public C0258f(Animator animator, L0 l02) {
        this.f3265a = animator;
        this.f3266b = l02;
    }

    public void onCancel() {
        this.f3265a.end();
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Animator from operation " + this.f3266b + " has been canceled.");
        }
    }
}
