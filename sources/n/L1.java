package n;

public final /* synthetic */ class L1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5988a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M1 f5989b;

    public /* synthetic */ L1(M1 m12, int i2) {
        this.f5988a = i2;
        this.f5989b = m12;
    }

    public final void run() {
        switch (this.f5988a) {
            case 0:
                this.f5989b.c(false);
                return;
            default:
                this.f5989b.a();
                return;
        }
    }
}
