package androidx.fragment.app;

public final class Y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f3229a;

    public Y(FragmentManager fragmentManager) {
        this.f3229a = fragmentManager;
    }

    public void run() {
        this.f3229a.w(true);
    }
}
