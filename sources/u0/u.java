package u0;

public final class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final int f7048a;

    /* renamed from: b  reason: collision with root package name */
    public final s f7049b;

    public u(int i2, s sVar) {
        this.f7048a = i2;
        this.f7049b = sVar;
    }

    public void run() {
        this.f7049b.smoothScrollToPosition(this.f7048a);
    }
}
