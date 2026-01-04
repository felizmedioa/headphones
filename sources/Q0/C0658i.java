package q0;

import android.view.ViewGroup;

/* renamed from: q0.i  reason: case insensitive filesystem */
public final class C0658i extends C0644H {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6640a = false;

    /* renamed from: b  reason: collision with root package name */
    public final ViewGroup f6641b;

    public C0658i(ViewGroup viewGroup) {
        this.f6641b = viewGroup;
    }

    public void onTransitionCancel(C0640D d3) {
        C0673y.a(this.f6641b, false);
        this.f6640a = true;
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public void onTransitionPause(C0640D d3) {
        C0673y.a(this.f6641b, false);
    }

    public void onTransitionResume(C0640D d3) {
        C0673y.a(this.f6641b, true);
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onTransitionEnd(C0640D d3) {
        if (!this.f6640a) {
            C0673y.a(this.f6641b, false);
        }
        d3.v(this);
    }
}
