package P;

public final class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f1379a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1380b;

    public s(k kVar, Object obj) {
        this.f1379a = kVar;
        this.f1380b = obj;
    }

    public void run() {
        this.f1379a.accept(this.f1380b);
    }
}
