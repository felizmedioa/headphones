package androidx.lifecycle;

public final class A implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LiveData f3394a;

    public A(LiveData liveData) {
        this.f3394a = liveData;
    }

    public void run() {
        Object obj;
        synchronized (this.f3394a.f3417a) {
            obj = this.f3394a.f3422f;
            this.f3394a.f3422f = LiveData.f3416k;
        }
        this.f3394a.setValue(obj);
    }
}
