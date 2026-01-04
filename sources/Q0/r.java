package q0;

public final class r implements C0642F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f6679a;

    public r(Runnable runnable) {
        this.f6679a = runnable;
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onTransitionEnd(C0640D d3) {
        this.f6679a.run();
    }

    public void onTransitionStart(C0640D d3) {
    }

    public void onTransitionCancel(C0640D d3) {
    }

    public void onTransitionPause(C0640D d3) {
    }

    public void onTransitionResume(C0640D d3) {
    }
}
