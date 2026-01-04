package androidx.fragment.app;

/* renamed from: androidx.fragment.app.g  reason: case insensitive filesystem */
public final class C0260g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0262h f3270a;

    public C0260g(C0262h hVar) {
        this.f3270a = hVar;
    }

    public void run() {
        C0262h hVar = this.f3270a;
        hVar.f3272b.endViewTransition(hVar.f3273c);
        hVar.f3274d.d();
    }
}
