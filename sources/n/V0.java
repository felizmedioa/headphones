package n;

public final class V0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ W0 f6056a;

    public V0(W0 w02) {
        this.f6056a = w02;
    }

    public void run() {
        W0 w02 = this.f6056a;
        G0 g02 = w02.f6070c;
        if (g02 != null && g02.isAttachedToWindow() && w02.f6070c.getCount() > w02.f6070c.getChildCount() && w02.f6070c.getChildCount() <= w02.f6081o) {
            w02.f6067F.setInputMethodMode(2);
            w02.show();
        }
    }
}
