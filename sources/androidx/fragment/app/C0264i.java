package androidx.fragment.app;

import O.d;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.fragment.app.i  reason: case insensitive filesystem */
public final class C0264i implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f3275a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3276b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0274n f3277c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ L0 f3278d;

    public C0264i(View view, ViewGroup viewGroup, C0274n nVar, L0 l02) {
        this.f3275a = view;
        this.f3276b = viewGroup;
        this.f3277c = nVar;
        this.f3278d = l02;
    }

    public void onCancel() {
        View view = this.f3275a;
        view.clearAnimation();
        this.f3276b.endViewTransition(view);
        this.f3277c.d();
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f3278d + " has been cancelled.");
        }
    }
}
