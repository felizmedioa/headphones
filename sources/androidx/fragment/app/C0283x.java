package androidx.fragment.app;

/* renamed from: androidx.fragment.app.x  reason: case insensitive filesystem */
public final class C0283x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f3385a;

    public C0283x(D d3) {
        this.f3385a = d3;
    }

    public void run() {
        this.f3385a.startPostponedEnterTransition();
    }
}
