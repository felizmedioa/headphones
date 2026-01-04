package n;

public final class F0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ G0 f5960a;

    public F0(G0 g02) {
        this.f5960a = g02;
    }

    public void cancel() {
        G0 g02 = this.f5960a;
        g02.f5971l = null;
        g02.removeCallbacks(this);
    }

    public void post() {
        this.f5960a.post(this);
    }

    public void run() {
        G0 g02 = this.f5960a;
        g02.f5971l = null;
        g02.drawableStateChanged();
    }
}
