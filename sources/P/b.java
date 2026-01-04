package P;

public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f1347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1348b;

    public b(p pVar, int i2) {
        this.f1347a = pVar;
        this.f1348b = i2;
    }

    public void run() {
        this.f1347a.onTypefaceRequestFailed(this.f1348b);
    }
}
