package androidx.fragment.app;

import I.c;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.fragment.app.e  reason: case insensitive filesystem */
public final class C0256e extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f3259b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f3260c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ L0 f3261d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0274n f3262e;

    public C0256e(ViewGroup viewGroup, View view, boolean z2, L0 l02, C0274n nVar) {
        this.f3258a = viewGroup;
        this.f3259b = view;
        this.f3260c = z2;
        this.f3261d = l02;
        this.f3262e = nVar;
    }

    public void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f3258a;
        View view = this.f3259b;
        viewGroup.endViewTransition(view);
        L0 l02 = this.f3261d;
        if (this.f3260c) {
            c.a(view, l02.f3204a);
        }
        this.f3262e.d();
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Animator from operation " + l02 + " has ended.");
        }
    }
}
