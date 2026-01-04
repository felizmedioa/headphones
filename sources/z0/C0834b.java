package z0;

/* renamed from: z0.b  reason: case insensitive filesystem */
public final class C0834b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0836d f7924a;

    public C0834b(C0836d dVar) {
        this.f7924a = dVar;
    }

    public void run() {
        C0836d dVar = this.f7924a;
        while (!dVar.f7933f) {
            try {
                dVar.b((C0835c) dVar.f7931d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
